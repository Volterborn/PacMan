/**
 * Ce logiciel est distribué à des fins éducatives.
 *
 * Il est fourni "tel quel", sans garantie d'aucune sorte, explicite
 * ou implicite, notamment sans garantie de qualité marchande, d'adéquation
 * à un usage particulier et d'absence de contrefaçon.
 * En aucun cas, les auteurs ou titulaires du droit d'auteur ne seront
 * responsables de tout dommage, réclamation ou autre responsabilité, que ce
 * soit dans le cadre d'un contrat, d'un délit ou autre, en provenance de,
 * consécutif à ou en relation avec le logiciel ou son utilisation, ou avec
 * d'autres éléments du logiciel.
 *
 * (c) 2022-2025 Romain Wallon - Université d'Artois.
 * Tous droits réservés.
 */

package fr.univartois.butinfo.r304.pacman.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.concurrent.CopyOnWriteArrayList;

import fr.univartois.butinfo.r304.pacman.model.bonus.*;
import fr.univartois.butinfo.r304.pacman.model.map.Cell;
import fr.univartois.butinfo.r304.pacman.model.map.GameMap;
import fr.univartois.butinfo.r304.pacman.model.map.IMapGeneratorStrategy;
import fr.univartois.butinfo.r304.pacman.model.map.MapGeneratorFactory;
import fr.univartois.butinfo.r304.pacman.model.persos.Ghost;
import fr.univartois.butinfo.r304.pacman.model.persos.PacMan;
import fr.univartois.butinfo.r304.pacman.model.pac_gommes;
import fr.univartois.butinfo.r304.pacman.view.ISpriteStore;
import fr.univartois.butinfo.r304.pacman.model.persos.etat.GhostWrapper;
import fr.univartois.butinfo.r304.pacman.model.persos.etat.VulnerableEtat;
import fr.univartois.butinfo.r304.pacman.model.persos.etat.BlinkingEtat;
import fr.univartois.butinfo.r304.pacman.model.persos.etat.InvulnerableEtat;
import fr.univartois.butinfo.r304.pacman.view.Sprite;
import javafx.animation.AnimationTimer;
import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;

/**
 * La classe {@link PacmanGame} gère une partie du jeu Pac-Man.
 *
 * @author Romain Wallon
 * @version 1.0.0 (Déplacement par grille)
 */
public final class PacmanGame {

    private int gumsEatenCount = 0;

    /**
     * Le génarateur de nombres aléatoires utilisé dans le jeu.
     */
    public static final Random RANDOM = new Random();

    /**
     * La vitesse de déplacement du joueur (en pixels/s).
     */
    public static final int DEFAULT_SPEED = 150;

    /**
     * La largeur de la carte du jeu (en pixels).
     */
    private final int width;

    /**
     * La hauteur de la carte du jeu (en pixels).
     */
    private final int height;

    /**
     * L'instance de {@link ISpriteStore} permettant de créer les {@link Sprite} du jeu.
     */
    private final ISpriteStore spriteStore;

    /**
     * La carte du jeu.
     */
    private GameMap gameMap;

    /**
     * Le personnage du joueur.
     */
    private PacMan player;

    /**
     * Le nombre de fantômes initialement dans le jeu.
     */
    private int nbGhosts;

    /**
     * Le nombre de pac-gommes initialement dans le jeu.
     */
    private int nbGums;

    /**
     * La liste des objets mobiles du jeu.
     */
    private final List<IAnimated> movingObjects = new CopyOnWriteArrayList<>();

    /**
     * La liste des objets animés du jeu.
     */
    private final List<IAnimated> animatedObjects = new CopyOnWriteArrayList<>();

    /**
     * L'animation du jeu, qui s'assure que les différents objets évoluent.
     */
    private AnimationTimer animation;

    /**
     * Le contrôleur du jeu.
     */
    private IPacmanController controller;

    /**
     * La stratégie de génération de la carte, choisie au hasard.
     */
    private IMapGeneratorStrategy mapGeneratorStrategy;

    /**
     * La direction demandée par le joueur.
     */
    private Direction requestedDirection = Direction.NONE;

    /**
     * La direction actuelle de Pac-Man.
     */
    private Direction currentDirection = Direction.NONE;

