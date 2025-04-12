package controller;

import model.*;
import view.*;

import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

import javax.swing.*;


public class ControllerJeu {

    private final ModeleJeu modele;
    private final ViewJeu vue;

    public ControllerJeu(ModeleJeu modele, ViewJeu vue) {
        this.modele = modele;
        this.vue = vue;

        vue.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {

                // TODO: faire en sorte que l'on puisse faire des formes différentes, et pas que de cercles
                // pour l'instant c'est que des cercles pour tester
                Forme f = new Cercle(e.getX(), e.getY(), 20, Color.RED);

                modele.addFormesUser(f);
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

        // TODO: gérer le timer pour éviter que ce soit hard codded
        new Timer(10000, e -> modele.endShow()).start();
    }

}
