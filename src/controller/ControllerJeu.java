package controller;

import model.*;
import view.*;

import java.awt.*;
import java.awt.event.*;
import java.util.*;
import javax.swing.*;


public class ControllerJeu {

    private final ModeleJeu modele;
    private final ViewJeu vue;
    private Class<? extends Forme> formeSelected = Cercle.class;

    private Forme selectionedForme;
    private int offsetX, offsetY;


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
                // TODO: à revoir pour les suppression de formes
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
                // oui c'est moche, mais en même temps il pensait que c'était le rectangle d'un des import, donc faudrait voir pour changer le nom de class
                formeSelected = RectangleForme.class;
            }
        });
    }

    public void startGame() {
        
        // TODO: le nombre de forme est hard codé mais on peut très facilement gérer, faut juste savoir si on en fait un nombre, fixé ou aléa
        // FormeFactory factory = new CercleFactory();
        // modele.generateFormes(factory, 5);
        
        
        // TODO: je sais que y a un moyen de le faire avec une class enumerate, pour éviter de devoir toujours faire ça ici en hard
        ArrayList<FormeFactory> factories = new ArrayList<>();
        factories.add(new RectangleFactory());
        factories.add(new CercleFactory());
        FormeFactory factorieAlea = new FormeFactoryAlea(factories);
        modele.generateFormes(factorieAlea, 5);

        // TODO: gérer le timer pour éviter que ce soit hard codded, et ajouter un bouton pour le start
        new javax.swing.Timer(10000, e -> modele.endShow()).start();
    }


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