package model.forme;

import java.awt.*;
import java.util.*;

import model.Forme;

/**
 * Factory construisant des Rectangles de taille aléatoire
 * @author Nicolas Galot
 */
public class RectangleFactory implements FormeFactory {

    /**
     * Object Random pour utilisé l'aléatoire
     */
    private final Random random = new Random();

    // TODO: hard codé par souscis de testing, mais faudra prendre les valeurs de la fenêtre ou faire en sorte qu'on le positionne où on veut
    
    /**
     * Méthode pour créer des Rectangles de taille aléatoire de taille minimum 10*10
     * @return Un rectangle de taille aléatoire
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