    /**
     * Crée une nouvelle instance de PacmanGame.
     *
     * @param gameWidth La largeur de la carte du jeu.
     * @param gameHeight La hauteur de la carte du jeu.
     * @param spriteStore L'instance de {@link ISpriteStore} permettant de créer les
     * {@link Sprite} du jeu.
     * @param nbGhosts Le nombre de fantômes dans le jeu.
     */
    public PacmanGame(int gameWidth, int gameHeight, ISpriteStore spriteStore, int nbGhosts) {
        this.width = gameWidth;
        this.height = gameHeight;
        this.spriteStore = spriteStore;
        this.nbGhosts = nbGhosts;
        this.mapGeneratorStrategy = MapGeneratorFactory.createRandomGenerator();
    }

    /**
     * Modifie le contrôleur avec lequel interagir pour mettre à jour l'affichage.
     *
     * @param controller Le contrôleur avec lequel interagir.
     */
    public void setController(IPacmanController controller) {
        this.controller = controller;
    }

    /**
     * Donne l'instance de {@link ISpriteStore} permettant de créer les {@link Sprite} du
     * jeu.
     *
     * @return L'instance de {@link ISpriteStore} permettant de créer les {@link Sprite}
     * du jeu.
     */
    public ISpriteStore getSpriteStore() {
        return spriteStore;
    }

    /**
     * Donne la largeur de la carte du jeu (en pixels).
     *
     * @return La largeur de la carte du jeu.
     */
    public int getWidth() {
        return width;
    }

    /**
     * Donne la hauteur de la carte du jeu (en pixels).
     *
     * @return La hauteur de la carte du jeu.
     */
    public int getHeight() {
        return height;
    }

    private static final long VULNERABLE_DURATION_MS = 7000;
    public final List <GhostWrapper> ghosts = new CopyOnWriteArrayList<>();

    /**
     * Prépare une partie de Pac-Man avant qu'elle ne démarre.
     */
    public void prepare() {
        gameMap = createMap();
        controller.prepare(gameMap);
    }

    /**
     * Crée la carte du jeu, en utilisant la stratégie de génération choisie.
     *
     * @return La carte du jeu ayant été créée.
     */
    private GameMap createMap() {
        int spriteSize = spriteStore.getSpriteSize();
        int mapHeightInCells = height / spriteSize;
        int mapWidthInCells = width / spriteSize;
        Sprite wallSprite = spriteStore.getSprite("wall");
        return mapGeneratorStrategy.generate(mapHeightInCells, mapWidthInCells, wallSprite);
    }

    /**
     * Démarre la partie de Pac-Man.
     */
    public void start() {
        createAnimated();
        initStatistics();
        this.animation = new GameAnimation(this, movingObjects, animatedObjects);
        animation.start();
    }

    /**
     * Crée les différents objets animés présents au début de la partie.
     */
    private void createAnimated() {
        clearAnimated();
        Sprite pacmanSprite = spriteStore.getSprite( List.of(
                "pacman/closed", "pacman/half-open", "pacman/open", "pacman/half-open"));
        player = new PacMan(this, 0, 0, pacmanSprite, new SimpleIntegerProperty(3), new SimpleIntegerProperty(0));

        // Tente de placer Pac-Man sur la case 'P', sinon spawn aléatoire
        if (!setPositionFromMap(player, 'P')) {
            spawnAnimated(player);
        }

        // 2. Création des Fantômes
        String[] ghostColors = {"red", "pink", "blue", "orange"};
        for (int i = 0; i < nbGhosts; i++) {
            String color = ghostColors[i % ghostColors.length];
            Sprite ghostSprite = spriteStore.getSprite(List.of("ghosts/" + color + "/1", "ghosts/" + color + "/2"));
            Ghost ghost = new Ghost(this, 0, 0, ghostSprite, color);
            GhostWrapper wrapper = new GhostWrapper(this, ghost);
            this.ghosts.add(wrapper);
            ghost.setHorizontalSpeed(DEFAULT_SPEED * 0.8);

            // Tente de placer le fantôme sur une case 'G', sinon spawn aléatoire
            if (!setPositionFromMap(ghost, 'G')) {
                spawnAnimated(ghost);
            }
        }

        nbGums = 0;
        Sprite pacGumSprite = spriteStore.getSprite("pacgum");
        Sprite superPacGumSprite = spriteStore.getSprite("megagum");
        for (Cell cell : gameMap.getEmptyCells()) {
            double x = cell.getColumn() * spriteStore.getSpriteSize();
            double y = cell.getRow() * spriteStore.getSpriteSize();
            char type = cell.getInitialContent();

            if (type == 'O') {
                // C'est une Super-Gomme définie par le plan
                Bonus gum = new Bonus(this, x, y, superPacGumSprite, new mega_gommes());
                addAnimated(gum);
                nbGums++;

            } else if (type == '.') {
                // C'est une Gomme normale définie par le plan
                pac_gommes gum = new pac_gommes(this, x, y, pacGumSprite);
                addAnimated(gum);
                nbGums++;

            } else if (type == '?' && RANDOM.nextDouble() < 0.02) {
                // Fallback : Génération aléatoire si le plan ne précise rien
                Bonus gum = new Bonus(this, x, y, superPacGumSprite, new mega_gommes());
                addAnimated(gum);
                nbGums++;

            } else if (type == '?') {
                pac_gommes gum = new pac_gommes(this, x, y, pacGumSprite);
                addAnimated(gum);
                nbGums++;
            }
        }
    }

