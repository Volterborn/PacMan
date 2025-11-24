package fr.univartois.butinfo.r304.pacman.model.bonus;

import fr.univartois.butinfo.r304.pacman.model.PacmanGame;
import fr.univartois.dpprocessor.designpatterns.strategy.StrategyDesignPattern;
import fr.univartois.dpprocessor.designpatterns.strategy.StrategyParticipant;
import javafx.animation.PauseTransition;
import javafx.util.Duration;

@StrategyDesignPattern(strategy = IBonusStrategy.class, participant = StrategyParticipant.IMPLEMENTATION)
public class Apple implements IBonusStrategy {

    /**
     * Double la vitesse de Pacman pendant 10 secondes à partir du moment où il mange la pomme.
     * @param game Le jeu en cours.
     */
    @Override
    public void appliquerEffet(PacmanGame game) {
        game.getPlayer().setSpeedFactor(2.0);

        PauseTransition pause = new PauseTransition(Duration.seconds(10));

        pause.setOnFinished(event -> game.getPlayer().setSpeedFactor(1.0));

        pause.play();
    }

    @Override
    public boolean estObligatoire() {
        return false; // La pomme est un bonus optionnel
    }
}