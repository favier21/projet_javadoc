package controller;

import model.*;
import view.*;

import java.awt.*;
import java.awt.event.*;
import java.util.*;
import javax.swing.*;


/**
 * Class qui permet de controler le jeu
 * @author Nicolas Galot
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
     * Forme a dessiner, click gauche pour poser la forme choisie
     */
    private Class<? extends Forme> formeSelected = Cercle.class;

    /**
     * Forme séléctionné (drag and drop quand c'est au tour de l'utilisateur)
     */
    private Forme selectionedForme;

    /**
     * Différence entre le x de la position initiale et le x durant et suite au drag and drop
     */
    private int offsetX;

    /**
     * Différence entre le y de la position initiale et le y durant et suite au drag and drop
     */
    private int offsetY;


    /**
     * Constructeur de la classe
     * @param modele modele que le contrôleur 
     * @param vue vue ou le controle s'effectue
     */
    public ControllerJeu(ModeleJeu modele, ViewJeu vue) {
        this.modele = modele;
        this.vue = vue;

        vue.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {

                if (SwingUtilities.isLeftMouseButton(e)) {
                    Forme f =  createTypedForme(formeSelected, e.getX(), e.getY());
                    // Forme f = new Cercle(e.getX(), e.getY(), 20, Color.RED);
                    modele.addFormesUser(f);
                }
                else if (SwingUtilities.isRightMouseButton(e)) {
                    modele.deleteForme(e.getX(), e.getY());
                }
            }

            @Override
            public void mousePressed(MouseEvent e) {
                selectionedForme = modele.getFormeUserNear(e.getX(), e.getY());
                if (selectionedForme != null) {
                    offsetX = e.getX() - selectionedForme.getX();
                    offsetY = e.getY() - selectionedForme.getY();
                    modele.observerNotifier();
                }
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                selectionedForme = null;
            }
        });

        vue.addMouseMotionListener(new MouseAdapter() {
            @Override
            public void mouseDragged(MouseEvent e) {
                if (selectionedForme != null) {
                    selectionedForme.setX(e.getX() - offsetX);
                    selectionedForme.setY(e.getY() - offsetY);
                    modele.observerNotifier();
                }
            }
        });

        // Gérer la sélection des types de forme
        vue.getSelector().addActionListener(e -> {
            String selectedString = (String) vue.getSelector().getSelectedItem();
            if (selectedString.equals("Cercle")) {
                formeSelected = Cercle.class;
            }
            else if (selectedString.equals("Rectangle")) {
                formeSelected = RectangleForme.class;
            }
        });

        vue.getBoutonFin().addActionListener(e -> {
            double score = modele.evaluate();
            if(score == -1){
                JOptionPane.showMessageDialog(null, "Impossivle veuiller mettre le même nombre de forme que les formes présentées");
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
        factories.add(new RectangleFactory());
        factories.add(new CercleFactory());
        FormeFactory factorieAlea = new FormeFactoryAlea(factories);
        // TODO: le nombre de forme est hard codé mais on peut très facilement gérer, faut juste savoir si on en fait un nombre, fixé ou aléa
        modele.newRound(factorieAlea, 5);

        // TODO: gérer le timer pour éviter que ce soit hard codded, et ajouter un bouton pour le start
        javax.swing.Timer timer = new javax.swing.Timer(6000, e -> {
            modele.endShow();
            vue.repaint();
        });
        timer.setRepeats(false);
        timer.start();
    }


    /**
     * Méthode qui créer et affiche les Forme généré
     * @param type Forme a dessiner 
     * @param x abscisse de la position de la forme
     * @param y ordonnée de la position de la forme
     * @return la Forme créee
     */
    private Forme createTypedForme(Class<? extends Forme> type, int x, int y) {
        if (type.equals(Cercle.class)) {
            return new Cercle(x, y, 20, Color.RED);
        }
        else if (type.equals(RectangleForme.class)) {
            return new RectangleForme(x, y, 40, 60, Color.RED);
        }
        return null;
    }

    

}