    /**
     * Cherche une position spécifique sur la carte (définie par une lettre dans le plan)
     * et place l'objet animé dessus.
     *
     * @param animated L'objet à placer.
     * @param targetChar Le caractère recherché (ex: 'P' pour Pacman, 'G' pour Ghost).
     * @return true si une place a été trouvée, false sinon.
     */
    private boolean setPositionFromMap(IAnimated animated, char targetChar) {
        List<Cell> candidates = new ArrayList<>();
        for (int i = 0; i < gameMap.getHeight(); i++) {
            for (int j = 0; j < gameMap.getWidth(); j++) {
                Cell cell = gameMap.getAt(i, j);
                if (cell.getInitialContent() == targetChar) {
                    candidates.add(cell);
                }
            }
        }

        if (candidates.isEmpty()) {
            return false;
        }

        Cell chosen = candidates.get(RANDOM.nextInt(candidates.size()));
        animated.setX(chosen.getColumn() * spriteStore.getSpriteSize());
        animated.setY(chosen.getRow() * spriteStore.getSpriteSize());
        addMoving(animated);
        return true;
    }

    public void reinit(SimpleIntegerProperty lives, SimpleIntegerProperty score) {
        removeAnimated(player);

        // Création du joueur
        Sprite pacmanSprite = spriteStore.getSprite(List.of(
                "pacman/closed",
                "pacman/half-open",
                "pacman/open",
                "pacman/half-open"
        ));
        player = new PacMan(this, 0, 0, pacmanSprite, lives, score);

        // Spawn Pac-Man sur 'P' ou aléatoire si 'P' n'existe pas
        if (!setPositionFromMap(player, 'P')) {
            spawnAnimated(player);
        }
    }

    /**
     * Initialise les statistiques de cette partie.
     */
    private void initStatistics() {
        controller.bindLife(player.livesProperty());
        controller.bindScore(player.scoreProperty());
    }

    /**
     * Fait apparaître un objet animé sur la carte du jeu (méthode de secours aléatoire).
     *
     * @param animated L'objet à faire apparaître.
     */
    private void spawnAnimated(IAnimated animated) {
        List<Cell> spawnableCells = gameMap.getEmptyCells();
        if (!spawnableCells.isEmpty()) {
            Cell cell = spawnableCells.get(RANDOM.nextInt(spawnableCells.size()));
            animated.setX(cell.getColumn() * spriteStore.getSpriteSize());
            animated.setY(cell.getRow() * spriteStore.getSpriteSize());
            addMoving(animated);
        }
    }

