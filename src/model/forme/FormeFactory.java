package model.forme;

import java.awt.Color;

import model.Forme;

/**
 * Interface pour les différentes Factory
 * @author Nicolas Galot
 */
public interface FormeFactory {

    /**
     * Méthode pour créer la forme
     * @param x abscisse du point en haut a gauche
     * @param y ordonnée du point en haut a gauche
     * @param couleur Couleur de la figure
     * @param params Paramètres de la forme
     * @return une forme créé
     */
    Forme createForme(int x, int y, Color couleur, int xtaille, int ytaille);
}
