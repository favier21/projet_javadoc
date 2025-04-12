package model;

import java.awt.*;
import java.util.*;

public class RectangleFactory implements FormeFactory {

    private final Random random = new Random();

    // TODO: hard codé par souscis de testing, mais faudra prendre les valeurs de la fenêtre ou faire en sorte qu'on le positionne où on veut
    @Override
    public Forme createForme() {
        int x = random.nextInt(700) + 50;
        int y = random.nextInt(500) + 50;
        int longueur = random.nextInt(30) + 10;
        int largeur = random.nextInt(30) + 10;

        Color couleur = Color.RED;
        
        /*
         * si on veut ajouter aussi le délire de la couleur, c'est aussi simple que ça
         * sinon on peut aussi juste faire une liste de couleur possible, et faire en sorte que avec une selection de forme on puisse faire une rotation
         */
        // Color couleur = new Color(random.nextInt(256), random.nextInt(256), random.nextInt(256));

        
        
        return new RectangleForme(x, y, longueur, largeur, couleur);
    }
    
}
