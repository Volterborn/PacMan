package fr.univartois.butinfo.r304.pacman.model.bonus;

import fr.univartois.butinfo.r304.pacman.model.PacmanGame;
import fr.univartois.butinfo.r304.pacman.model.persos.etat.GhostWrapper;
import fr.univartois.dpprocessor.designpatterns.strategy.StrategyDesignPattern;
import fr.univartois.dpprocessor.designpatterns.strategy.StrategyParticipant;

/**
 * Bonus qui consiste à téléporter les 4 fantômes au centre de la carte
 */
@StrategyDesignPattern(strategy = IBonusStrategy.class, participant = StrategyParticipant.IMPLEMENTATION)
public class Teleporter implements IBonusStrategy {

    @Override
    public void appliquerEffet(PacmanGame game) {
        for(GhostWrapper ghost : game.ghosts) {
            game.ramenerFantomeAuSpawn(ghost.getGhost());
        }
    }

    @Override
    public boolean estObligatoire() {
        return false; // Optionnel
    }
}