    /**
     * Met à jour la direction du joueur, en le recalant sur la grille si nécessaire.
     * Cette méthode est appelée à chaque tick de l'animation.
     */
    public void updatePlayerDirection() {
        manageGhostStates();
        int spriteSize = spriteStore.getSpriteSize();
        double x = player.getX();
        double y = player.getY();

        // Pour corriger les petites erreurs de calcul de l'ordinateur, on vérifie si Pac-Man est assez proche du
        // centre d'une case, au lieu de vérifier s'il est exactement dessus.
        double tolerance = (DEFAULT_SPEED * 16. / 1000.) / 2.;
        boolean isAligned = (Math.abs(x % spriteSize) < tolerance || Math.abs(x % spriteSize - spriteSize) < tolerance) &&
                (Math.abs(y % spriteSize) < tolerance || Math.abs(y % spriteSize - spriteSize) < tolerance);

        if (isAligned) {
            // On recale Pac-Man sur la grille pour corriger les imprécisions.
            double snappedX = Math.round(x / spriteSize) * spriteSize;
            double snappedY = Math.round(y / spriteSize) * spriteSize;
            player.setX(snappedX);
            player.setY(snappedY);

            // On essaie d'abord d'appliquer la direction demandée par le joueur.
            if (requestedDirection != Direction.NONE && isMovePossible(requestedDirection)) {
                currentDirection = requestedDirection;
                requestedDirection = Direction.NONE;

                // Sinon, on vérifie si on peut continuer dans la direction actuelle.
            } else if (!isMovePossible(currentDirection)) {
                // Si on ne peut pas, c'est qu'on est face à un mur. On s'arrête.
                currentDirection = Direction.NONE;
            }
        }

        // On applique la vitesse correspondant à la direction (qui peut être NONE).
        applyCurrentDirection();
    }

    // Nouvelle méthode pour la gestion du timer
    private void manageGhostStates() {
        long delta = 16; // Approximation du temps écoulé (60 FPS)
        for (GhostWrapper wrapper : this.ghosts) {
            wrapper.onStep(delta);
        }
    }

    public void handlePlayerGhostCollision(Ghost ghost) {
        GhostWrapper wrapper = findWrapperFor(ghost);
        if (wrapper == null) return;

        if (wrapper.getCurrentState() instanceof VulnerableEtat || wrapper.getCurrentState() instanceof BlinkingEtat) {
            // Le fantôme est mangé
            player.addScore(200);


            // On cherche toutes les cellules qui sont des maisons de fantômes ('G')
            List<Cell> ghostHomeCells = new ArrayList<>();
            for (int i = 0; i < gameMap.getHeight(); i++) {
                for (int j = 0; j < gameMap.getWidth(); j++) {
                    if (gameMap.getAt(i, j).getInitialContent() == 'G') {
                        ghostHomeCells.add(gameMap.getAt(i, j));
                    }
                }
            }

            if (!ghostHomeCells.isEmpty()) {
                // Si la carte a une maison, on respawn dedans
                Cell home = ghostHomeCells.get(RANDOM.nextInt(ghostHomeCells.size()));
                ghost.setX(home.getColumn() * spriteStore.getSpriteSize());
                ghost.setY(home.getRow() * spriteStore.getSpriteSize());
            } else {
                // Sinon (carte aléatoire sans 'G'), on respawn aléatoirement
                List<Cell> spawnableCells = gameMap.getEmptyCells();
                if (!spawnableCells.isEmpty()) {
                    Cell cell = spawnableCells.get(RANDOM.nextInt(spawnableCells.size()));
                    ghost.setX(cell.getColumn() * spriteStore.getSpriteSize());
                    ghost.setY(cell.getRow() * spriteStore.getSpriteSize());
                }
            }

            wrapper.changeState(new InvulnerableEtat(this));

        } else if (wrapper.getCurrentState() instanceof InvulnerableEtat) {
            // Pac-Man est tué
            player.loseLife();
            if (player.getLives() > 0) {
                reinit((SimpleIntegerProperty) player.livesProperty(), (SimpleIntegerProperty) player.scoreProperty());
            } else {
                playerIsDead();
            }
        }
    }

    // Nouvelle méthode pour déclencher l'état
    public void makeGhostsVulnerable() {
        for (GhostWrapper wrapper : this.ghosts) {
            VulnerableEtat newState = new VulnerableEtat(this, VULNERABLE_DURATION_MS);
            wrapper.changeState(newState);
        }
    }


    /**
     * Applique la vitesse au joueur en fonction de sa direction actuelle.
     */
    private void applyCurrentDirection() {
        stopMoving();

        double speed = DEFAULT_SPEED * player.getSpeedFactor();

        switch (currentDirection) {
            case UP:
                    player.setVerticalSpeed(-speed);
                    break;

            case DOWN:
                    player.setVerticalSpeed(speed);
                    break;

            case LEFT:
                    player.setHorizontalSpeed(-speed);
                    break;

            case RIGHT:
                    player.setHorizontalSpeed(speed);
                    break;

            default:
                break;
        }
    }

