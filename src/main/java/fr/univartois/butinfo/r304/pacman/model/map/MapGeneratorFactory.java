package fr.univartois.butinfo.r304.pacman.model.map;

import java.util.List;
import java.util.Random;

/**
 * La classe MapGeneratorFactory suit le patron de conception Factory.
 * Elle est responsable de la création et de la sélection des stratégies de génération de carte.
 */
public final class MapGeneratorFactory {

    /**
     * Une liste de toutes les stratégies de génération de cartes disponibles dans le jeu.
     */
    private static final List<IMapGeneratorStrategy> GENERATORS = List.of(
            new PrecisePacmanMapGenerator(), // La carte classique
            new BorderMapGenerator()         // La nouvelle carte avec bordures
            // Ajoutez ici toute nouvelle classe de générateur que vous créerez !
    );

    /**
     * Le générateur de nombres aléatoires pour choisir une carte.
     */
    private static final Random RANDOM = new Random();

    /**
     * Constructeur privé pour empêcher l'instanciation de cette classe utilitaire.
     */
    private MapGeneratorFactory() {
        // ne rien faire
    }

    /**
     * Sélectionne et retourne une stratégie de génération de carte au hasard.
     *
     * @return Une instance aléatoire d'une classe implémentant IMapGeneratorStrategy.
     */
    public static IMapGeneratorStrategy createRandomGenerator() {
        int randomIndex = RANDOM.nextInt(GENERATORS.size());
        return GENERATORS.get(randomIndex);
    }
}