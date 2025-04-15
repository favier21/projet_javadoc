package model.forme;

import java.awt.*;
import java.awt.geom.Area;

/**
 * Classe <b> abstraite </b> des formes
 */
public abstract class AbstractForme implements Forme {
    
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
    public AbstractForme(int x, int y, Color couleur) {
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

    /**
     * Méthode qui change les différentes variables typique des formes
     * @param x abscisse du point de déformation
     * @param y ordonnée du point de déformation
     */
    public abstract void setOffset(int x, int y);

    /**
     * Méthode qui donne le décalage entre les coordonnées et le centre de la forme
     * @return tableau d'entier donnant le décalage pour les coordonnées
     */
    public abstract int[] getCenter();

    /**
     * Méthode qui calcul l'aire de la forme
     * @return Une Aire
     * @see java.awt.geom.Area
     */
    public abstract Area getArea();


    /**
     * Méthode qui renvoie la couleur de la forme
     */
    public Color getCouleur() {
        return this.couleur;
    }
}
