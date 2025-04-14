package model.forme.factory;

import java.awt.Color;

import model.forme.Forme;

/**
 * Interface pour les différentes Factory
 */
public interface FormeFactory {

    /**
     * Méthode pour créer la forme
     * @param x abscisse du point en haut a gauche
     * @param y ordonnée du point en haut a gauche
     * @param couleur Couleur de la figure
     * @param xtaille abscisse utilisée pour calculée la taille de la forme
     * @param ytaille ordonnée utilisée pour calculée la taille de la forme
     * @return une forme créé
     */
    Forme createForme(int x, int y, Color couleur, int xtaille, int ytaille);
}
