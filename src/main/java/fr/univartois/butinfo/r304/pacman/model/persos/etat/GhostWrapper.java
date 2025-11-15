package fr.univartois.butinfo.r304.pacman.model.persos.etat;

import fr.univartois.butinfo.r304.pacman.model.PacmanGame;
import fr.univartois.butinfo.r304.pacman.model.persos.Ghost;
import fr.univartois.butinfo.r304.pacman.model.persos.comportements.ComportementChasseur;
import fr.univartois.butinfo.r304.pacman.model.persos.etat.GhostState;
import fr.univartois.butinfo.r304.pacman.model.persos.etat.InvulnerableEtat;
import fr.univartois.butinfo.r304.pacman.model.persos.etat.VulnerableEtat;
import fr.univartois.butinfo.r304.pacman.view.Sprite;
import java.util.List;

/**
 * GhostWrapper agit comme le Decorateur (Wrapper) et le Contexte du patron State.
 * Il gère les états (Invulnérable, Vulnérable, Fuite) du fantôme sans modifier la classe Ghost.
 */
public class GhostWrapper {

    private final Ghost ghost;
    private GhostState currentState;
    private final PacmanGame game;

    public GhostWrapper(PacmanGame game, Ghost ghost) {
        this.game = game;
        this.ghost = ghost;

        // État initial : Invulnérable
        InvulnerableEtat initialState = new InvulnerableEtat(game);
        this.currentState = initialState;
        this.currentState.onStateEnter(ghost);

        // Applique l'apparence et la vitesse initiale
        updateSpriteAndSpeed();
    }

    /**
     * Calcule le Sprite approprié en fonction de l'état actuel.
     */
    private Sprite getSpriteForCurrentState() {
        String color = ghost.getColor();

        if (currentState instanceof InvulnerableEtat) {
            // Invulnérable : Sprite de couleur normale et animé
            return game.getSpriteStore().getSprite(
                    List.of("ghosts/" + color + "/1", "ghosts/" + color + "/2")
            );
        }

        // Cas par défaut (à compléter avec d'autres états)
        return currentState.getSprite();
    }

    /**
     * Met à jour le sprite et la vitesse du fantôme réel.
     */
    private void updateSpriteAndSpeed() {
        ghost.setSprite(getSpriteForCurrentState());
        double factor = currentState.getSpeedFactor();
    }

    /**
     * Change l'état actuel du fantôme.
     */
    public void changeState(GhostState newState) {
        this.currentState.onStateEnd(ghost);
        this.currentState = newState;
        this.currentState.onStateEnter(ghost);
        updateSpriteAndSpeed();
    }

    /**
     * Gère la progression de l'état (check du timer) à chaque pas de l'animation.
     * Cette méthode doit être appelée dans la boucle d'animation du jeu.
     * @param delta Le temps écoulé depuis le dernier pas.
     */
    public void onStep(long delta) {
        if (currentState instanceof VulnerableEtat vulnerableState) {
            long elapsedTime = System.currentTimeMillis() - vulnerableState.getStartTime();
            if (elapsedTime >= vulnerableState.getDurationMs()) {
                changeState(new InvulnerableEtat(game));
            }

        } else if (currentState instanceof InvulnerableEtat invulnerableState) {
            long elapsedTime = System.currentTimeMillis() - invulnerableState.getStartTime();
            if (invulnerableState.isRandomPhase() && elapsedTime >= InvulnerableEtat.RANDOM_DURATION_MS) {
                this.ghost.setComportement(new ComportementChasseur());
                invulnerableState.setRandomPhase(false);
            }
        }
    }

    /**
     * Gère la collision entre Pac-Man et ce fantôme en fonction de l'état actuel.
     */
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