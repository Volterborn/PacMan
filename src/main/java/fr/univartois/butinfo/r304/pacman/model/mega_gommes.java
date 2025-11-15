package fr.univartois.butinfo.r304.pacman.model;

import fr.univartois.butinfo.r304.pacman.model.animated.AbstractAnimated;
import fr.univartois.butinfo.r304.pacman.model.persos.Ghost;
import fr.univartois.butinfo.r304.pacman.model.persos.PacMan;
import fr.univartois.butinfo.r304.pacman.view.Sprite;

public class mega_gommes extends AbstractAnimated {

    public mega_gommes(PacmanGame game, double xPosition, double yPosition, Sprite sprite) {
        super(game, xPosition, yPosition, sprite);
    }

    @Override
    public void onCollisionWith(IAnimated other) {

    }

    @Override
    public void onCollisionWithPacman(PacMan pacman) {
        game.megaGumEaten(this);
        setDestroyed(true);
    }

    @Override
    public void onCollisionWithGhost(Ghost ghost) {

    }

    @Override
    public void onCollisionWithPac_gommes(pac_gommes gommes) {

    }
}
