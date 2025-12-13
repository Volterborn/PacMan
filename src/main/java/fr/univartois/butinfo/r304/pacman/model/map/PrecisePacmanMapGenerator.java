package fr.univartois.butinfo.r304.pacman.model.map;

import fr.univartois.butinfo.r304.pacman.view.Sprite;
import fr.univartois.dpprocessor.designpatterns.strategy.StrategyDesignPattern;
import fr.univartois.dpprocessor.designpatterns.strategy.StrategyParticipant;

/**
 * La classe PrecisePacmanMapGenerator est une stratégie de génération
 * qui recrée la structure du labyrinthe classique de Pac-Man avec des murs
 * d'une seule case d'épaisseur.
 * @version 1.1.0 (Correction des longueurs de chaînes)
 */
@StrategyDesignPattern(strategy = IMapGeneratorStrategy.class, participant = StrategyParticipant.IMPLEMENTATION)
public class PrecisePacmanMapGenerator implements IMapGeneratorStrategy {

    /**
     * Un plan textuel de la carte.
     * 'W': Mur
     * '.': Chemin + Pac-gomme
     * ' ': Espace vide
     * 'O': Super Pac-Gomme
     * 'P': Spawn Pac-Man (contient vide au départ)
     * 'G': Spawn Fantôme (contient vide au départ)
     */
    protected static final String[] LAYOUT = {
            "WWWWWWWWWWWWWWWWWWWWWWWWWWWW",
            "W............WW............W",
            "WOWWWW.WWWWW.WW.WWWWW.WWWWOW",
            "W.WWWW.WWWWW.WW.WWWWW.WWWW.W",
            "W..........................W",
            "W.WWWW.WW.WWWWWWWW.WW.WWWW.W",
            "W......WW....WW....WW......W",
            "WWWWWW.WWWWW WW WWWWW.WWWWWW",
            "WWWWWW.WW..........WW.WWWWWW",
            "WWWWWW.WW.WWW  WWW.WW.WWWWWW",
            "WWWWWW.WW.WGGGGGGW.WW.WWWWWW",
            "T     ....WGGGGGGW....     T",
            "WWWWWW.WW.W      W.WW.WWWWWW",
            "WWWWWW.WW.WWWWWWWW.WW.WWWWWW",
            "WWWWWW.WW..........WW.WWWWWW",
            "WWWWWW.WW WWWWWWWW WW.WWWWWW",
            "W............WW............W",
            "W.WWWW.WWWWW.WW.WWWWW.WWWW.W",
            "WO..WW.......P........WW..OW",
            "WWW.WW.W.WWWWWWWWWW.W.WW.WWW",
            "W......W.....WW.....W......W",
            "W.WWWWWWWWWW.WW.WWWWWWWWWW.W",
            "W..........................W",
            "WWWWWWWWWWWWWWWWWWWWWWWWWWWW"
    };


    @Override
    public GameMap generate(int height, int width, Sprite wallSprite) {
        int layoutHeight = LAYOUT.length;
        int layoutWidth = LAYOUT[0].length();

        GameMap gameMap = new GameMap(layoutHeight, layoutWidth);


        // Parcourt le plan pour construire la carte
        for (int row = 0; row < layoutHeight; row++) {
            // S'assure que la ligne actuelle est assez longue avant de la parcourir
            String currentRow = LAYOUT[row];
            for (int col = 0; col < layoutWidth; col++) {
                // Vérifie si la colonne est valide pour la ligne actuelle
                if (col < currentRow.length()) {
                    char element = currentRow.charAt(col);

                    // On informe la cellule de ce qu'elle est censée contenir selon le plan
                    gameMap.getAt(row, col).setInitialContent(element);
                    // ------------------------

                    // Place un mur si le caractère est 'W' ou '-'
                    if (element == 'W' || element == '-') {
                        gameMap.setAt(row, col, new Cell(new Wall(wallSprite)));
                    }
                }
            }
        }
        return gameMap;
    }
}
