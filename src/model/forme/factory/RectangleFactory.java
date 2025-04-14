package model.forme.factory;

import java.awt.*;

import model.forme.Forme;
import model.forme.RectangleForme;

/**
 * Factory construisant des Rectangles
 */
public class RectangleFactory implements FormeFactory {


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
        int longueur = 0;
        int largeur = 0;
        
        if (x > xtaille) {
            longueur =  x - xtaille;
            x = xtaille;
        }
        else{
            longueur =  xtaille - x;
        }
        if (y > ytaille) {
            largeur =  y - ytaille;
            y = ytaille;
        }
        else{
            largeur =  ytaille - y;
        }

        /*
         * si on veut ajouter aussi le délire de la couleur, c'est aussi simple que ça
         * sinon on peut aussi juste faire une liste de couleur possible, et faire en sorte que avec une selection de forme on puisse faire une rotation
         */
        // Color couleur = new Color(random.nextInt(256), random.nextInt(256), random.nextInt(256));

        
        
        return new RectangleForme(x, y, longueur, largeur, couleur);
    }
    
}
