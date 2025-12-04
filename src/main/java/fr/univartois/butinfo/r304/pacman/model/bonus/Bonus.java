package fr.univartois.butinfo.r304.pacman.model.bonus;

import fr.univartois.butinfo.r304.pacman.model.IAnimated;
import fr.univartois.butinfo.r304.pacman.model.PacmanGame;
import fr.univartois.butinfo.r304.pacman.model.animated.AbstractAnimated;
import fr.univartois.butinfo.r304.pacman.model.pac_gommes;
import fr.univartois.butinfo.r304.pacman.model.persos.Ghost;
import fr.univartois.butinfo.r304.pacman.model.persos.PacMan;
import fr.univartois.butinfo.r304.pacman.view.Sprite;
import fr.univartois.dpprocessor.designpatterns.strategy.StrategyDesignPattern;
import fr.univartois.dpprocessor.designpatterns.strategy.StrategyParticipant;

@StrategyDesignPattern(strategy = IBonusStrategy.class, participant = StrategyParticipant.CONTEXT)
public class Bonus extends AbstractAnimated {

    private final IBonusStrategy strategy;

    public Bonus(PacmanGame game, double xPosition, double yPosition, Sprite sprite, IBonusStrategy strategy) {
        super(game, xPosition, yPosition, sprite);
        this.strategy = strategy;
    }

    public IBonusStrategy getStrategy() {
        return strategy;
    }

    public boolean estObligatoire() {
        return strategy.estObligatoire();
    }

    @Override
    public void onCollisionWithPacman(PacMan pacman) {
        strategy.appliquerEffet(game);
        game.bonusEaten(this);
        setDestroyed(true);
    }

    @Override
    public void onCollisionWith(IAnimated other) {
        // Pas d'actions
    }

    @Override
    public void onCollisionWithGhost(Ghost ghost) {
        // Pas d'actions
    }

    @Override
    public void onCollisionWithPac_gommes(pac_gommes gommes) {
        // Pas d'actions
    }
}