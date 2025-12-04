# *Pac-Man* en JavaFX

## Chef de projet: Damien CHIREZ
## Membres du groupe: Alexy RINGARD / Aurora THELLIER / Gauthier DE MASSARY
## Description

Ce projet fournit une implémentation de base du jeu *Pac-Man* en *JavaFX*.
Pour pouvoir développer votre propre implémentation de ce projet, vous devez
en créer une **divergence** en cliquant sur le bouton `Fork` en haut à droite
de cette page.

Lorsque ce sera fait, vous pourrez inviter les membres de votre groupe en tant
que *Developer* pour vous permettre de travailler ensemble sur ce projet.

## Consignes

Vous pouvez retrouver ci-dessous les liens vers les sujets de TP vous guidant
dans le développement de votre projet :

- [Lancement du projet](https://gitlab.univ-artois.fr/enseignements-rwa/modules/but-2/r3-04/tp/-/tree/main/TP03)

## Diagramme de classes

```plantuml
hide empty members

' --------------------------------------- '
' Gestion des images du jeu (les sprites) '
' --------------------------------------- '

abstract class Sprite {
    - imageProperty : ObjectBinding<Image>

    # Sprite(imageProperty : ObjectBinding<Image>)
    + getWidth() : int
    + getHeight() : int
    + imageProperty() : ObjectBinding<Image>
    + {abstract} destroy() : void
}

class StaticSprite extends Sprite {
    - StaticSprite(imageProperty : ObjectBinding<Image>)
    + {static} newInstance(image : Image) : Sprite
    + destroy() : void
}

class AnimatedSprite extends Sprite {
    - timeline : Timeline

    - AnimatedSprite(imageProperty : ObjectBinding<Image>, timeline : Timeline)
    + {static} newInstance(images : ObservableList<Image>, frameRate : int) : Sprite
    + destroy() : void
}

interface ISpriteStore {
    + {static} DEFAULT_SPRITE_SIZE : int
    + {static} DEFAULT_FRAME_RATE : int

    + {abstract} getSprite(identifier : String) : Sprite
    + getSprite(identifiers : String[]) : Sprite
    + getSprite(frameRate : int, identifiers : String[]) : Sprite
    + getSprite(identifiers : List<String>) : Sprite
    + {abstract} getSprite(frameRate : int, identifiers : List<String>) : Sprite
    + getSpriteSize() : int
}

class SpriteStore implements ISpriteStore {
    - spriteCache : Map<String, Sprite>

    + getSprite(identifier : String) : Sprite
    + getSprite(frameRate : int, identifiers : List<String>) : Sprite
    - loadImage(name : String) : Image
}

ISpriteStore --> Sprite : << crée >>

' -------------------------- '
' Gestion de la carte du jeu '
' -------------------------- '

class GameMap {
    - height : int
    - width : int
    - cells : Cell[][]

    + GameMap(height : int, width : int)
    - init() : void
    + getHeight() : int
    + getWidth() : int
    + isOnMap(row : int, column : int) : boolean
    + getAt(row : int, column : int) : Cell
    + setAt(row : int, column : int, cell : Cell) : void
    + getEmptyCells() : List<Cell>
}

class Cell {
    - row : int
    - column : int
    - spriteProperty : ObjectProperty<Sprite>
    - wallProperty : ObjectProperty<Wall>
    - imageProperty : ObjectProperty<Image>

    # Cell(row : int, column : int)
    + Cell(sprite : Sprite)
    + Cell(wall : Wall)
    + getRow() : int
    + getColumn() : int
    + getWidth() : int
    + getHeight() : int
    + isEmpty() : boolean
    + getSprite() : Sprite
    + spriteProperty() : ObjectProperty<Sprite>
    + getWall() : Wall
    + wallProperty() : ObjectProperty<Wall>
    + imageProperty() : ObjectProperty<Image>
    + replaceBy(cell : Cell) : void
}

class Wall {
    - sprite : Sprite

    + Wall(sprite : Sprite)
    + getSprite() : Sprite
}

GameMap *-- "*" Cell

Cell o-- "1" Wall
Cell o-- "1" Sprite

Wall o-- "1" Sprite

' -------------------- '
' Gestion de la partie '
' -------------------- '

class PacmanGame {
    + {static} RANDOM : Random
    + {static} DEFAULT_SPEED : int
    - width : int
    - height : int
    - spriteStore : ISpriteStore
    - gameMap : GameMap
    - player : IAnimated
    - nbGhosts : int
    - nbGums : int
    - movingObjects : List<IAnimated>
    - animatedObjects : List<IAnimated>
    - animation : AnimationTimer
    - controller : IPacmanController

    + PacmanGame(gameWidth : int, gameHeight : int, spriteStore : ISpriteStore, nbGhosts : int)
    + setController(controller : IPacmanController) : void
    + getSpriteStore() : ISpriteStore
    + getWidth() : int
    + getHeight() : int
    + prepare() : void
    + start() : void
    - createMap() : GameMap
    - createAnimated() : void
    - initStatistics() : void
    - spawnAnimated(animated : IAnimated): void
    + moveUp() : void
    + moveRight() : void
    + moveDown() : void
    + moveLeft() : void
    + stopMoving() : void
    - getCellOf(animated : IAnimated) : Cell
    + getCellAt(x : int, y : int) : Cell
    + addMoving(object : IAnimated) : void
    + addAnimated(object : IAnimated) : void
    + removeAnimated(object : IAnimated) : void
    - clearAnimated() : void
    + pacGumEaten(gum : IAnimated) : void
    + playerIsDead() : void
    - gameOver(message : String) : void
}

interface IAnimated {
    + {abstract} getWidth() : int
    + {abstract} getHeight() : int
    + {abstract} setX(xPosition : double) : void
    + {abstract} getX() : int
    + {abstract} xProperty() : DoubleProperty
    + {abstract} setY(yPosition : double) : void
    + {abstract} getY() : int
    + {abstract} yProperty() : DoubleProperty
    + {abstract} setHorizontalSpeed(speed : double) : void
    + {abstract} getHorizontalSpeed() : double
    + {abstract} setVerticalSpeed(speed : double) : void
    + {abstract} getVerticalSpeed() : double
    + {abstract} setSprite(sprite : Sprite) : void
    + {abstract} getSprite() : Sprite
    + {abstract} spriteProperty() : ObjectProperty<Sprite>
    + {abstract} imageProperty() : ObjectProperty<Image>
    + {abstract} setDestroyed(destroyed : boolean) : void
    + {abstract} isDestroyed() : boolean
    + {abstract} destroyedProperty() : BooleanProperty
    + {abstract} onCreation() : void
    + {abstract} onSpawn() : void
    + {abstract} onStep(timeDelta : long) : boolean
    + {abstract} isCollidingWith(other : IAnimated) : boolean
    + {abstract} onCollisionWith(other : IAnimated) : void
    + {abstract} onDespawn() : void
    + {abstract} onDestruction() : void
    + {abstract} self() : IAnimated
}

interface IPacmanController {
    + {abstract} setGame(game : PacmanGame) : void
    + {abstract} prepare(map : GameMap) : void
    + {abstract} bindScore(scoreProperty : IntegerExpression) : void
    + {abstract} bindLife(lifeProperty : IntegerExpression) : void
    + {abstract} addAnimated(movable : IAnimated) : void
    + {abstract} gameOver(endMessage : String) : void
    + {abstract} reset() : void
}

class GameAnimation {
    - previousTimestamp : long
    - movingObjects : List<IAnimated>
    - animatedObjects : List<IAnimated>

    + GameAnimation(movingObjects : List<IAnimated>, animatedObjects : List<IAnimated>)
    + start(): void
    + handle(now : long) : void
    - updateObjects(delta : long) : void
    - checkCollisions() : void
}

PacmanGame o-- "1" ISpriteStore
PacmanGame o-- "1" GameMap
PacmanGame o-- "*" IAnimated
PacmanGame o-- "1" GameAnimation
PacmanGame o-- "1" IPacmanController

GameAnimation o-- "*" IAnimated

' --------------------------------- '
' Gestion de base des objets animés '
' --------------------------------- '

abstract class AbstractAnimated implements IAnimated {
    - {static} MARGIN : int
    # game : PacmanGame
    # xPosition : DoubleProperty
    # yPosition : DoubleProperty
    # horizontalSpeed : double
    # verticalSpeed : double
    # destroyed : BooleanProperty
    # sprite : ObjectProperty<Sprite>
    # image : ObjectProperty<Image>

    # AbstractAnimated(game : PacmanGame, xPosition : double, yPosition : double, sprite : Sprite)
    + getWidth() : int
    + getHeight() : int
    + setX(xPosition : double) : void
    + getX() : int
    + xProperty() : DoubleProperty
    + setY(yPosition : double) : void
    + getY() : int
    + yProperty() : DoubleProperty
    + setHorizontalSpeed(speed : double) : void
    + getHorizontalSpeed() : double
    + setVerticalSpeed(speed : double) : void
    + getVerticalSpeed() : double
    + setSprite(sprite : Sprite) : void
    + getSprite() : Sprite
    + spriteProperty() : ObjectProperty<Sprite>
    + imageProperty() : ObjectProperty<Image>
    + setDestroyed(destroyed : boolean) : void
    + isDestroyed() : boolean
    + destroyedProperty() : BooleanProperty
    + onCreation() : void
    + onSpawn() : void
    + onStep(delta : long) : boolean
    - isOnWall(x : int, y : int) : boolean
    + isCollidingWith(other : IAnimated) : boolean
    + onDespawn() : void
    + onDestruction() : void
    + self() : IAnimated
    + hashCode() : int
    + equals(obj : Object) : boolean
}

AbstractAnimated o-- "1" PacmanGame
AbstractAnimated o-- "1" Sprite

' ----------------- '
' Contrôleur JavaFX '
' ----------------- '

class PacmanController implements IPacmanController {
    - game : PacmanGame
    - stage : Stage
    - backgroundPane : GridPane
    - animatedPane : Pane
    - message : Label
    - score : Label
    - life : Label
    - started : boolean

    + setGame(game : PacmanGame) : void
    + setStage(stage : Stage) : void
    - addKeyListeners() : void
    + prepare(map : GameMap) : void
    - createBackground(map : GameMap) : void
    + bindScore(scoreProperty : IntegerExpression) : void
    + bindLife(lifeProperty : IntegerExpression) : void
    + addAnimated(animated : IAnimated) : void
    + gameOver(endMessage : String) : void
    + reset() : void
}
class BorderMapGenerator implements IMapGeneratorStrategy {
    + generateMap(height : int, width : int) : GameMap
}

class PrecisePacmanMapController implements IMapGeneratorStrategy{
    + {static} LAYOUT : String[]
    + generateMap(height : int, width : int) : GameMap
}

class MapGenerator {
    - strategy : IMapGeneratorStrategy

    + MapGenerator(strategy : IMapGeneratorStrategy)
    + setStrategy(strategy : IMapGeneratorStrategy) : void
    + generateMap(height : int, width : int) : GameMap
}

class MapGeneratorFactory {
    + {static} createGenerator(type : String) : MapGenerator
}

interface Comportement{
 + nextMove(ghost : Ghost, game : PacmanGame) : void
}

class ComportementAleatoire implements Comportement{
 + nextMove(ghost : Ghost, game : PacmanGame) : void
}

class ComportementChasseur implements Comportement{
 + nextMove(ghost : Ghost, game : PacmanGame) : void
}

class ComportementFuyard implements Comportement{
    + nextMove(ghost : Ghost, game : PacmanGame) : void
}

class pac_gommes extends AbstractAnimated {
    + pac_gommes(game : PacmanGame, xPosition : double, yPosition : double, sprite : Sprite)
    + onCreation() : void
    + onCollisionWith(other : IAnimated) : void
}

class Ghost extends AbstractAnimated {
    - comportement : Comportement

    + Ghost(game : PacmanGame, xPosition : double, yPosition : double, sprite : Sprite, comportement : Comportement)
    + onCreation() : void
    + onStep(delta : long) : boolean
    + onCollisionWith(other : IAnimated) : void
}

class Pacman extends AbstractAnimated {
    - lives : IntegerProperty
    - score : IntegerProperty
    - speedFactor : DoubleProperty 
    + Pacman(game : PacmanGame, xPosition : double, yPosition : double, sprite : Sprite)
    + setSpeedFactor(factor : double) : void
    + getSpeedFactor() : double
    + getLives() : int
    + livesProperty() : IntegerProperty
    + getScore() : int
    + scoreProperty() : IntegerProperty
    + addScore(points : int) : void
    + loseLife() : void
    + onCreation() : void
    + onCollisionWith(other : IAnimated) : void
}

interface IMapGeneratorStrategy {
    + generateMap(height : int, width : int) : GameMap
}

class Apple implements IBonusStrategy {
    + appliquerEffet(game : PacmanGame) : void
    + estObligatoire() : boolean
}

class Bonus extends AbstractAnimated {
    - bonusStrategy : IBonusStrategy
    + Bonus(game : PacmanGame, xPosition : double, yPosition : double, sprite : Sprite, bonusStrategy : IBonusStrategy)
    + getBonusStrategy() : IBonusStrategy
    + estObligatoire() : boolean
    + onCollisionWithPacman() : void
}

class mega_gommes extends Bonus {
    + appliquerEffet(game : PacmanGame): void
    + estObligatoire() : boolean
}
interface IBonusStrategy {
    + appliquerEffet(game : PacmanGame) : void
    + estObligatoire() : boolean
}
class SuperBonus implements IBonusStrategy { 
    - random : Random
    - bonusList : List<IBonusStrategy>
    + SuperBonus()
    + appliquerEffet(game : PacmanGame) : void
    + estObligatoire() : boolean
}
class Teleporter implements IBonusStrategy {
    + appliquerEffet(game : PacmanGame) : void
    + estObligatoire() : boolean
}
class BlinkingEtat implements GhostState {
  - game : PacmanGame
  - duration : long
  - startTime : long
  - SPEED_FACTOR : double = 0.5
  - AFRAID_SPRITES_NAMES : List<String>
  + BlinkingEtat(game : PacmanGame, duration : long)
  + handlePacManCollision(ghost : Ghost) : void
  + getSprite() : sprite
  + getSpeedFactor() : double
  + onStateEnter(ghost : Ghost) : void
  + onStateEnd(ghost : Ghost) : void
  + getDurationMs() : long
  + getStartTime() : long
}

interface GhostState {
    + handlePacManCollision(ghost : Ghost) : void
    + getSprite() : Sprite
    + getSpeedFactor() : double
    + onStateEnter(ghost : Ghost) : void
    + onStateEnd(ghost : Ghost) : void
}
class GhostWrapper {
    - ghost : Ghost 
    - currentState : GhostState
    - game : PacmanGame
    - BLINKING_DURATION_MS : long
    - showAfraidSprite : boolean
    - blinkCounter : int
    + GhostWrapper(ghost : Ghost, game : PacmanGame)
    + getSpriteForCurrentState() : Sprite
    + updateSpriteAndSpeed() : void
    + changeState(newState : GhostState) : void
    + onStep(delta : long) : void
    + handlePacManCollision() : void
    + getGhost() : Ghost
    + getGhostCurrent() : GhostState
}

class InvulnerableEtat implements GhostState {
  - game : PacmanGame
  - speedFactor : double
  - RANDOM_DURATION_MS : long
  - startTime : long
  - isRandomPhase : boolean
  + InvulnerableEtat(game : PacmanGame)
  + handlePacManCollision(ghost : Ghost) : void
  + getSprite() : sprite
  + getSpeedFactor() : double
  + onStateEnter(ghost : Ghost) : void
  + onStateEnd(ghost : Ghost) : void
  + isRandomPhase() : boolean
  + setRandomPhase(randomPhase : boolean) : void
  + getStartTime() : long
}

class VulnerableEtat implements GhostState {
  - game : PacmanGame
  - durationMs : long
  - startTime : long
  - SPEED_FACTOR : double
  - VULNERABLE_SPRITES_NAMES : List<String>
  + VulnerableEtat(game : PacmanGame)
  + handlePacManCollision(ghost : Ghost) : void
  + getSprite() : sprite
  + getSpeedFactor() : double
  + onStateEnter(ghost : Ghost) : void
  + onStateEnd(ghost : Ghost) : void
  + getStartTime() : long
  + getDurationMs() : long
}

MapGenerator o-- "1" IMapGeneratorStrategy
MapGeneratorFactory ..> MapGenerator 
Ghost o-- "1" Comportement
Bonus o-- "1" IBonusStrategy
SuperBonus o-- "*" IBonusStrategy
PacmanController o-- "1" PacmanGame
```

## Tâches réalisées

### Jalon n°1 - TP n°3

| Fonctionnalité                             | Terminée ? | Auteur(s)                       |
| ------------------------------------------ | ---------- |---------------------------------|
| Gestion des collisions spécifiques         |     X      | Damien Chirez                   |
| Représentation des pac-gommes              |     X      | Damien Chirez                   |
| Représentation de Pac-Man                  |     X      | Alexy Ringard                   |
| Intégration de Pac-Man dans la partie      |     X      | Alexy Ringard                   |
| Représentation des fantômes                |     X      | Alexy Ringard / Aurora Thellier |
| Intégration des fantômes dans la partie    |     X      | Alexy Ringard / Aurora Thellier |
| Création de la carte du jeu                |     X      | Gauthier De Massary             |
| Ajout des pac-gommes sur la carte          |     X      | Gauthier De Massary             |


utilisation des ia : 
- génération d'une liste pour la création de map test
- génération de DocString 

### Jalon n°2 - TP n°4

| Fonctionnalité                             | Patron de Conception ? | Terminée ? | Auteur(s)                                         |
| ------------------------------------------ |------------------------|------------|---------------------------------------------------|
| Variantes de génération de labyrinthe      | Strategy               | X          | Damien Chirez, Gauthier De Massary, Alexy Ringard |
| Complétion d'un labyrinthe existant        | Strategy               | X          | Damien Chirez, Gauthier De Massary, Alexy Ringard |
| Variantes de déplacement pour les fantômes | Strategy               | X          | Aurora Thellier                                   |

### Jalon n°3 - TP n°5

| Fonctionnalité                             | Patron de Conception ? | Terminée ?                                                                         | Auteur(s)           |
| ------------------------------------------ |------------------------|------------------------------------------------------------------------------------|---------------------|
| Pac-Man vulnérable                         | Etat                   | X                                                                                  | De Massary Gauthier |
| Pac-Man invulnérable                       | Etat                   | X                                                                                  | De Massary Gauthier |
| Fantômes vulnérables                       | Etat                   | X                                                                                  | Ringard Alexy       |
| Fantômes fuyants                           | Strategie              | reste dans les corners par moment...                                               | De Massary Gauthier |
| Fantômes presque invulnérables             | Etat                   | X                                                                                  | De Massary Gauthier |
| Fantômes invulnérables                     | Etat                   | X                                                                                  | Ringard Alexy       |
| Réutilisation des fantômes existants       | Etat                   | faire une animation (nouvelle état?)<br/> definir un spawn fixe pour les fantomes? | De Massary Gauthier |
| Ajout des méga-gommes                      | Decorateur             | X                                                                                  | Ringard Alexy       |

### Jalon n°4 - TP n°6


| Fonctionnalité                                       | Patron de Conception ? | Terminée ? | Auteur(s)     |
| ---------------------------------------------------- |------------------------|------------|---------------|
| Définition d'un seul `SpriteStore`                   | Singleton              | X          | Ringard Alexy |
| Définition d'une seule instance quand c'est possible | Singleton              | X           | Ringard Alexy |
| Ajout des bonus (préciser lesquels)                  | Strategy               | X          | Aurora T.     |
| Ajout des bonus multiples                            |                        |            |               |
| Gestion des différents niveaux                       |                        |            |               |



### Jalon n°5 - TP n°7

| Fonctionnalité                             | Patron de Conception ? | Terminée ? | Auteur(s)                                     |
| ------------------------------------------ | ---------------------- | ---------- | --------------------------------------------- |
| Correction des avertissements              |                        |            |                                               |
| Correction des défauts sur *SonarQube*     |                        |            |                                               |
| Rangement des classes en paquetages        |                        |            |                                               |
| Modularisation du projet                   |                        |            |                                               |

