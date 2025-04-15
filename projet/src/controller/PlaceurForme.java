package controller;

import model.JeuFormes;
import model.forme.Forme;
import model.forme.FormeType;

import java.awt.Color;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.SwingUtilities;

/**
* Classe décrivant le comportement de la souris dans la fenêtre.
* Elle est utilisé pour créer des formes ou les déplacer.
 */
public class PlaceurForme extends MouseAdapter{
    /**
     * Modèle du jeu.
     */
    private final JeuFormes modele;

    /**
     * Le type de forme sélectionne dans le selector.
     * @see view.Selector
     */
    private FormeType forme;

    /**
     * Position x de la forme placée.
     */
    private int x;
    /**
     * Position y de la forme placée.
     */
    private int y;
    /**
     * Couleur de la forme placée.
     */
    private Color couleur;
    /**
     * Position x du pointeur lors d'un drag and drop. Sert à définir la taille des formes créés.
     */
    private int x2;
    
    /**
     * Position y du pointeur lors d'un drag and drop. Sert à définir la taille des formes créés.
     */
    private int y2;

    /**
     * Chaine de caractère permetant de reconaitre l'état de la souris.
     */
    private String mouseMode = "place";

    /**
     * L'objet Forme sélectionné.
     * Peut être modifié tant qu'il est accessible sur la fenêtre.
     */
    private Forme placedForme;

    /**
     * Verou permettant de bloquer les clics 
     */
    private boolean lock;


    /**
     * Constructeur de la classe PlaceurForme.
     * @param modele Le modèle du jeu
     * @param formeSelected Le type de forme sélectionne dans le selector
     * @param couleur La couleur sélectionne dans les outils
     */
    public PlaceurForme(JeuFormes modele, FormeType formeSelected, Color couleur){
        super();
        this.modele = modele;
        this.forme = formeSelected;
        this.couleur = couleur;
        this.x = 0;
        this.y = 0;
        this.x2 = 0;
        this.y2 = 0;
        this.lock = false;
    }

    /**
     * Définit la forme sélectionnée.
     * @param formeSelected La forme sélectionnée
     */
    public void setForme(FormeType formeSelected) {
        this.forme = formeSelected;
    }

    /**
     * Définit la couleur de la forme.
     * @param couleur La couleur de la forme
     */
    public void setCouleur(Color couleur) {
        this.couleur = couleur;
    }


    /**
     * Gère le début du drag (mousePressed).
     * @param e L'événement de clic de la souris
     */
    @Override
    public void mousePressed(MouseEvent e) {
        if(lock) return;
        if(SwingUtilities.isRightMouseButton(e)){
            Forme cliquee = modele.getFormeNear(e.getX(), e.getY());
            if(cliquee != null){
                this.modele.deleteForme(cliquee);
            }
            this.placedForme = null;
            this.mouseMode = "remove";
            return;
        }
        else if(SwingUtilities.isLeftMouseButton(e)){
            // Si le bouton gauche est cliqué, on place la forme

            Forme cliquee = modele.getFormeNear(e.getX(), e.getY());
            if(cliquee != null){
                // Si la forme est déjà placée, on modifie ça position
                this.x = cliquee.getX();
                this.y = cliquee.getY();
                this.mouseMode = "move";
                this.placedForme = cliquee;
            }
            else if (placedForme == null){
                this.x = e.getX();
                this.y = e.getY();
                this.mouseMode = "place";
                this.placedForme = forme.getFactory().createForme(this.x, this.y, this.couleur, this.x, this.y);
            }
            
            this.modele.addForme(this.placedForme);
            
        }

    }

    /**
     * Gère la fin du drag (mouseReleased).
     * @param e L'événement de relâchement de la souris
     */
    @Override
    public void mouseReleased(MouseEvent e) {
        if(lock) return;
        // Enregistre le point de fin
        if(mouseMode.equals("move")){
            int[] center = this.placedForme.getCenter();
            int x_2 = center[0];
            int y_2 = center[1];
            this.placedForme.setX(e.getX() - x_2); 
            this.placedForme.setY(e.getY() - y_2); 
        }
        else if (mouseMode.equals("place")){
            this.placedForme.setOffset(e.getX(), e.getY());
        }
        this.placedForme = null;
        modele.observerNotifier();
    }

    /**
     * Gère le drag en temps réel (mouseDragged).
     * @param e L'événement de déplacement de la souris
     */
    @Override
    public void mouseDragged(MouseEvent e) {
        if(lock) return;
        // Met à jour le point de fin en temps réel
        switch (mouseMode) {
            case "move":
                int[] center = this.placedForme.getCenter();
                int x_2 = center[0];
                int y_2 = center[1];
        
                // Mise à jour des coordonnées
                this.placedForme.setX(e.getX() - x_2); 
                this.placedForme.setY(e.getY() - y_2);

                modele.observerNotifier();
                break;
            case "place":
                // Mise à jour des coordonnées
                this.placedForme.setOffset(e.getX(), e.getY());

                modele.observerNotifier();
                break;
            default:
                break;
        }

    }
    /**
     * Méthode qui place la forme sélectionnée.
     * @return La forme placée
     */
    public Forme place() {
        return this.placedForme;
    }

    /**
     * Getter renvoyant la position x.
     * @return La position x de la forme
     */
    public int getX() {
        return this.x;
    }
    /**
     * Getter renvoyant la position y.
     * @return La position y de la forme
     */
    public int getY() {
        return this.y;
    }
    /**
     * Getter renvoyant la position x de la souris au placement de la forme.
     * Permet de calculer la taille de la forme.
     * @return La position x de la forme
     */
    public int getX2() {
        return this.x2;
    }
    /**
     * Getter renvoyant la position y de la souris au placement de la forme.
     * Permet de calculer la taille de la forme.
     * @return La position y de la forme
     */
    public int getY2() {
        return this.y2;
    }
    /**
     * Getter renvoyant la couleur selectionnée dans les outils.
     * @return La couleur
     */
    public Color getCouleur() {
        return this.couleur;
    }

    /**
     * Verrouillage du placeur
     */
    public void lock(){
        this.lock = true;
    }
    /**
     * Deverrouillage du placeur
     */
    public void unlock(){
        this.lock = false;
    }

}
