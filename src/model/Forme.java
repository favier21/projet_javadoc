package model;

import java.awt.*;

/**
 * Classe <b> abstraite </b> des formes
 * @author Nicolas Galot
 */
public abstract class Forme {
    
    /**
     * x = abscisse du point de référence de la forme 
     
     */
    protected int x;

    /**
     * y  =ordonnée du point de référence de la forme
     */
    protected int y;

    /**
     * couleur de la forme
     */
    protected Color couleur;

    /**
     * Constructeur de la classe 
     * @param x abscisse du point de référence de la forme
     * @param y ordonnée du point de référence de la forme
     * @param couleur Couleur de la forme
     */
    public Forme(int x, int y, Color couleur) {
        this.x = x;
        this.y = y;
        this.couleur = couleur;
    }

    /**
     * Méthode pour afficher la figure
     */
    public abstract void draw(Graphics g);

    /**
     * Méthode qui vérifier si une autre Forme et égale
     * @param other l'autre Forme a vérifier
     * @return true si la forme est éxactement et false sinon
     */
    public abstract boolean isEqual(Forme other);
    
    /**
     * Méthode qui vérifie si les coordonnées donné en argument sont à l'intérieur de la figure
     * @param px abscisse du point cliquée
     * @param py ordonnée du point cliquée
     * @return true si le point cliquée est dans la figure
     */
    public abstract boolean contient(int px, int py);
    
    /**
     * Méthode qui évalue la similarité et qui le renvoie en pourcentage
     * @param other Forme a évalué la similarité
     * @return le taux de similarité des deux pieces
     */
    public abstract double score(Forme other);
    

    /**
     * Getter de l'abscisse du point de référence
     * @return abscisse du point de référence
     */
    public int getX() {
        return this.x;
    }

    /**
     * Getter de l'ordonnée du point de référence
     * @return ordonnée du point de référence
     */
    public int getY() {
        return this.y;
    }

    /**
     * méthode qui change l'abscisse du point de référence
     * @param x nouvelle abscisse du point de référence
     */
    public void setX(int x) {
        this.x = x;
    }

    /**
     * méthode qui change l'ordonnée du point de référence
     * @param y nouvelle ordonnée du point de référence
     */
    public void setY(int y) {
        this.y = y;
    }

    public abstract void setOffset(int x, int y);

    public abstract int[] getCenter();
}
