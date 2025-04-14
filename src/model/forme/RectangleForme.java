package model.forme;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Rectangle;
import java.awt.geom.Area;

/**
 * Classe des formes Rectangulaire
 */
public class RectangleForme extends AbstractForme {

    /**
     * longueur longueur du rectangle
     */
    private int longueur;
    
    /**
     * largeur largeur du rectangle
     */
    private int largeur;

    /**
     * Constructeur de la classe
     * @param x abscisse du point en haut a gauche
     * @param y ordonnée du point en haut a gauche
     * @param longueur longueur du rectangle
     * @param largeur largeur du rectangle
     * @param couleur Couleur de la figure
     */
    public RectangleForme(int x, int y, int longueur, int largeur, Color couleur) {
        super(x, y, couleur);
        this.longueur = longueur;
        this.largeur = largeur;
    }

    /**
     * Getter de la largeur du rectangle
     * @return la largueur du rectangle
     */
    public int getLargeur() {
        return this.largeur;
    }

    /**
     * Getter de la longueur du rectangle
     * @return la longueur du rectangle
     */
    public int getLongueur() {
        return this.longueur;
    }

    /**
     * Méthode pour afficher la figure
     */
    @Override
    public void draw(Graphics g) {
        g.setColor(couleur);
        int _x, _y, _longueur, _largeur;

        _x = x;
        _y = y;
        _longueur = longueur;
        _largeur = largeur;

        if(longueur < 0){
            _x = x +longueur;
            _longueur = -longueur;
        }
        if(largeur < 0){
            _y = y +largeur;
            _largeur = -largeur;
        }

        g.fillRect(_x, _y, _longueur, _largeur);
    }

    /**
     * Méthode qui vérifier si une autre Forme et égale
     * @param other l'autre Forme a vérifier
     * @return true si la forme est éxactement et false sinon
     */
    @Override
    public boolean isEqual(Forme other) {
        if ( !(other instanceof RectangleForme)) {
            return false;
        }
        RectangleForme c = (RectangleForme) other;
        return (this.x == c.x && this.y == c.y && this.longueur == c.longueur && this.largeur == c.largeur && this.couleur.equals(c.couleur));
    }

    /**
     * Méthode qui vérifie si les coordonnées donné en argument sont à l'intérieur de la figure
     * @param px abscisse du point cliquée
     * @param py ordonnée du point cliquée
     * @return true si le point cliquée est dans la figure
     */
    @Override
    public boolean contient(int px, int py) {
        int _x, _y, _longueur, _largeur;

        _x = x;
        _y = y;
        _longueur = longueur;
        _largeur = largeur;

        if(longueur < 0){
            _x = x +longueur;
            _longueur = -longueur;
        }
        if(largeur < 0){
            _y = y +largeur;
            _largeur = -largeur;
        }
        return (px >= _x && py >= _y && px <= _x + _longueur && py <= _y + _largeur);
    }


    /**
     * Méthode qui change les différentes variables typique des formes
     * @param offx abscisse du point de déformation
     * @param offy ordonnée du point de déformation
     */
    public void setOffset(int offx, int offy){
        longueur = offx - x;
        largeur = offy - y;
    }

    /**
     * Méthode qui donne le décalage entre les coordonnées et le centre de la forme
     * @return tableau d'entier donnant le décalage pour les coordonnées
     */
    public int[] getCenter() {
        return new int[]{(longueur / 2), (largeur / 2)};
    }

    /**
     * Méthode qui calcul l'aire de la forme
     * @return Une Aire
     * @see java.awt.geom.Area
     */
    public Area getArea(){
        //On crée un rectangle dont ont peut recuperer l'aire
        return new Area(new Rectangle(x,y,longueur,largeur));
    }
}
