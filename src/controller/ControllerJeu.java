package controller;

import model.*;
import model.forme.FormeType;
import view.*;
import java.awt.*;
import javax.swing.*;


/**
 * Class qui permet de controler le jeu.
 */
public class ControllerJeu {

    /**
     * Temps d'attente avant la disparition des formes.
     */
    public static final int TIMER = 6000;
    /**
     * Modèle du jeu.
     */
    private final JeuFormes modele;
    
    /**
     * Vue du jeu.
     */
    private final ViewJeu vue;

    /**
     * Placeur de forme.
     * Décrit les comportements de la souris.
     */
    private PlaceurForme placeur ;

    /**
     * Constructeur de la classe.
     * @param modele Modèle à contrôler
     * @param vue vue ou le controle s'effectue
     */
    public ControllerJeu(JeuFormes modele, ViewJeu vue) {
        this.modele = modele;
        this.vue = vue;

        this.placeur = new PlaceurForme(this.modele,FormeType.CERCLE, Color.RED);

        vue.addMouseListener(this.placeur);

        vue.addMouseMotionListener(this.placeur);

        // Gérer la sélection des types de forme
        vue.getSelector().addActionListener(e -> {
            placeur.setForme(vue.getSelector().getSelectedForme());
        });



        vue.getBoutonCouleur().addActionListener(e -> {
            Color color = JColorChooser.showDialog(null, "Choisir une couleur", Color.RED);
            if (color != null) {
                placeur.setCouleur(color);
            }
        });


    }

    /**
     * Méthode pour lancer la partie.
     * @param nombreDeFormes Le nombre de formes à afficher
     */
    public void startGame(int nombreDeFormes) {
        modele.start(nombreDeFormes);
        launchRound(nombreDeFormes);
    }

    /**
     * Méthode qui lance une manche et qui lance l'affichage des formes a deviner.
     * @param nombreDeFormes Le nombre de formes à afficher
     */
    public void launchRound(int nombreDeFormes) {

        modele.turn(nombreDeFormes);
        if(modele instanceof JeuAleatoire) {
            placeur.lock();
            javax.swing.Timer timer = new javax.swing.Timer(TIMER, e -> {
                modele.hideFormes();
                placeur.unlock();
                vue.repaint();
            });
            timer.setRepeats(false);
            timer.start();
        }
        
    }



    

}