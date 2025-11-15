package fr.univartois.butinfo.r304.pacman.model.persos.etat;

import fr.univartois.butinfo.r304.pacman.model.PacmanGame;
import fr.univartois.butinfo.r304.pacman.model.persos.Ghost;
import fr.univartois.butinfo.r304.pacman.model.persos.comportements.ComportementFuyard;
import fr.univartois.butinfo.r304.pacman.view.Sprite;

import java.util.List;

public class VulnerableEtat implements GhostState {

    private final PacmanGame game;
    private final long durationMs;
    private long startTime;

    private static final double SPEED_FACTOR = 0.5; // Fantômes lents
    private static final List<String> VULNERABLE_SPRITES_NAMES =
            List.of("ghosts/afraid/1", "ghosts/afraid/2");
    public VulnerableEtat(PacmanGame game, long durationMs) {
        this.game = game;
        this.durationMs = durationMs;
    }

    @Override
    public void handlePacManCollision(Ghost ghost) {
        // Logique de collision du fantôme vulnérable (sera mangé et passera à l'état Fuite)
        // La transition vers FleeingState/score sera gérée par le GhostWrapper/PacmanGame.
        System.out.println("Fantôme capturé ! (État Vulnérable)");
    }

    @Override
    public Sprite getSprite() {
        return game.getSpriteStore().getSprite(VULNERABLE_SPRITES_NAMES);
    }

    @Override
    public double getSpeedFactor() {
        return SPEED_FACTOR;
    }

    @Override
    public void onStateEnter(Ghost ghost) {
        // Change le comportement pour la fuite (s'éloigner de Pac-Man)
        ghost.setComportement(new ComportementFuyard());
        this.startTime = System.currentTimeMillis();
    }

    @Override
    public void onStateEnd(Ghost ghost) {
        // Aucune action de fin spécifique pour l'instant.
    }

    // Accesseurs pour le GhostWrapper
    public long getDurationMs() {
        return durationMs;
    }

    public long getStartTime() {
        return startTime;
    }
}