package model.forme.factory;

import java.awt.Color;
import java.util.*;

import model.forme.Forme;

/**
 * Classe permettant de tirer aléatoirement une Factory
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
     * Méthode pour créer la forme
     * @param x abscisse du point en haut a gauche
     * @param y ordonnée du point en haut a gauche
     * @param couleur Couleur de la figure
     * @param xtaille abscisse utilisée pour calculée la taille de la forme
     * @param ytaille ordonnée utilisée pour calculée la taille de la forme
     * @return une forme créé
     */
    @Override
    public Forme createForme(int x, int y, Color couleur, int xtaille, int ytaille) {
        int index = random.nextInt(factories.size());
        return factories.get(index).createForme(x, y, couleur, xtaille, ytaille);
    }
    
}
