package fr.univartois.butinfo.r304.pacman.model.persos;
import fr.univartois.butinfo.r304.pacman.controller.PacmanController;
import fr.univartois.butinfo.r304.pacman.model.IAnimated;
import fr.univartois.butinfo.r304.pacman.model.PacmanGame;
import fr.univartois.butinfo.r304.pacman.model.pac_gommes;
import fr.univartois.butinfo.r304.pacman.view.Sprite;
import javafx.beans.property.DoubleProperty;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import fr.univartois.butinfo.r304.pacman.model.animated.AbstractAnimated;

import java.util.List;

public class PacMan extends AbstractAnimated {

    /**
     * Le nombre de vies de Pac-Man.
     */
    private final IntegerProperty lives;

    /**
     * Le score de Pac-Man.
     */
    private final IntegerProperty score;

    public PacMan(PacmanGame game, double xPosition, double yPosition, Sprite sprite, IntegerProperty lives, IntegerProperty score) {
        super(game, xPosition, yPosition, sprite);
        this.lives = lives;
        this.score = score;

    }

    /**
     * Crée une nouvelle instance de Pac-Man avec un nombre de vies initial
     * et un score de départ à 0.
     *
     * @param initialLives Le nombre de vies de départ.
     */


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
        lives.set(getLives()-1);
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
        loseLife();
        if (getLives() > 0) {
            game.reinit((SimpleIntegerProperty) lives, (SimpleIntegerProperty) score);
        }
        if (getLives() <= 0) {
            game.playerIsDead();
        }
    }
        @Override
        public void onCollisionWithPac_gommes (pac_gommes pac){
            game.pacGumEaten(pac);
    }

    }
