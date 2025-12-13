package fr.univartois.butinfo.r304.pacman.model.persos.etat;

import fr.univartois.butinfo.r304.pacman.model.PacmanGame;
import fr.univartois.butinfo.r304.pacman.model.persos.Ghost;
import fr.univartois.butinfo.r304.pacman.model.persos.comportements.ComportementChasseur;
import fr.univartois.butinfo.r304.pacman.view.Sprite;
import java.util.List;

public class GhostWrapper {

    private final Ghost ghost;
    private GhostState currentState;
    private final PacmanGame game;

    private static final long BLINKING_DURATION_MS = 3000; // 3 secondes de clignotement
    private boolean showAfraidSprite = true;
    private int blinkCounter = 0;

    public GhostWrapper(PacmanGame game, Ghost ghost) {
        this.game = game;
        this.ghost = ghost;

        InvulnerableEtat initialState = new InvulnerableEtat(game);
        this.currentState = initialState;
        this.currentState.onStateEnter(ghost);

        updateSpriteAndSpeed();
    }

    private Sprite getSpriteForCurrentState() {
        String color = ghost.getColor();

        if (currentState instanceof InvulnerableEtat) {
            return game.getSpriteStore().getSprite(
                    List.of("ghosts/" + color + "/1", "ghosts/" + color + "/2")
            );
        }

        if (currentState instanceof BlinkingEtat) {
            if (showAfraidSprite) {
                return game.getSpriteStore().getSprite(List.of("ghosts/afraid/1", "ghosts/afraid/2"));
            } else {
                return game.getSpriteStore().getSprite(
                    List.of("ghosts/" + color + "/1", "ghosts/" + color + "/2")
                );
            }
        }

        return currentState.getSprite();
    }

    private void updateSpriteAndSpeed() {
        ghost.setSprite(getSpriteForCurrentState());
        double factor = currentState.getSpeedFactor();
    }

    public void changeState(GhostState newState) {
        this.currentState.onStateEnd(ghost);
        this.currentState = newState;
        this.currentState.onStateEnter(ghost);
        updateSpriteAndSpeed();
    }

    public void onStep(long delta) {
        if (currentState instanceof VulnerableEtat vulnerableState) {
            long elapsedTime = System.currentTimeMillis() - vulnerableState.getStartTime();
            long remainingTime = vulnerableState.getDurationMs() - elapsedTime;

            if (remainingTime <= BLINKING_DURATION_MS) {
                changeState(new BlinkingEtat(game, BLINKING_DURATION_MS));
            }

        } else if (currentState instanceof BlinkingEtat blinkingState) {
            long elapsedTime = System.currentTimeMillis() - blinkingState.getStartTime();
            if (elapsedTime >= blinkingState.getDurationMs()) {
                changeState(new InvulnerableEtat(game));
            } else {
                blinkCounter++;
                if (blinkCounter > 10) { // Change de sprite tous les 10 ticks
                    showAfraidSprite = !showAfraidSprite;
                    blinkCounter = 0;
                }
                updateSpriteAndSpeed();
            }

        } else if (currentState instanceof InvulnerableEtat invulnerableState) {
            long elapsedTime = System.currentTimeMillis() - invulnerableState.getStartTime();
            if (invulnerableState.isRandomPhase() && elapsedTime >= InvulnerableEtat.RANDOM_DURATION_MS) {
                this.ghost.setComportement(new ComportementChasseur());
                invulnerableState.setRandomPhase(false);
            }
        }
    }

    public void handlePacManCollision() {
        this.currentState.handlePacManCollision(ghost);
    }

    public Ghost getGhost() {
        return ghost;
    }

    public GhostState getCurrentState() {
        return currentState;
    }
}