package fr.univartois.butinfo.r304.pacman.model.bonus;

import fr.univartois.butinfo.r304.pacman.model.IAnimated;
import fr.univartois.butinfo.r304.pacman.model.PacmanGame;
import fr.univartois.butinfo.r304.pacman.model.persos.Ghost;
import fr.univartois.butinfo.r304.pacman.model.persos.PacMan;
import fr.univartois.butinfo.r304.pacman.view.Sprite;
import fr.univartois.butinfo.r304.pacman.model.animated.AbstractAnimated;

public class pac_gommes extends AbstractAnimated {

    public pac_gommes(PacmanGame game, double xPosition, double yPosition, Sprite sprite) {
        super(game, xPosition, yPosition, sprite);
    }


    @Override
    public void onCollisionWith(IAnimated other) {
        // Pas d'actions
    }

    @Override
    public void onCollisionWithPacman(PacMan pacman) {
        // Quand Pacman mange la pac-gomme
        game.pacGumEaten(this);
        setDestroyed(true);
    }

    @Override
    public void onCollisionWithGhost(Ghost ghost) {
        // Ne fait rien quand un fantôme touche une pac-gomme
    }

    @Override
    public void onCollisionWithPac_gommes(pac_gommes gommes) {
        // Pas d'actions
    }
}