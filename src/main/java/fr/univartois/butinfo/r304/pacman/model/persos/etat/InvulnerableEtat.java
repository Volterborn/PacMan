package fr.univartois.butinfo.r304.pacman.model.persos.etat;

import fr.univartois.butinfo.r304.pacman.model.PacmanGame;
import fr.univartois.butinfo.r304.pacman.model.persos.Ghost;
import fr.univartois.butinfo.r304.pacman.model.persos.comportements.ComportementAleatoire;
import fr.univartois.butinfo.r304.pacman.model.persos.comportements.ComportementChasseur;
import fr.univartois.butinfo.r304.pacman.view.ISpriteStore;
import fr.univartois.butinfo.r304.pacman.view.Sprite;

import java.util.List;

public class InvulnerableEtat implements GhostState {

    private final PacmanGame game;
    private final double speedFactor = 0.8; // Vitesse normale

    public static final long RANDOM_DURATION_MS = 2000;
    private long startTime;
    private boolean isRandomPhase = true;

    public InvulnerableEtat(PacmanGame game) {
        this.game = game;
    }

    @Override
    public void handlePacManCollision(Ghost ghost) {
        game.playerIsDead();
    }

    @Override
    public Sprite getSprite() {
        return null;
    }


    @Override
    public double getSpeedFactor() {
        return speedFactor;
    }

    @Override
    public void onStateEnd(Ghost ghost) {
        // Pas d'action particulière à la fin de cet état (il est permanent jusqu'au changement)
    }

    @Override
    public void onStateEnter(Ghost ghost) {

        this.startTime = System.currentTimeMillis();
        this.isRandomPhase = true;
        ghost.setComportement(new ComportementAleatoire());

        double speed = PacmanGame.DEFAULT_SPEED * getSpeedFactor();
        ghost.setHorizontalSpeed(speed);
        ghost.setVerticalSpeed(0.0);

    }

    public boolean isRandomPhase(){
        return isRandomPhase;
    }

    public void setRandomPhase(boolean isRandomPhase){
        this.isRandomPhase = isRandomPhase;
    }
    public long getStartTime() {
        return startTime;
    }
}