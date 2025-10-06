package fr.univartois.butinfo.r304.pacman.model.persos.comportements;

import java.util.Random;

import fr.univartois.butinfo.r304.pacman.model.PacmanGame;
import fr.univartois.butinfo.r304.pacman.model.persos.Ghost;

public class ComportementAleatoire implements Comportement {

    private final Random random = new Random();
    private static final double SPEED = 60.0;

    @Override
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
