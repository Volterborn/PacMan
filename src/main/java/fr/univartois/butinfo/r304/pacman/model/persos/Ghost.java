package fr.univartois.butinfo.r304.pacman.model.persos;

import fr.univartois.butinfo.r304.pacman.model.IAnimated;
import fr.univartois.butinfo.r304.pacman.model.PacmanGame;
import fr.univartois.butinfo.r304.pacman.model.animated.AbstractAnimated;
import fr.univartois.butinfo.r304.pacman.model.bonus.pac_gommes;
import fr.univartois.butinfo.r304.pacman.model.persos.comportements.Comportement;
import fr.univartois.butinfo.r304.pacman.model.persos.comportements.ComportementAleatoire;
import fr.univartois.butinfo.r304.pacman.view.Sprite;
import fr.univartois.dpprocessor.designpatterns.strategy.*;

@StrategyDesignPattern(strategy = Comportement.class, participant = StrategyParticipant.CONTEXT)
public class Ghost extends AbstractAnimated {

    private final String color;
    private Comportement comportement;
    private long tempsDepuisDernierMouvement = 0;
    private static final long INTERVALE_DE_TEMPS_AVANT_NOUVEAU_MOUVEMENT = 500; // millisecondes

    /**
     * Crée une nouvelle instance de Ghost.
     * @param game Le jeu Pac-Man auquel ce fantôme appartient.
     * @param xPosition La position initiale en X du fantôme.
     * @param yPosition La position initiale en Y du fantôme.
     * @param sprite Le sprite représentant le fantôme.
     * @param color La couleur du fantôme.
     */
    public Ghost(PacmanGame game, double xPosition, double yPosition, Sprite sprite, String color) {
        super(game, xPosition, yPosition, sprite);
        this.color = color;
        this.comportement = new ComportementAleatoire();
    }

    public String getColor() {
        return color;
    }

    public void setComportement(Comportement comportement) {
        this.comportement = comportement;
    }

    @Override
    public void onSpawn() {
        this.setComportement(new ComportementAleatoire()); //Le comportement initial de tous les fantômes est aléatoire
    }

    @Override
    public boolean onStep(long delta) {
        tempsDepuisDernierMouvement += delta;
        
        // Ne change de direction que si assez de temps s'est écoulé ou si un obstacle est rencontré
        boolean moved = super.onStep(delta);
        game.checkTeleport(this);
        
        if (!moved || tempsDepuisDernierMouvement >= INTERVALE_DE_TEMPS_AVANT_NOUVEAU_MOUVEMENT) {
            comportement.nextMove(this, game);
            tempsDepuisDernierMouvement = 0;
        }
        
        return moved;
    }

    @Override
    public void onCollisionWith(IAnimated other) {
        other.onCollisionWithGhost(this);
    }

    @Override
    public void onCollisionWithPacman(PacMan pacman) {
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
