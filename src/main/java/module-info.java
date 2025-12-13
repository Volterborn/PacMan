module fr.univartois.butinfo.r304.pacman {
    // b. Exporter vos paquetages pour qu'ils soient accessibles
    exports fr.univartois.butinfo.r304.pacman;
    exports fr.univartois.butinfo.r304.pacman.model;
    exports fr.univartois.butinfo.r304.pacman.view;
    exports fr.univartois.butinfo.r304.pacman.controller;
    exports fr.univartois.butinfo.r304.pacman.model.persos;
    exports fr.univartois.butinfo.r304.pacman.model.animated;
    exports fr.univartois.butinfo.r304.pacman.model.persos.comportements;
    exports fr.univartois.butinfo.r304.pacman.model.persos.etat;
    exports fr.univartois.butinfo.r304.pacman.model.map;
    exports fr.univartois.butinfo.r304.pacman.model.bonus;

    // c. Les modules JavaFX requis
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.graphics;


    requires fr.univartois.dpprocessor;



    // f. IMPORTANT : Ouvrir l'accès pour JavaFX (réflexion)
    // Cela permet à JavaFX d'injecter les composants (@FXML) dans votre contrôleur.
    // Remplacez 'fr.univartois.butinfo.r304.pacman' par le paquetage
    // exact où se trouve votre classe Contrôleur.
    opens fr.univartois.butinfo.r304.pacman.controller to javafx.fxml;
}