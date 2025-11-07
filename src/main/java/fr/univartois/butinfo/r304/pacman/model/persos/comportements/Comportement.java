package fr.univartois.butinfo.r304.pacman.model.persos.comportements;

import fr.univartois.butinfo.r304.pacman.model.PacmanGame;
import fr.univartois.butinfo.r304.pacman.model.persos.Ghost;

/**
 * L'interface Comportement est le patron de conception Strategy qui concerne le déplacement des fantômes.
 */
public interface Comportement {

    /**
     * Calcule et applique la prochaine direction pour le fantôme.
     * @param ghost Le fantôme.
     * @param game Environnement de jeu
     */
    void nextMove(Ghost ghost, PacmanGame game);
}