    /**
     * Vérifie si un déplacement dans une direction donnée est possible pour le joueur.
     *
     * @param direction La direction à tester.
     * @return true si le déplacement est possible, false sinon.
     */
    private boolean isMovePossible(Direction direction) {
        if (direction == Direction.NONE) {
            return false;
        }

        int spriteSize = spriteStore.getSpriteSize();
        int currentRow = player.getY() / spriteSize;
        int currentCol = player.getX() / spriteSize;

        switch (direction) {
            case UP:
                currentRow--;
                break;

            case DOWN:
                currentRow++;
                break;

            case LEFT:
                currentCol--;
                break;

            case RIGHT:
                currentCol++;
                break;

            default:
                return false;
        }

        if (currentRow < 0 || currentRow >= gameMap.getHeight() || currentCol < 0 || currentCol >= gameMap.getWidth()) {
            return false;
        }

        return gameMap.getAt(currentRow, currentCol).isEmpty();
    }

    /**
     * Deplacer PacMan vers le haut.
     */
    public void moveUp() {
        requestedDirection = Direction.UP;
    }

    /**
     * Deplacer PacMan vers la droite.
     */
    public void moveRight() {
        requestedDirection = Direction.RIGHT;
    }

    /**
     * Deplacer PacMan vers le bas.
     */
    public void moveDown() {
        requestedDirection = Direction.DOWN;
    }

    /**
     * Deplacer PacMan vers la gauche.
     */
    public void moveLeft() {
        requestedDirection = Direction.LEFT;
    }

    /**
     * Stop le deplacement de PacMan.
     */
    public void stopMoving() {
        player.setVerticalSpeed(0);
        player.setHorizontalSpeed(0);
    }

    /**
     * Récupére la cellule correspondant à la position d'un objet mobile.
     * Il s'agit de la cellule sur laquelle l'objet en question occupe le plus de place.
     *
     * @param animated L'objet mobile dont la cellule doit être récupérée.
     *
     * @return La cellule occupée par l'objet mobile.
     */
    public Cell getCellOf(IAnimated animated) {
        int midX = animated.getX() + (animated.getWidth() / 2);
        int midY = animated.getY() + (animated.getHeight() / 2);
        return getCellAt(midX, midY);
    }

    /**
     * Donne la cellule à la position donnée sur la carte.
     *
     * @param x La position en x de la cellule.
     * @param y La position en y de la cellule.
     *
     * @return La cellule à la position donnée.
     */
    public Cell getCellAt(int x, int y) {
        // On traduit cette position en position dans la carte.
        int row = y / spriteStore.getSpriteSize();
        int column = x / spriteStore.getSpriteSize();
        if (!gameMap.isOnMap(row, column)) {
            return gameMap.getAt(0,0);
        }
        return gameMap.getAt(row, column);
    }

    /**
     * Ajoute un objet mobile dans le jeu.
     *
     * @param object L'objet à ajouter.
     */
    public void addMoving(IAnimated object) {
        movingObjects.add(object);
        addAnimated(object);
    }

    /**
     * Ajoute un objet animé dans le jeu.
     *
     * @param object L'objet à ajouter.
     */
    public void addAnimated(IAnimated object) {
        animatedObjects.add(object);
        controller.addAnimated(object);
        object.onSpawn();
    }

    /**
     * Supprime un objet animé dans le jeu.
     *
     * @param object L'objet à supprimer.
     */
    public void removeAnimated(IAnimated object) {
        animatedObjects.remove(object);
        movingObjects.remove(object);
        object.onDespawn();
        object.onDestruction();
    }

    /**
     * Supprime tous les objets animé dans le jeu.
     */
    private void clearAnimated() {
        for (IAnimated animated : List.copyOf(animatedObjects)) {
            removeAnimated(animated);
        }
        animatedObjects.clear();
        movingObjects.clear();
    }

    public void clear(){
        clearAnimated();
    }

