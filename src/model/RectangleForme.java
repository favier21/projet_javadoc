package model;

import java.awt.Color;
import java.awt.Graphics;

public class RectangleForme extends Forme {

    private int longueur, largeur;

    public RectangleForme(int x, int y, int longueur, int largeur, Color couleur) {
        super(x, y, couleur);
        this.longueur = longueur;
        this.largeur = largeur;
    }

    @Override
    public void draw(Graphics g) {
        g.setColor(couleur);
        g.fillRect(x, y, longueur, largeur);
    }

    @Override
    public boolean isEqual(Forme other) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'estEgale'");
    }

    @Override
    public boolean contient(int px, int py) {
        return (px >= x && py >= y && px <= x + largeur && py <= y + longueur);
    }

    
    
}
