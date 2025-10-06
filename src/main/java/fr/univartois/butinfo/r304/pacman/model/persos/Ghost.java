package fr.univartois.butinfo.r304.pacman.model.persos;

import fr.univartois.butinfo.r304.pacman.model.IAnimated;
import fr.univartois.butinfo.r304.pacman.model.PacmanGame;
import fr.univartois.butinfo.r304.pacman.model.animated.AbstractAnimated;
import fr.univartois.butinfo.r304.pacman.model.pac_gommes;
import fr.univartois.butinfo.r304.pacman.model.persos.comportements.Comportement;
import fr.univartois.butinfo.r304.pacman.model.persos.comportements.ComportementAleatoire;
import fr.univartois.butinfo.r304.pacman.view.Sprite;

public class Ghost extends AbstractAnimated {

    private final String color;
    private Comportement comportement;

    public Ghost(PacmanGame game, double xPosition, double yPosition, Sprite sprite, String color, Comportement comportement) {
        super(game, xPosition, yPosition, sprite);
        this.color = color;
        this.comportement = comportement;
    }

    public String getColor() {
        return color;
    }

    public void setComportement(Comportement comportement) {
        this.comportement = comportement;
    }

    @Override
    public void onSpawn() {
        this.setComportement(new ComportementAleatoire());
        // Le comportement initial peut être défini ici si nécessaire
    }

    @Override
    public boolean onStep(long delta) {
        comportement.nextMove(this, game);
        return super.onStep(delta);
    }

    @Override
    public void onCollisionWith(IAnimated other) {
        other.onCollisionWithGhost(this);
    }

    @Override
    public void onCollisionWithPacman(PacMan pacman) {
    }

    @Override
    public void onCollisionWithGhost(Ghost ghost) {
    }

    @Override
    public void onCollisionWithPac_gommes(pac_gommes gommes) {
    }
}
