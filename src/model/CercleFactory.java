package model;

import java.awt.*;
import java.util.*;

/**
 * Factory pour créer des cercle de taille aléatoire
 * @author Nicolas Galot
 */
public class CercleFactory implements FormeFactory {

    /**
     * Object Random pour avoir de l'aléatoire
     */
    private final Random random = new Random();

    // TODO: hard codé par souscis de testing, mais faudra prendre les valeurs de la fenêtre ou faire en sorte qu'on le positionne où on veut
    
    /**
     * Méthode pour créer un cercle de taille aléatoire avec un rayon minimal de 10 
     * @return Un cercle de taille aléatoire
     */
    @Override
    public Forme createForme() {
        int x = random.nextInt(700) + 50;
        int y = random.nextInt(500) + 50;
        int rayon = random.nextInt(30) + 10;
        Color couleur = Color.RED;
        
        /*
         * si on veut ajouter aussi le délire de la couleur, c'est aussi simple que ça
         * sinon on peut aussi juste faire une liste de couleur possible, et faire en sorte que avec une selection de forme on puisse faire une rotation
         */
        // Color couleur = new Color(random.nextInt(256), random.nextInt(256), random.nextInt(256));

        
        
        return new Cercle(x, y, rayon, couleur);
    }
    
}
