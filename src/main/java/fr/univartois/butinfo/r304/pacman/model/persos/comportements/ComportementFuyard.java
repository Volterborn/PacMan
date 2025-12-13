package fr.univartois.butinfo.r304.pacman.model.persos.comportements;

import fr.univartois.butinfo.r304.pacman.model.PacmanGame;
import fr.univartois.butinfo.r304.pacman.model.map.Cell;
import fr.univartois.butinfo.r304.pacman.model.persos.Ghost;
import fr.univartois.butinfo.r304.pacman.model.persos.PacMan;
import fr.univartois.dpprocessor.designpatterns.strategy.*;

@StrategyDesignPattern(strategy = Comportement.class, participant = StrategyParticipant.IMPLEMENTATION)
public class ComportementFuyard implements Comportement{
    private static final double SPEED = 60.0;

    /**
     * Calcule le prochain mouvement du fantôme en fonction de la position de Pac-Man.
     * Le fantôme essaie de fuir Pac-Man en s'éloignant de lui.
     * @param ghost Le fantôme dont le mouvement doit être calculé.
     * @param game L'instance du jeu Pacman.
     */
    @Override
    public void nextMove(Ghost ghost, PacmanGame game) {
        PacMan pacman = game.getPlayer();
        if (pacman == null) {
            return;
        }
        //Distance entre le joueur et le fantôme
        double deltaX = (double) pacman.getX() - ghost.getX();
        double deltaY = (double) pacman.getY() - ghost.getY();
        //Direction de déplacement en fonction de la distance entre le joueur et le fantôme
        double dirX = Math.signum(-deltaX);
        double dirY = Math.signum(-deltaY);

        // Vérifie si les chemins souhaités sont bloqués
        boolean wallInDirX = isWallAhead(ghost, game, dirX, 0);
        boolean wallInDirY = isWallAhead(ghost, game, 0, dirY);

        // Décide s'il faut privilégier le mouvement horizontal ou vertical
        if (Math.abs(deltaX) > Math.abs(deltaY)) {
            // Priorité à l'horizontale
            if (!wallInDirX) {
                moveHorizontally(ghost, dirX);
            } else if (!wallInDirY) {
                moveVertically(ghost, dirY);
            } else {
                // Coincé, essaie de faire demi-tour
                if (!isWallAhead(ghost, game, -dirX, 0)) {
                    moveHorizontally(ghost, -dirX);
                } else {
                    moveVertically(ghost, -dirY);
                }
            }
        } else {
            // Priorité à la verticale
            if (!wallInDirY) {
                moveVertically(ghost, dirY);
            } else if (!wallInDirX) {
                moveHorizontally(ghost, dirX);
            } else {
                // Coincé, essaie de faire demi-tour
                if (!isWallAhead(ghost, game, 0, -dirY)) {
                    moveVertically(ghost, -dirY);
                } else {
                    moveHorizontally(ghost, -dirX);
                }
            }
        }
    }

    /**
     * Vérifie si un mur se trouve juste devant le fantôme dans une direction donnée.
     */
    private boolean isWallAhead(Ghost ghost, PacmanGame game, double dirX, double dirY) {
        // Calcule le point à vérifier, légèrement en avant du fantôme
        int checkX = ghost.getX() + ghost.getWidth() / 2 + (int) (dirX * (ghost.getWidth() / 2 + 2));
        int checkY = ghost.getY() + ghost.getHeight() / 2 + (int) (dirY * (ghost.getHeight() / 2 + 2));

        Cell cell = game.getCellAt(checkX, checkY);
        return cell == null || !cell.isEmpty();
    }

    private void moveHorizontally(Ghost ghost, double dirX) {
        ghost.setHorizontalSpeed(dirX * SPEED);
        ghost.setVerticalSpeed(0);
    }

    private void moveVertically(Ghost ghost, double dirY) {
        ghost.setVerticalSpeed(dirY * SPEED);
        ghost.setHorizontalSpeed(0);
    }
}
