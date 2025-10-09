package fr.univartois.butinfo.r304.pacman.model.persos.comportements;

import fr.univartois.butinfo.r304.pacman.model.PacmanGame;
import fr.univartois.butinfo.r304.pacman.model.persos.Ghost;

public class ComportementChasseur implements Comportement
{

    @Override
    public void nextMove(Ghost ghost, PacmanGame game) {
        int posXPac = game.getPlayer().getX();
        int posYPac = game.getPlayer().getY();
        int posXGhost = ghost.getX();
        int posYGhost = ghost.getY();

    }
}
