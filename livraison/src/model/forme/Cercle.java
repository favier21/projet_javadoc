package model.forme;

import java.awt.*;
import java.awt.geom.Area;
import java.awt.geom.Ellipse2D;

/**
 * Classe Cercle pour la forme cercle
 */

public class Cercle extends AbstractForme {
    
    /**
     * entier représentant le rayon du cercle
     */
    private int rayon;
    
    /**
     * Constructeur de la classe 
     * @param x abscisse du centre du cercle
     * @param y ordonnée du centre du cercle
     * @param rayon Rayon du cercle 
     * @param couleur Couleur du cercle
     */
    public Cercle(int x, int y, int rayon, Color couleur) {
        super(x, y, couleur);
        this.rayon = rayon;
    }
    
    /**
     * Getter du rayon du cercle
     * @return le rayon du cercle
     */
    public int getRayon() {
        return this.rayon;
    }

    /**
     * Méthode pour afficher la figure
     */
    @Override
    public void draw(Graphics g) {
        g.setColor(couleur);
        g.fillOval(x - rayon, y - rayon, rayon*2, rayon*2);
    }

    /**
     * Méthode qui vérifier si une autre Forme et égale
     * @param other l'autre Forme a vérifier
     * @return true si la forme est éxactement et false sinon
     */
    @Override
    public boolean isEqual(Forme other) {
        if ( !(other instanceof Cercle)) {
            return false;
        }
        Cercle c = (Cercle) other;
        return (this.x == c.x && this.y == c.y && this.rayon == c.rayon && this.couleur.equals(c.couleur));
    }

    /**
     * Méthode qui vérifie si les coordonnées donné en argument sont à l'intérieur de la figure
     * @param px abscisse du point cliquée
     * @param py ordonnée du point cliquée
     * @return true si le point cliquée est dans la figure
     */
    @Override
    public boolean contient(int px, int py) {
        double dist = Math.hypot(px - x, py - y);
        return dist <= rayon;
    }


    /**
     * Méthode qui change les différentes variables typique des formes
     * @param offx abscisse du point de déformation
     * @param offy ordonnée du point de déformation
     */
    public void setOffset(int offx, int offy){
        this.rayon = (int) Math.sqrt(Math.pow(offx - x, 2) + Math.pow(offy - y, 2));
    }

    /**
     * Méthode qui donne le décalage entre les coordonnées et le centre de la forme
     * @return tableau d'entier donnant le décalage pour les coordonnées
     */
    public int[] getCenter(){
        return new int[]{0,0};
    }

    /**
     * Méthode qui calcul l'aire de la forme
     * @return Une Aire
     * @see java.awt.geom.Area
     */
    public Area getArea(){
        //On crée un cercle dont ont peut recuperer l'aire
        return new Area(new Ellipse2D.Double(x - rayon, y - rayon, rayon*2, rayon*2));
    }
}
