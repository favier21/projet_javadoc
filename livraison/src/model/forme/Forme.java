package model.forme;

import java.awt.*;
import java.awt.geom.Area;

/**
 * Interface des formes
 */
public interface Forme {
    

    /**
     * Méthode pour afficher la figure
     * @param g Composant permettant de dessiner des formes
     */
    public void draw(Graphics g);

    /**
     * Méthode qui vérifier si une autre Forme et égale
     * @param other l'autre Forme a vérifier
     * @return true si la forme est éxactement et false sinon
     */
    public boolean isEqual(Forme other);
    
    /**
     * Méthode qui vérifie si les coordonnées donné en argument sont à l'intérieur de la figure
     * @param px abscisse du point cliquée
     * @param py ordonnée du point cliquée
     * @return true si le point cliquée est dans la figure
     */
    public boolean contient(int px, int py);
    

    /**
     * Getter de l'abscisse du point de référence
     * @return abscisse du point de référence
     */
    public int getX() ;

    /**
     * Getter de l'ordonnée du point de référence
     * @return ordonnée du point de référence
     */
    public int getY() ;

    /**
     * méthode qui change l'abscisse du point de référence
     * @param x nouvelle abscisse du point de référence
     */
    public void setX(int x) ;

    /**
     * méthode qui change l'ordonnée du point de référence
     * @param y nouvelle ordonnée du point de référence
     */
    public void setY(int y) ;

    
    /**
     * Méthode qui change les différentes variables typique des formes
     * @param x abscisse du point de déformation
     * @param y ordonnée du point de déformation
     */
    public void setOffset(int x, int y);

    /**
     * Méthode qui donne le décalage entre les coordonnées et le centre de la forme
     * @return tableau d'entier donnant le décalage pour les coordonnées
     */
    public int[] getCenter();

     /**
     * Méthode qui calcul l'aire de la forme
     * @return Une Aire
     * @see java.awt.geom.Area
     */
    public Area getArea();

    /**
     * Méthode qui renvoie la couleur de la forme
     * @return La couleur de la forme
     */
    public Color getCouleur();

}
