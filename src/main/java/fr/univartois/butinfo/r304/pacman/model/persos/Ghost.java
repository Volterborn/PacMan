package fr.univartois.butinfo.r304.pacman.model.persos;

import fr.univartois.butinfo.r304.pacman.model.IAnimated;
import fr.univartois.butinfo.r304.pacman.model.PacmanGame;
import fr.univartois.butinfo.r304.pacman.model.animated.AbstractAnimated;
import fr.univartois.butinfo.r304.pacman.model.pac_gommes;
import fr.univartois.butinfo.r304.pacman.view.Sprite;
import java.util.Random;

public class Ghost extends AbstractAnimated {

    private final String color;
    private final Random random = new Random();
    private static final double SPEED = 60.0;
    private long timeSinceDirectionChange = 0;
    private static final long DIRECTION_CHANGE_DELAY = 2000;

    public Ghost(PacmanGame game, double xPosition, double yPosition, Sprite sprite, String color) {
        super(game, xPosition, yPosition, sprite);
        this.color = color;
        chooseRandomDirection();
    }

    public String getColor() {
        return color;
    }

    private void chooseRandomDirection() {
        boolean moveHorizontal = random.nextBoolean();
        double direction = random.nextBoolean() ? 1.0 : -1.0;
        if (moveHorizontal) {
            setHorizontalSpeed(direction * SPEED);
            setVerticalSpeed(0);
        } else {
            setHorizontalSpeed(0);
            setVerticalSpeed(direction * SPEED);
        }
    }

    @Override
    public void onSpawn() {
        chooseRandomDirection();
    }

    @Override
    public boolean onStep(long delta) {
        timeSinceDirectionChange += delta;
        if (timeSinceDirectionChange > DIRECTION_CHANGE_DELAY) {
            chooseRandomDirection();
            timeSinceDirectionChange = 0;
        }
        boolean moved = super.onStep(delta);
        if (!moved) {
            chooseRandomDirection();
        }
        return moved;
    }

    @Override
    public void onCollisionWith(IAnimated other) {
        other.onCollisionWithGhost(this);
    }

    @Override
    public void onCollisionWithPacman(PacMan pacman) {
    }

    @Override
    public void onCollisionWithGhost(Ghost ghost) {
    }

    @Override
    public void onCollisionWithPac_gommes(pac_gommes gommes) {

    }

}
