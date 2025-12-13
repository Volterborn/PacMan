package fr.univartois.butinfo.r304.pacman.model.persos;

import fr.univartois.butinfo.r304.pacman.model.PacmanGame;
import fr.univartois.butinfo.r304.pacman.model.bonus.pac_gommes;
import fr.univartois.butinfo.r304.pacman.view.Sprite;
import javafx.beans.property.DoubleProperty;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleDoubleProperty;
import fr.univartois.butinfo.r304.pacman.model.animated.AbstractAnimated;
import fr.univartois.butinfo.r304.pacman.model.IAnimated;

public class PacMan extends AbstractAnimated {

    /**
     * Le nombre de vies de Pac-Man.
     */
    private final IntegerProperty lives;

    /**
     * Le score de Pac-Man.
     */
    private final IntegerProperty score;

    /**
     * Le facteur de vitesse (1.0 = normal, 2.0 = double vitesse).
     */
    private final DoubleProperty speedFactor = new SimpleDoubleProperty(1.0);

    /**
     * La rotation actuelle de Pac-Man en degrés.
     */
    private final DoubleProperty rotation = new SimpleDoubleProperty(0);

    public PacMan(PacmanGame game, double xPosition, double yPosition, Sprite sprite, IntegerProperty lives, IntegerProperty score) {
        super(game, xPosition, yPosition, sprite);
        this.lives = lives;
        this.score = score;
    }

    public void setSpeedFactor(double factor) {
        this.speedFactor.set(factor);
    }

    public double getSpeedFactor() {
        return speedFactor.get();
    }

    /**
     * Donne la valeur actuelle des vies de Pac-Man.
     *
     * @return Le nombre de vies restantes.
     */
    public int getLives() {
        return lives.get();
    }

    /**
     * Donne la propriété liée aux vies de Pac-Man.
     *
     * @return La propriété contenant le nombre de vies.
     */
    public IntegerProperty livesProperty() {
        return lives;
    }

    /**
     * Donne le score actuel de Pac-Man.
     *
     * @return Le score.
     */
    public int getScore() {
        return score.get();
    }

    /**
     * Donne la propriété liée au score de Pac-Man.
     *
     * @return La propriété contenant le score.
     */
    public IntegerProperty scoreProperty() {
        return score;
    }

    /**
     * Incrémente le score de Pac-Man.
     *
     * @param amount Le nombre de points à ajouter.
     */
    public void addScore(int amount) {
        score.set(score.get() + amount);
    }

    /**
     * Réduit le nombre de vies de Pac-Man de 1.
     */
    public void loseLife() {
        lives.set(getLives() - 1);
    }

    /**
     * Donne la propriété de rotation de Pac-Man.
     *
     * @return La propriété de rotation.
     */
    @Override
    public DoubleProperty rotateProperty() {
        return rotation;
    }

    /**
     * Met à jour la rotation de Pac-Man.
     *
     * @param angle L'angle en degrés.
     */
    public void setRotation(double angle) {
        this.rotation.set(angle);
    }

    public double getRotation() {
        return rotation.get();
    }

    @Override
    public void onCollisionWith(IAnimated other) {
        other.onCollisionWithPacman(this);
    }

    @Override
    public void onCollisionWithPacman(PacMan pacman) {
        // Ca ne fait rien
    }

    @Override
    public void onCollisionWithGhost(Ghost ghost) {
        game.handlePlayerGhostCollision(ghost);
    }

    @Override
    public void onCollisionWithPac_gommes(pac_gommes pac) {
        game.pacGumEaten(pac);
    }

    @Override
    public boolean onStep(long delta) {
        boolean moved = super.onStep(delta);
        game.checkTeleport(this);
        return moved;
    }

}
