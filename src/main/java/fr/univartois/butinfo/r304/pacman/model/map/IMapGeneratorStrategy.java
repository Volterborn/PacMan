package fr.univartois.butinfo.r304.pacman.model.map;

import fr.univartois.butinfo.r304.pacman.view.Sprite;
import fr.univartois.dpprocessor.designpatterns.strategy.StrategyDesignPattern;
import fr.univartois.dpprocessor.designpatterns.strategy.StrategyParticipant;


/**
 * L'interface IMapGeneratorStrategy définit le contrat pour les différentes stratégies
 * de génération de cartes de jeu. C'est la base du patron de conception Stratégie.
 */
@StrategyDesignPattern(strategy = IMapGeneratorStrategy.class, participant = StrategyParticipant.INTERFACE)
public interface IMapGeneratorStrategy {

    /**
     * Génère et retourne une carte de jeu.
     *
     * @param height La hauteur de la carte en nombre de cellules.
     * @param width La largeur de la carte en nombre de cellules.
     * @param wallSprite Le sprite à utiliser pour les murs.
     * @return L'instance de GameMap générée.
     */
    GameMap generate(int height, int width, Sprite wallSprite);

}