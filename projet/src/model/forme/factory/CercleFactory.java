package model.forme.factory;

import java.awt.*;

import model.forme.Cercle;
import model.forme.Forme;

/**
 * Factory pour créer des cercle 
 */
public class CercleFactory implements FormeFactory {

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
        double distance = Math.sqrt(Math.pow(xtaille - x, 2) + Math.pow(ytaille - y, 2));
        int rayon = (int) distance;        
  
        return new Cercle(x, y, rayon, couleur);
    }
    
}
