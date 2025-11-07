package fr.univartois.butinfo.r304.pacman.model.map;

import fr.univartois.butinfo.r304.pacman.view.Sprite; // Import nécessaire pour Wall
import fr.univartois.dpprocessor.designpatterns.strategy.StrategyDesignPattern;
import fr.univartois.dpprocessor.designpatterns.strategy.StrategyParticipant;

/**
 * 16.a. La classe {@link MapGenerator} est responsable de la création de la carte du jeu Pac-Man.
 * Elle génère un labyrinthe avec des murs et des chemins praticables.
 *
 * @author De Massary Gauthier
 * @version 0.1.0
 */
@StrategyDesignPattern(strategy = IMapGeneratorStrategy.class, participant = StrategyParticipant.CONTEXT)
public class MapGenerator {

    private IMapGeneratorStrategy currentStrategy;

    /**
     * 16.b. Génère une nouvelle carte de jeu Pac-Man avec les dimensions spécifiées.
     *
     * @param height La hauteur de la carte en nombre de cellules.
     * @param width La largeur de la carte en nombre de cellules.
     * @param wallSprite Le sprite à utiliser pour représenter les murs.
     * @return Une instance de {@link GameMap} représentant le labyrinthe généré.
     *
     */
    public GameMap generateMap(int height, int width, Sprite wallSprite) {
        // 16.c. Création d'une instance de GameMap
        GameMap gameMap = new GameMap(height, width);

        // 16.d. Placement des murs sur la carte
        // Murs horizontaux (haut et bas)
        for (int j = 0; j < width; j++) {
            gameMap.setAt(0, j, new Cell(new Wall(wallSprite))); // Mur en haut
            gameMap.setAt(height - 1, j, new Cell(new Wall(wallSprite))); // Mur en bas
        }

        // Murs verticaux (gauche et droite)
        for (int i = 1; i < height - 1; i++) { // attention ne pas recouvrir les coins
            gameMap.setAt(i, 0, new Cell(new Wall(wallSprite))); // Mur à gauche
            gameMap.setAt(i, width - 1, new Cell(new Wall(wallSprite))); // Mur à droite
        }

        // 16.d. Placement de murs dans la partie centrale (exemple simple)
        // Place un mur horizontal au centre de la carte (à voir, je ne vois pas comment générer une map différente pour chaque taille)
        if (height > 4 && width > 4) { // S'assurer que la carte est assez grande
            int middleRow = height / 2;
            for (int j = 1; j < width - 1; j++) {
                // Laisser une ouverture au centre
                if (j != width / 2) {
                    gameMap.setAt(middleRow, j, new Cell(new Wall(wallSprite)));
                }
            }
        }

        return gameMap;
    }
}
