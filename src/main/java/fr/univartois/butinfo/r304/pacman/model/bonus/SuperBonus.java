package fr.univartois.butinfo.r304.pacman.model.bonus;

import fr.univartois.butinfo.r304.pacman.model.PacmanGame;
import fr.univartois.butinfo.r304.pacman.model.persos.etat.GhostWrapper;
import fr.univartois.dpprocessor.designpatterns.strategy.StrategyDesignPattern;
import fr.univartois.dpprocessor.designpatterns.strategy.StrategyParticipant;
import javafx.animation.PauseTransition;
import javafx.util.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@StrategyDesignPattern(strategy = IBonusStrategy.class, participant = StrategyParticipant.IMPLEMENTATION)
public class SuperBonus implements IBonusStrategy {

    private final Random random = new Random();
    
    /**
     * Liste des stratégies de bonus possibles
     */
    private final List<IBonusStrategy> bonusStrategies;
    
    public SuperBonus() {
        // Initialisation de la liste des stratégies de bonus
        bonusStrategies = new ArrayList<>();

        bonusStrategies.add(new Apple());
        bonusStrategies.add(new Teleporter());
        bonusStrategies.add(new mega_gommes());
    }
    
    /**
     * Applique un effet de bonus aléatoire parmi les bonus disponibles
     * @param game Le jeu en cours.
     */
    @Override
    public void appliquerEffet(PacmanGame game) {
        // Créer une copie de la liste pour éviter les problèmes de concurrence
        List<IBonusStrategy> availableBonuses = new ArrayList<>(bonusStrategies);
        
        // Sélectionner et appliquer un premier bonus aléatoire
        if (!availableBonuses.isEmpty()) {
            IBonusStrategy firstBonus = availableBonuses.remove(random.nextInt(availableBonuses.size()));
            firstBonus.appliquerEffet(game);
            
            // Si on a encore des bonus disponibles, en appliquer un deuxième
            if (!availableBonuses.isEmpty()) {
                IBonusStrategy secondBonus = availableBonuses.get(random.nextInt(availableBonuses.size()));
                secondBonus.appliquerEffet(game);
            }
        }
    }

    @Override
    public boolean estObligatoire() {
        return false;
    }
}