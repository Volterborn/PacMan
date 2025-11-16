package fr.univartois.butinfo.r304.pacman.model.persos.etat;

import fr.univartois.butinfo.r304.pacman.model.PacmanGame;
import fr.univartois.butinfo.r304.pacman.model.persos.Ghost;
import fr.univartois.butinfo.r304.pacman.model.persos.comportements.ComportementFuyard;
import fr.univartois.butinfo.r304.pacman.view.Sprite;

import java.util.List;

public class BlinkingEtat implements GhostState {

    private final PacmanGame game;
    private final long durationMs;
    private long startTime;

    private static final double SPEED_FACTOR = 0.5; // Vitesse des fantômes en fuite
    private static final List<String> AFRAID_SPRITES_NAMES =
            List.of("ghosts/afraid/1", "ghosts/afraid/2");

    public BlinkingEtat(PacmanGame game, long durationMs) {
        this.game = game;
        this.durationMs = durationMs;
    }

    @Override
    public void handlePacManCollision(Ghost ghost) {
        // Le fantôme peut toujours être mangé dans cet état
        System.out.println("Fantôme capturé ! (État Clignotant)");
    }

    @Override
    public Sprite getSprite() {
        return game.getSpriteStore().getSprite(AFRAID_SPRITES_NAMES);
    }

    @Override
    public double getSpeedFactor() {
        return SPEED_FACTOR;
    }

    @Override
    public void onStateEnter(Ghost ghost) {
        // Le comportement de fuite est déjà défini par l'état vulnérable précédent
        this.startTime = System.currentTimeMillis();
    }

    @Override
    public void onStateEnd(Ghost ghost) {
        // Aucune action de fin spécifique
    }

    public long getDurationMs() {
        return durationMs;
    }

    public long getStartTime() {
        return startTime;
    }
}