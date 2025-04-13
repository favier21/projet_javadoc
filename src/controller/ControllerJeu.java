package controller;

import model.*;
import model.forme.FormeType;
import model.forme.factory.FormeFactory;
import model.forme.factory.FormeFactoryAlea;
import view.*;
import java.awt.*;
import java.util.*;
import javax.swing.*;


/**
 * Class qui permet de controler le jeu
 * @author Nicolas Galot, Hugo Favier
 */
public class ControllerJeu {

    /**
     * Modele du jeu
     */
    private final ModeleJeu modele;
    
    /**
     * Vue du jeu
     */
    private final ViewJeu vue;

    /**
     * Placeur de forme
     */
    private PlaceurForme placeur ;



    /**
     * Constructeur de la classe
     * @param modele modele que le contrôleur 
     * @param vue vue ou le controle s'effectue
     */
    public ControllerJeu(ModeleJeu modele, ViewJeu vue) {
        this.modele = modele;
        this.vue = vue;

        this.placeur = new PlaceurForme(this.modele,FormeType.CERCLE, Color.RED);

        vue.addMouseListener(this.placeur);

        vue.addMouseMotionListener(this.placeur);

        // Gérer la sélection des types de forme
        vue.getSelector().addActionListener(e -> {
            placeur.setForme(vue.getSelector().getSelectedForme());
        });

        vue.getBoutonFin().addActionListener(e -> {
            double score = modele.evaluate();
            if(score == -1){
                JOptionPane.showMessageDialog(null, "Impossible veuiller mettre le même nombre de forme que les formes présentées");
            }
            else{
                JOptionPane.showMessageDialog(null, "Score de la manche :" + score + "/ 100");
            }
            if (modele.isLastRound()) {
                double average = modele.averageScore();
                JOptionPane.showMessageDialog(null, "Partie terminée. Score moyen : " + average + " / 100");
            }
            else {
                modele.finishRound();
                launchRound();
            }
        });

        vue.getBoutonCouleur().addActionListener(e -> {
            Color color = JColorChooser.showDialog(null, "Choisir une couleur", Color.RED);
            if (color != null) {
                placeur.setCouleur(color);
            }
        });
    }

    /**
     * Méthode pour lancer la partie
     */
    public void startGame() {
        launchRound();
    }

    /**
     * Méthode qui lance une manche et qui lance l'affichage des formes a deviner
     */
    public void launchRound() {
        
        // TODO: je sais que y a un moyen de le faire avec une class enumerate, pour éviter de devoir toujours faire ça ici en hard

        ArrayList<FormeFactory> factories = new ArrayList<>();

        for (FormeType type : FormeType.values()) {
            factories.add(type.getFactory());
            
        }

        FormeFactory factorieAlea = new FormeFactoryAlea(factories);
        modele.newRound(factorieAlea, 5);

        // TODO: gérer le timer pour éviter que ce soit hard codded, et ajouter un bouton pour le start
        javax.swing.Timer timer = new javax.swing.Timer(6000, e -> {
            modele.endShow();
            vue.repaint();
        });
        timer.setRepeats(false);
        timer.start();
    }

    

}