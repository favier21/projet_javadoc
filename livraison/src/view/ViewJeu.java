package view;

import model.*;
import model.forme.Forme;
import util.Observer;

import java.awt.*;
import javax.swing.*;

/**
 * Classe représentant la vue du pattern MVC
 */
public class ViewJeu extends JPanel implements Observer {

    /**
     * Modele du pattern MVC
     */
    private final JeuFormes modele;

    /**
     * Selector pour choisir la forme a dessiner
     */
    private final Selector selector;


    /**
     * Bouton pour afficher le score
     */
    private final JButton boutonFin;

    /**
     * Bouton pour choisir la couleur d'une forme
     */
    private final JButton boutonCouleur;

    /**
     * Constructeur de la classe
     * @param modele Modele a écouter
     */
    public ViewJeu(JeuFormes modele) {
        this.modele = modele;
        modele.addObserver(this);
        setPreferredSize(this.modele.getCadre());
        setLayout(null);

        selector = new Selector();
        selector.setBounds(10, 10, 100, 25);
        add(selector);



        boutonFin = new JButton("Terminer le tour");
        // positionné juste en dessous du JCombo
        // suffit de changer les coordonnées, ou même l'implémenter dans un Toolbox
        boutonFin.setBounds(10, 50, 100, 25);
        add(boutonFin);

        boutonCouleur = new JButton("Couleur");
        boutonCouleur.setBounds(10, 90, 100, 25);
        add(boutonCouleur);

    }

    /**
     * Méthode qui affiche les différentes Formes
     */
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        for (Forme f : modele.getFormesShown()) {
            f.draw(g);
        }
    }
    
    /**
     * Méthode qui met a jour l'affichage  quand il est appelé
     * @see util.ObservableCustom#notifyObservers()
     */
    @Override
    public void update() {
        repaint();
    }
    
    /**
     * Getter du selector
     * @return le selecteur pour le choix de la forme a dessiner
     */
    public Selector getSelector() {
        return this.selector;
    }

    /**
     * Getter du bouton Fin
     * @return le bouton fin
     */
    public JButton getBoutonFin() {
        return boutonFin;
    }
        /**
     * Getter du bouton pour choisir la couleur de la forme
     * @return le bouton pour choisir la couleur de la forme
     */
    public JButton getBoutonCouleur() {
        return boutonCouleur;
    }
}
