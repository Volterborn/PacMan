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

package fr.univartois.butinfo.r304.pacman.model.map;

import fr.univartois.butinfo.r304.pacman.view.Sprite;
import javafx.beans.property.ObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.scene.image.Image;

/**
 * La classe {@link Cell} représente une cellule de la carte du jeu Pac-Man.
 *
 * @author Romain Wallon
 *
 * @version 0.1.0
 */
public final class Cell {

    /**
     * La ligne où se trouve cette cellule sur la carte.
     */
    private int row;

    /**
     * La colonne où se trouve cette cellule sur la carte.
     */
    private int column;

    /**
     * La propriété contenant le sprite représentant le contenu de cette cellule sur la carte.
     */
    private final ObjectProperty<Sprite> spriteProperty = new SimpleObjectProperty<>();

    /**
     * La propriété contenant le mur présent sur cette cellule sur la carte.
     */
    private final ObjectProperty<Wall> wallProperty = new SimpleObjectProperty<>();

    /**
     * La propriété contenant l'image représentant cette cellule sur la carte.
     */
    private final ObjectProperty<Image> imageProperty = new SimpleObjectProperty<>();

    /**
     * Le caractère du plan représentant le contenu initial de cette cellule.
     * Par défaut '?' signifie que le générateur n'a rien précisé.
     */
    private char initialContent = '?';

    /**
     * Crée une nouvelle instance de Cell.
     * La cellule créée est initialement vide.
     *
     * @param row La ligne où se trouve la cellule sur la carte.
     * @param column La colonne où se trouve la cellule sur la carte.
     * @param sprite Le sprite par défaut (chemin).
     */
    protected Cell(int row, int column, Sprite sprite) {
        this.row = row;
        this.column = column;
        this.spriteProperty.set(sprite);
        this.imageProperty.bind(sprite.imageProperty());
    }

    /**
     * Crée une nouvelle instance de cell contenant un mur.
     *
     * @param wall Le mur initialement présent sur la cellule.
     */
    public Cell(Wall wall) {
        this.wallProperty.set(wall);
        this.spriteProperty.set(wall.getSprite());
        this.imageProperty.bind(wall.getSprite().imageProperty());
    }

    /**
     * Donne la ligne où se trouve cette cellule sur la carte.
     *
     * @return La ligne où se trouve cette cellule sur la carte.
     */
    public int getRow() {
        return row;
    }

    /**
     * Donne la colonne où se trouve cette cellule sur la carte.
     *
     * @return La colonne où se trouve cette cellule sur la carte.
     */
    public int getColumn() {
        return column;
    }

    /**
     * Donne la largeur de cette cellule.
     *
     * @return La largeur de cette cellule.
     */
    public int getWidth() {
        return spriteProperty.get().getWidth();
    }

    /**
     * Donne la hauteur de cette cellule.
     *
     * @return La hauteur de cette cellule.
     */
    public int getHeight() {
        return spriteProperty.get().getHeight();
    }

    /**
     * Vérifie si cette cellule est vide.
     * Une cellule est vide si elle ne contient pas de mur.
     *
     * @return Si la cellule est vide.
     */
    public boolean isEmpty() {
        return wallProperty.get() == null;
    }

    /**
     * Donne le sprite représentant le contenu de cette cellule sur la carte.
     *
     * @return Le sprite représentant le contenu de cette cellule sur la carte.
     */
    public Sprite getSprite() {
        return spriteProperty.get();
    }

    /**
     * Donne la propriété contenant le sprite représentant le contenu de cette cellule sur
     * la carte.
     *
     * @return La propriété contenant le sprite.
     */
    public ObjectProperty<Sprite> spriteProperty() {
        return spriteProperty;
    }

    /**
     * Donne le mur présent sur cette cellule sur la carte.
     *
     * @return Le mur présent sur cette cellule sur la carte.
     */
    public Wall getWall() {
        return wallProperty.get();
    }

    /**
     * Donne la propriété contenant le mur présent sur cette cellule sur la carte.
     *
     * @return La propriété contenant le mur.
     */
    public ObjectProperty<Wall> wallProperty() {
        return wallProperty;
    }

    /**
     * Donne la propriété correspondant à l'image représentant cette cellule sur la carte.
     *
     * @return La propriété correspondant à l'image représentant cette cellule sur la carte.
     */
    public ObjectProperty<Image> imageProperty() {
        return imageProperty;
    }

    /**
     * Définit le caractère initial du plan pour cette cellule.
     *
     * @param content Le caractère (ex: 'O', '.', ' ').
     */
    public void setInitialContent(char content) {
        this.initialContent = content;
    }

    /**
     * Récupère le caractère initial du plan.
     *
     * @return Le caractère défini par le générateur.
     */
    public char getInitialContent() {
        return initialContent;
    }

    /**
     * Remplace le contenu de cette cellule par celui d'une autre cellule.
     *
     * @param cell La cellule dont le contenu doit être copié dans cette cellule.
     */
    public void replaceBy(Cell cell) {
        spriteProperty.set(cell.getSprite());
        wallProperty.set(cell.getWall());
        imageProperty.bind(cell.getSprite().imageProperty());
        // Note : On ne copie pas initialContent ici car replaceBy est souvent utilisé
        // pour poser un mur sur une case existante, et l'info du plan reste liée à la position.
    }

}