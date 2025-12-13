package fr.univartois.butinfo.r304.pacman;

import java.io.IOException;

import fr.univartois.butinfo.r304.pacman.controller.PacmanController;
import fr.univartois.butinfo.r304.pacman.model.PacmanGame;
import fr.univartois.butinfo.r304.pacman.view.SpriteStore;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * La classe PacmanApplication permet de lancer l'implémentation en JavaFX du jeu Pac-Man.
 *
 * @author Romain Wallon
 * @version 0.2.0 (Corrigée pour un démarrage correct du jeu)
 */
public final class PacmanApplication extends Application {

    private static final int GAME_WIDTH = 1080;
    private static final int GAME_HEIGHT = 720;
    private static final int NB_GHOSTS = 4;

    @Override
    public void start(Stage stage) throws IOException {
        // Chargement de la vue et du contrôleur.
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("view/pacman.fxml"));
        Parent viewContent = fxmlLoader.load();
        PacmanController controller = fxmlLoader.getController();
        controller.setStage(stage);

        // Création du jeu, que l'on lie au contrôleur.
        PacmanGame game = new PacmanGame(
                GAME_WIDTH, GAME_HEIGHT, SpriteStore.getInstance(), NB_GHOSTS);
        controller.setGame(game);
        game.setController(controller);

        // Affichage de la scène et de la fenêtre.
        Scene scene = new Scene(viewContent, GAME_WIDTH, GAME_HEIGHT);
        stage.setScene(scene);
        stage.setTitle("PacmanFX");
        stage.setResizable(false);
        stage.show();

        // ** CORRECTION APPLIQUÉE ICI **
        // On remplace game.prepare() par game.start().
        // La méthode start() s'occupe de tout initialiser (y compris prepare())
        // et de lancer la boucle d'animation.
        game.prepare();
    }

    public static void main(String[] args) {
        launch();
    }
}