    /**
     * Indique que le joueur a mangé une pac-gomme.
     *
     * @param gum La pac-gomme qui a été mangée.
     */
    public void pacGumEaten(IAnimated gum) {
        nbGums--;
        removeAnimated(gum);
        player.addScore(10);

        gumsEatenCount++;
        if (gumsEatenCount % 70 == 0) {
            spawnRandomBonus();
        }
        if (gumsEatenCount % 140 == 0) {
            spawnSuperBonus();
        }

        if (nbGums <= 0) {
            gameOver("YOU WIN!");
        }
    }

    public void bonusEaten(Bonus bonus) {
        if (bonus.estObligatoire()) {
            nbGums--;
        }
        removeAnimated(bonus);
        if (nbGums <= 0) {
            gameOver("YOU WIN!");
        }
    }

    /**
     * Termine la partie lorsque le joueur est tué.
     */
    public void playerIsDead() {
        gameOver("YOU HAVE BEEN KILLED!");
    }

    /**
     * Termine la partie en cours.
     *
     * @param message Le message indiquant le résultat de la partie.
     */
    private void gameOver(String message) {
        animation.stop();
        controller.gameOver(message);
    }

    public PacMan getPlayer(){
        return player;
    }

    public GameMap getGameMap() {
        return gameMap;
    }

    public GhostWrapper findWrapperFor(Ghost ghost) {
        for (GhostWrapper wrapper : this.ghosts) {
            if (wrapper.getGhost() == ghost) {
                return wrapper;
            }
        }
        return null;
    }

    /**
     * Téléporte tous les fantômes vers la case vide la plus proche du centre.
     * Si le centre est un bloc de mur : déplace au couloir le plus proche
     */
    public void ramenerFantomeAuSpawn(Ghost ghost) {
        List<Cell> ghostHomeCells = new ArrayList<>();
        for (int i = 0; i < gameMap.getHeight(); i++) {
            for (int j = 0; j < gameMap.getWidth(); j++) {
                if (gameMap.getAt(i, j).getInitialContent() == 'G') {
                    ghostHomeCells.add(gameMap.getAt(i, j));
                }
            }
        }

        if (!ghostHomeCells.isEmpty()) {
            // Si la carte a une maison, on respawn dedans
            Cell home = ghostHomeCells.get(RANDOM.nextInt(ghostHomeCells.size()));
            ghost.setX(home.getColumn() * spriteStore.getSpriteSize());
            ghost.setY(home.getRow() * spriteStore.getSpriteSize());
        } else {
            // Sinon (carte aléatoire sans 'G'), on respawn aléatoirement
            List<Cell> spawnableCells = gameMap.getEmptyCells();
            if (!spawnableCells.isEmpty()) {
                Cell cell = spawnableCells.get(RANDOM.nextInt(spawnableCells.size()));
                ghost.setX(cell.getColumn() * spriteStore.getSpriteSize());
                ghost.setY(cell.getRow() * spriteStore.getSpriteSize());
            }
        }
    }

    private void spawnRandomBonus() {
        List<Cell> emptyCells = gameMap.getEmptyCells();
        if (emptyCells.isEmpty()) {
            return;
        }

        Cell cell = emptyCells.get(RANDOM.nextInt(emptyCells.size()));
        double x = cell.getColumn() * spriteStore.getSpriteSize();
        double y = cell.getRow() * spriteStore.getSpriteSize();

        Bonus bonus;
        if (RANDOM.nextBoolean()) {
            Sprite appleSprite = spriteStore.getSprite("bonus/apple");
            bonus = new Bonus(this, x, y, appleSprite, new Apple());
        } else {
            Sprite galaxianSprite = spriteStore.getSprite("bonus/galaxian");
            bonus = new Bonus(this, x, y, galaxianSprite, new Teleporter());
        }

        addAnimated(bonus);
    }

    private void spawnSuperBonus(){
        List<Cell> emptyCells = gameMap.getEmptyCells();
        if (emptyCells.isEmpty()) {
            return;
        }

        Cell cell = emptyCells.get(RANDOM.nextInt(emptyCells.size()));
        double x = cell.getColumn() * spriteStore.getSpriteSize();
        double y = cell.getRow() * spriteStore.getSpriteSize();

        Sprite appleSprite = spriteStore.getSprite("bonus/bell");
        Bonus bonus = new Bonus(this, x, y, appleSprite, new SuperBonus());

        addAnimated(bonus);
    }
}