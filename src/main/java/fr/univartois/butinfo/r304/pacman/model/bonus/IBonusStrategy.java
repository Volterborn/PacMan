package fr.univartois.butinfo.r304.pacman.model.bonus;

import fr.univartois.butinfo.r304.pacman.model.PacmanGame;
import fr.univartois.dpprocessor.designpatterns.strategy.StrategyDesignPattern;
import fr.univartois.dpprocessor.designpatterns.strategy.StrategyParticipant;

@StrategyDesignPattern(strategy = IBonusStrategy.class, participant = StrategyParticipant.INTERFACE)
public interface IBonusStrategy {
    /**
     * Applique l'effet du bonus sur le jeu.
     * @param game Le jeu en cours.
     */
    void appliquerEffet(PacmanGame game);

    /**
     * Indique si ce bonus doit être mangé pour finir le niveau.
     * @return true si c'est une Mega Gomme (ou équivalent), false pour un fruit bonus.
     */
    boolean estObligatoire();
}