package model;

import java.awt.*;

public class Cercle extends Forme {
    
    private int rayon;
    
    public Cercle(int x, int y, int rayon, Color couleur) {
        super(x, y, couleur);
        this.rayon = rayon;
    }

    @Override
    public void draw(Graphics g) {
        g.setColor(couleur);
        g.fillOval(x - rayon, y - rayon, rayon*2, rayon*2);
    }

    @Override
    public boolean isEqual(Forme other) {
        if ( !(other instanceof Cercle)) {
            return false;
        }
        Cercle c = (Cercle) other;
        return (this.x == c.x && this.y == c.y && this.rayon == c.rayon && this.couleur.equals(c.couleur));
    }

    @Override
    public boolean contient(int px, int py) {
        double dist = Math.hypot(px - x, py - y);
        return dist <= rayon;
    }
    
    
}
