package fr.univartois.butinfo.r304.pacman.model.persos.comportements;

import java.util.Random;

import fr.univartois.butinfo.r304.pacman.model.PacmanGame;
import fr.univartois.butinfo.r304.pacman.model.persos.Ghost;
import fr.univartois.dpprocessor.designpatterns.strategy.*;

@StrategyDesignPattern(strategy = Comportement.class, participant = StrategyParticipant.IMPLEMENTATION)
public class ComportementAleatoire implements Comportement {

    private final Random random = new Random();
    private static final double SPEED = 60.0;

    @Override
    /**
     * Calcule le prochain mouvement du fantôme de manière aléatoire.
     * Le fantôme choisit aléatoirement de se déplacer horizontalement ou verticalement,
     * puis choisit une direction (positive ou négative) et applique la vitesse.
     * @param ghost Le fantôme dont le mouvement doit être calculé.
     * @param game Le jeu Pac-Man (non utilisé dans ce comportement aléatoire).
     */
    public void nextMove(Ghost ghost, PacmanGame game) {
        boolean moveHorizontal = random.nextBoolean();
        double direction = random.nextBoolean() ? 1.0 : -1.0;
        if (moveHorizontal) {
            ghost.setHorizontalSpeed(direction * SPEED);
            ghost.setVerticalSpeed(0);
        } else {
            ghost.setHorizontalSpeed(0);
            ghost.setVerticalSpeed(direction * SPEED);
        }
    }
}
