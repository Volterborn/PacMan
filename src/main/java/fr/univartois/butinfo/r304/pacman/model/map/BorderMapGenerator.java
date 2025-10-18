package fr.univartois.butinfo.r304.pacman.model.map;

import fr.univartois.butinfo.r304.pacman.view.Sprite;

/**
 * La classe BorderMapGenerator est une stratégie de génération de carte
 * qui crée un labyrinthe vide avec uniquement des murs sur les bordures.
 */
public class BorderMapGenerator implements IMapGeneratorStrategy {

    @Override
    public GameMap generate(int height, int width, Sprite wallSprite) {
        GameMap gameMap = new GameMap(height, width);

        // Parcourt chaque cellule de la carte
        for (int row = 0; row < height; row++) {
            for (int col = 0; col < width; col++) {
                // Si la cellule est sur la première ou dernière ligne, ou sur la première ou dernière colonne...
                if (row == 0 || row == height - 1 || col == 0 || col == width - 1) {
                    // ...alors c'est un mur.
                    gameMap.setAt(row, col, new Cell(new Wall(wallSprite)));
                }
                // Pas besoin de 'else', car les cellules sont déjà vides par défaut.
            }
        }
        return gameMap;
    }
}