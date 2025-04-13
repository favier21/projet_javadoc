import model.*;

import javax.swing.*;

import controller.*;
import view.*;
// import util.*;


public class Play{
    public static void main(String[] args) {
        ModeleJeu modele = new JeuAleatoire(800, 600);
        ViewJeu vue = new ViewJeu(modele);
        ControllerJeu controleur = new ControllerJeu(modele, vue);

        JFrame frame = new JFrame("Game of Memory");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(vue);
        frame.pack();
        frame.setVisible(true);

        controleur.startGame();
    }
}