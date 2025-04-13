package model.forme;

import java.awt.*;

import model.Forme;

/**
 * Classe Cercle pour la forme cercle
 * @author Nicolas Galot
 */

public class Cercle extends Forme {
    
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
     * Méthode qui évalue la similarité et qui le renvoie en pourcentage
     * @param other Forme a évalué la similarité
     * @return le taux de similarité des deux pieces
     */
    @Override
    public double score(Forme other){
        if(this.isEqual(other)){
            return (double) 100;
        }
        else{
            if(other instanceof Cercle){
                Cercle c = (Cercle) other;
                double dist = Math.sqrt(Math.pow((c.x-this.x),2)+Math.pow((c.y-this.y),2));
                System.out.println(dist);
                double taille = 0;
                if(c.rayon>this.rayon){
                    taille = this.rayon/c.rayon;
                }
                else{
                    taille = c.rayon/this.rayon;
                }
                double midscore = 50*taille;
                if (dist<50){
                    return (50-dist)+midscore;
                }
                return 0;
            }
            else{
                return (double) 0;
            }
        }
    }
    
    public void setOffset(int offx, int offy){
        this.rayon = (int) Math.sqrt(Math.pow(offx - x, 2) + Math.pow(offy - y, 2));
    }

    public int[] getCenter(){
        return new int[]{0,0};
    }
}
