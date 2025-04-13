package model.forme.factory;

import java.awt.*;
import java.util.*;

import model.forme.Cercle;
import model.forme.Forme;

/**
 * Factory pour créer des cercle de taille aléatoire
 * @author Nicolas Galot
 */
public class CercleFactory implements FormeFactory {

    /**
     * Méthode pour créer un cercle
     * @return Un cercle de taille aléatoire
     */
    @Override
    public Forme createForme(int x, int y, Color couleur, int xtaille, int ytaille) {
        double distance = Math.sqrt(Math.pow(xtaille - x, 2) + Math.pow(ytaille - y, 2));
        int rayon = (int) distance;        
  
        return new Cercle(x, y, rayon, couleur);
    }
    
}
