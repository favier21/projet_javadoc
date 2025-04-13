package controller;

import model.ModeleJeu;
import model.forme.Forme;
import model.forme.FormeType;

import java.awt.Color;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.SwingUtilities;

public class PlaceurForme extends MouseAdapter{
    private final ModeleJeu modele;

    private FormeType forme;

    private int x;
    private int y;
    private Color couleur;
    private int x2;
    private int y2;

    String mouseMode = "place";
    private Forme placedForme;

    public PlaceurForme(ModeleJeu modele, FormeType formeSelected, Color couleur){
        super();
        this.modele = modele;
        this.forme = formeSelected;
        this.couleur = couleur;
        this.x = 0;
        this.y = 0;
        this.x2 = 0;
        this.y2 = 0;
    }

    /**
     * Définit la forme sélectionnée
     * @param forme La forme sélectionnée
     */
    public void setForme(FormeType formeSelected) {
        this.forme = formeSelected;
    }

    /**
     * Définit la couleur de la forme
     * @param couleur La couleur de la forme
     */
    public void setCouleur(Color couleur) {
        this.couleur = couleur;
    }


    /**
     * Gère le début du drag (mousePressed)
     * @param e L'événement de clic de la souris
     */
    @Override
    public void mousePressed(MouseEvent e) {
        System.err.println("on clique");
        if(SwingUtilities.isRightMouseButton(e)){
            // Si le bouton droit est cliqué, on annule la sélection
            Forme cliquee = modele.getFormeUserNear(e.getX(), e.getY());
            if(cliquee != null){
                // Si la forme est déjà placée, on la retire
                this.modele.removeFormesUser(cliquee);
            }
            else{
                // Sinon, on annule la sélection
                System.out.println("aucune forme");
            }
            this.placedForme = null;
            this.mouseMode = "remove";
            return;
        }
        else if(SwingUtilities.isLeftMouseButton(e)){
            // Si le bouton gauche est cliqué, on place la forme

            Forme cliquee = modele.getFormeUserNear(e.getX(), e.getY());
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
            
            this.modele.addFormesUser(this.placedForme);
            
        }

    }

    /**
     * Gère la fin du drag (mouseReleased)
     * @param e L'événement de relâchement de la souris
     */
    @Override
    public void mouseReleased(MouseEvent e) {
        // Enregistre le point de fin
        System.err.println("on relache");
        if(mouseMode.equals("move")){
            int[] center = this.placedForme.getCenter();
            int x_2 = center[0];
            int y_2 = center[1];
            this.placedForme.setX(e.getX() - x_2); 
            this.placedForme.setY(e.getY() - y_2); 
        }
        else if (mouseMode.equals("place")){
            System.out.println("on place");
            this.placedForme.setOffset(e.getX(), e.getY());
        }
        this.placedForme = null;
        modele.observerNotifier();
    }

    /**
     * Gère le drag en temps réel (mouseDragged)
     * @param e L'événement de déplacement de la souris
     */
    @Override
    public void mouseDragged(MouseEvent e) {
        // Met à jour le point de fin en temps réel
        switch (mouseMode) {
            case "move":
                System.out.println("on deplace");
                int[] center = this.placedForme.getCenter();
                int x_2 = center[0];
                int y_2 = center[1];
        
                // Mise à jour des coordonnées
                this.placedForme.setX(e.getX() - x_2); 
                this.placedForme.setY(e.getY() - y_2);

                modele.observerNotifier();
                break;
            case "place":
                System.out.println("on place");
                // Mise à jour des coordonnées
                this.placedForme.setOffset(e.getX(), e.getY());

                modele.observerNotifier();
                break;
            default:
                break;
        }

    }

    public Forme place() {
        return this.placedForme;
    }

    public int getX() {
        return this.x;
    }
    public int getY() {
        return this.y;
    }
    public int getX2() {
        return this.x2;
    }
    public int getY2() {
        return this.y2;
    }
    public Color getCouleur() {
        return this.couleur;
    }

}
