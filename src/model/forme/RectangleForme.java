package model.forme;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Rectangle;

import model.Forme;

/**
 * Classe des formes Rectangulaire
 * @author Nicolas Galot
 */
public class RectangleForme extends Forme {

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
            if(other instanceof RectangleForme){
                RectangleForme c = (RectangleForme) other;
                double dist = Math.sqrt(Math.pow((c.x-this.x),2)+Math.pow((c.y-this.y),2));
                System.out.println(dist);
                double pclong = 0;
                if(c.longueur>this.longueur){
                    pclong = this.longueur/c.longueur;
                }
                else{
                    pclong = c.longueur/this.longueur;
                }
                double pclarge = 0;
                if(c.largeur>this.largeur){
                    pclarge = this.largeur/c.largeur;
                }
                else{
                    pclarge=c.largeur/this.largeur;
                }
                
                double pctaille = 50*pclong*pclarge;
                if (dist<50){
                    return (50-dist)+pctaille;
                }
                return 0;
            }
            else{
                return 0;
            }
        }
    }
    public void setOffset(int offx, int offy){
        longueur = offx - x;
        largeur = offy - y;
    }

    public int[] getCenter() {
        return new int[]{(longueur / 2), (largeur / 2)};
    }
}
