package model.forme.factory;

import java.awt.Color;
import java.util.*;

import model.forme.Forme;

/**
 * Classe permettant de tirer aléatoirement une Factory
 * @author Nicolas Galot
 */
public class FormeFactoryAlea implements FormeFactory {

    /**
     * Liste de Factory utilisé
     */
    private final ArrayList<FormeFactory> factories;

    /**
     * Object Random pour utiliser l'aléatoire
     */
    private final Random random = new Random();

    /**
     * Constructeur de la classe
     * @param factories Liste des différentes Factory utilisé
     */
    public FormeFactoryAlea(ArrayList<FormeFactory> factories) {
        this.factories = factories;
    }


    /**
     * Méthode qui permet de Créer une forme aléatoire parmi les formes fabriqué par les différentes factory
     * @return une forme aléatoire créer par les factory implémenter
     */
    @Override
    public Forme createForme(int x, int y, Color couleur, int xtaille, int ytaille) {
        int index = random.nextInt(factories.size());
        return factories.get(index).createForme(x, y, couleur, xtaille, ytaille);
    }
    
}
