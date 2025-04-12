package model;

import java.awt.*;

public abstract class Forme {
    
    protected int x, y;
    protected Color couleur;

    public Forme(int x, int y, Color couleur) {
        this.x = x;
        this.y = y;
        this.couleur = couleur;
    }

    /*
     * affiche la figure
     */
    public abstract void draw(Graphics g);

    /*
     * test d'égalité absolue
     */
    public abstract boolean isEqual(Forme other);
    // TODO: faire une fonction qui renvoie un score plutôt qu'un booléen


    
}
