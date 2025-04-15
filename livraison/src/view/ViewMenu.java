package view;

import java.awt.Dimension;

import javax.swing.JButton;
import javax.swing.JPanel;

/**
 * Classe ViewMenu permettant de choisir le mode de jeu
 */
public class ViewMenu extends JPanel {

    /**
     * Bouton correspondant au jeu aléatoire
     */
    private JButton jeu1;
    /**
     * Bouton correspondant au jeu multijoueur
     */
    private JButton jeu2;

    /**
     * Constructeur du menu
     * C'est ici qu'on initialise les boutons du menu
     * Chaque bouton est associé à un jeu différent
     * @see model.JeuAleatoire
     * @see model.JeuMulti
     */
    public ViewMenu() {
        // Initialisation de la vue du menu
        setPreferredSize(new Dimension(400, 300));
        setLayout(null);
        setBackground(java.awt.Color.LIGHT_GRAY);
        
        jeu1 = new JButton("Jeu Aléatoire");
        jeu1.setBounds(50, 50, 200, 50);
        add(jeu1);
        jeu2 = new JButton("Jeu Multi");
        jeu2.setBounds(50, 150, 200, 50);
        add(jeu2);
    }
    /**
     * Méthode qui permet de récupérer le bouton du jeu aléatoire
     * @return le bouton du jeu aléatoire
     */
    public JButton getJeu1() {
        
        return jeu1;
    }
    /**
     * Méthode qui permet de récupérer le bouton du jeu multijoueur
     * @return le bouton du jeu multijoueur
     */
    public JButton getJeu2() {
        return jeu2;
    }
}
