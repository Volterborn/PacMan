/**
 * Ce logiciel est distribué à des fins éducatives.
 *
 * Il est fourni "tel quel", sans garantie d'aucune sorte, explicite
 * ou implicite, notamment sans garantie de qualité marchande, d'adéquation
 * à un usage particulier et d'absence de contrefaçon.
 * En aucun cas, les auteurs ou titulaires du droit d'auteur ne seront
 * responsables de tout dommage, réclamation ou autre responsabilité, que ce
 * soit dans le cadre d'un contrat, d'un délit ou autre, en provenance de,
 * consécutif à ou en relation avec le logiciel ou son utilisation, ou avec
 * d'autres éléments du logiciel.
 *
 * (c) 2022-2025 Romain Wallon - Université d'Artois.
 * Tous droits réservés.
 */

package fr.univartois.butinfo.r304.pacman.model;

import fr.univartois.butinfo.r304.pacman.view.Sprite;
import javafx.beans.property.BooleanProperty;
import javafx.beans.property.DoubleProperty;
import javafx.beans.property.ObjectProperty;
import javafx.scene.image.Image;
import fr.univartois.butinfo.r304.pacman.model.persos.Ghost;
import fr.univartois.butinfo.r304.pacman.model.persos.PacMan;
// import fr.univartois.butinfo.r304.pacman.model.item.Pac-gommes;

/**
 * L'interface {@link IAnimated} définit le contrat des éléments du jeu dont la
 * représentation évolue au cours de la partie.
 *
 * Elle regroupe les méthodes nécessaires pour gérer :
 * <ul>
 *   <li>les dimensions et la position de l'objet,</li>
 *   <li>sa vitesse et son mouvement,</li>
 *   <li>son apparence graphique (sprite, image),</li>
 *   <li>son cycle de vie (création, apparition, mise à jour, destruction),</li>
 *   <li>et enfin, les collisions entre objets animés.</li>
 * </ul>
 *
 * @version 0.3.0
 */
public interface IAnimated {

    /**
     * Les différents types d'objets du jeu pouvant entrer en collision.
     * Ce type permet de distinguer les comportements selon l'objet rencontré.
     */
    enum CollisionType {
        /**
         * Le personnage principal (Pac-Man).
         */
        PACMAN,

        /**
         * Les fantômes ennemis.
         */
        GHOST,

        /**
         * Les murs du labyrinthe (obstacles fixes).
         */
        WALL,

        /**
         * Les super pac-gommes qui rendent Pac-Man invincible.
         */
        PAC_GOMMES,

        /**
         * Tout autre type non spécifié.
         */
        OTHER
    }

    int getWidth();

    int getHeight();

    void setX(double xPosition);

    int getX();

    DoubleProperty xProperty();

    void setY(double yPosition);

    int getY();

    DoubleProperty yProperty();

    void setHorizontalSpeed(double speed);

    double getHorizontalSpeed();

    void setVerticalSpeed(double speed);

    double getVerticalSpeed();

    void setSprite(Sprite sprite);

    Sprite getSprite();

    ObjectProperty<Sprite> spriteProperty();

    ObjectProperty<Image> imageProperty();

    void setDestroyed(boolean destroyed);

    boolean isDestroyed();

    BooleanProperty destroyedProperty();

    void onCreation();

    void onSpawn();

    boolean onStep(long timeDelta);

    /**
     * Vérifie si cet objet est entré en collision avec un autre objet animé.
     *
     * @param other L'objet avec lequel la collision doit être vérifiée.
     *
     * @return Si cet objet est entré en collision avec {@code other}.
     */
    boolean isCollidingWith(IAnimated other);

    /**
     * Donne le type de collision de cet objet animé.
     * Ce type permet de distinguer le comportement en cas de collision.
     *
     * @return Le type de collision associé à cet objet.
     */
    CollisionType getCollisionType();

    /**
     * Modifie l'état de cet objet lorsque celui-ci est entré en collision avec un autre
     * objet.
     * Le comportement dépendra du type de l'objet rencontré.
     *
     * @param other L'objet avec lequel cet objet est entré en collision.
     */
    void onCollisionWith(IAnimated other);

    /**
     * Gère le cas où cet objet est entré en collision avec Pac-Man.
     *
     * @param pacman L'instance de Pac-Man.
     */
    void onCollisionWithPacman(PacMan pacman);

    /**
     * Gère le cas où cet objet est entré en collision avec un fantôme.
     *
     * @param ghost L'instance du fantôme.
     */
    void onCollisionWithGhost(Ghost ghost);

    /**
     * Gère le cas où cet objet est entré en collision avec une super pac-gomme.
     *
     * @param Pac-gommes L'instance de la super pac-gomme.
     */
    void onCollisionWithPac_gommes(Pac_gommes pac-gommes);

    void onDespawn();

    void onDestruction();

    IAnimated self();

}
