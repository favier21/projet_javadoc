package model.forme.factory;

import java.awt.*;

import model.forme.Forme;
import model.forme.RectangleForme;

/**
 * Factory construisant des Rectangles de taille aléatoire
 * @author Nicolas Galot
 */
public class RectangleFactory implements FormeFactory {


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
            longueur =  y - ytaille;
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
