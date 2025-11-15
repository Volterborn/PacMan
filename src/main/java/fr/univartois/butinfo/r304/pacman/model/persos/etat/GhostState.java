package fr.univartois.butinfo.r304.pacman.model.persos.etat;

import fr.univartois.butinfo.r304.pacman.model.persos.Ghost;
import fr.univartois.butinfo.r304.pacman.view.ISpriteStore;
import fr.univartois.butinfo.r304.pacman.view.Sprite;

/**
 * L'interface GhostState est le patron de conception State (État).
 * Elle définit le comportement du fantôme dans un état particulier.
 */
public interface GhostState {

    /**
     * Gère la collision du fantôme dans son état actuel avec Pac-Man.
     * @param ghost Le fantôme.
     */
    void handlePacManCollision(Ghost ghost);

    /**
     * Définit le Sprite que le fantôme doit utiliser dans cet état.
     * @return Le Sprite approprié à l'état.
     */
    Sprite getSprite();


    /**
     * Définit la vitesse que le fantôme doit avoir dans cet état.
     * @return Le facteur de vitesse (par exemple 0.5 pour plus lent, 1.0 pour normal).
     */
    double getSpeedFactor();

    /**
     * Gère la fin de l'état si celui-ci est temporaire (comme la vulnérabilité).
     * @param ghost Le fantôme.
     */
    void onStateEnd(Ghost ghost);

    /**
     * Gère l'entrée dans cet état.
     * @param ghost Le fantôme.
     */
    void onStateEnter(Ghost ghost);
}