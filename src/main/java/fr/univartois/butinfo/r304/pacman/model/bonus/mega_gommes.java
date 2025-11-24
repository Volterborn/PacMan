package fr.univartois.butinfo.r304.pacman.model.bonus;

import fr.univartois.butinfo.r304.pacman.model.PacmanGame;
import fr.univartois.dpprocessor.designpatterns.strategy.StrategyDesignPattern;
import fr.univartois.dpprocessor.designpatterns.strategy.StrategyParticipant;

@StrategyDesignPattern(strategy = IBonusStrategy.class, participant = StrategyParticipant.IMPLEMENTATION)
public class mega_gommes implements IBonusStrategy {

    @Override
    public void appliquerEffet(PacmanGame game) {
        game.getPlayer().addScore(50);
        game.makeGhostsVulnerable();
    }

    @Override
    public boolean estObligatoire() {
        return true; // La Mega Gomme compte pour la victoire
    }
}