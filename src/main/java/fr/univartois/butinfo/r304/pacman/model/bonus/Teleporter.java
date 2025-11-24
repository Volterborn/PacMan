package fr.univartois.butinfo.r304.pacman.model.bonus;

import fr.univartois.butinfo.r304.pacman.model.PacmanGame;
import fr.univartois.dpprocessor.designpatterns.strategy.StrategyDesignPattern;
import fr.univartois.dpprocessor.designpatterns.strategy.StrategyParticipant;

/**
 * Bonus qui consiste à téléporter les 4 fantômes au centre de la carte
 */
@StrategyDesignPattern(strategy = IBonusStrategy.class, participant = StrategyParticipant.IMPLEMENTATION)
public class Teleporter implements IBonusStrategy {

    @Override
    public void appliquerEffet(PacmanGame game) {
        game.ramenerFantomeAuSpawn();
    }

    @Override
    public boolean estObligatoire() {
        return false; // Optionnel
    }
}