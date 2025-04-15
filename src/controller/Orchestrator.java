package controller;

import java.awt.Frame;
import java.util.ArrayList;
import java.util.List;

import javax.swing.JOptionPane;

import model.JeuAleatoire;
import model.JeuFormes;
import model.JeuMulti;
import view.ViewJeu;
import view.ViewMenu;

/**
 * La classe Orchestrator est responsable de la gestion du déroulement de l'application,
 * y compris l'initialisation du menu, le démarrage du jeu, la gestion du comportement
 * de fin de manche et la fin du jeu. Elle agit comme un contrôleur central qui coordonne
 * l'interaction entre les composants modèle, vue et contrôleur.
 */
public class Orchestrator {

    /**
     * Nombre de formes maximum pouvant être créés.
     */
    public static int NOMBREDEFORMES = 5;
    /**
     * Nombre de manche à jouer
     */
    public static int NOMBREDEMANCHES = 5;

    /**
     * Temps d'attente avant la disparition des formes.
     */
    public static final int TIMER = 6000;

    /**
     * Fenêtre dans laquelle le jeu est créé
     */
    private Frame frame;

    /**
     * Modele du jeu
     */
    private JeuFormes modele;

    /**
     * Vue du jeu
     */
    private ViewJeu vue;

    /**
     * Controleur du jeu
     */
    private ControllerJeu controleur;

    /**
     * Constructeur de la classe
     * @param frame La fenêtre principale
     */
    public Orchestrator(Frame frame) {

        this.frame = frame;
        initializeMenu();

        
    }

    /**
     * Méthode qui initialise le menu.
     * Elle crée une instance de ViewMenu et l'ajoute à la fenêtre principale.
     * Elle définit également les actions des boutons du menu.
     */
    public void initializeMenu(){
        ViewMenu vueMenu = new ViewMenu();
        frame.add(vueMenu);
        frame.setSize(vueMenu.getPreferredSize());
        
        //devrais etre fait avec un Enum mais ça impliquerait d'ajouter une classe jeu similaire à FormeType
        vueMenu.getJeu1().addActionListener(e -> {
            vueMenu.setVisible(false);
            this.modele = new JeuAleatoire(800, 600,NOMBREDEMANCHES);
            frame.remove(vueMenu);
            startGame();

        });

        vueMenu.getJeu2().addActionListener(e -> {
            vueMenu.setVisible(false);
            this.modele = new JeuMulti(800, 600,NOMBREDEMANCHES);
            frame.remove(vueMenu);
            startGame();
        });
    }

    /**
     * Méthode qui démarre le jeu.
     * Elle crée une instance de ViewJeu et l'ajoute à la fenêtre principale.
     * Elle définit également le comportement de fin de manche et démarre le contrôleur.
     * @see view.ViewJeu
     * @see controller.ControllerJeu
     */
    public void startGame() {
        this.vue = new ViewJeu(modele);
        frame.setSize(this.vue.getPreferredSize());
        this.vue.setSize(modele.getCadre());
        this.vue.setVisible(true);
        setEndRoundBeaviour();
        frame.add(this.vue);
        this.controleur = new ControllerJeu(modele, vue);

        modele.start(NOMBREDEFORMES);
        modele.turn(NOMBREDEFORMES);
        if(modele instanceof JeuAleatoire){
            freeze(TIMER);
        }
    }
    /**
     * Méthode qui renvoie la vue du jeu.
     * @see view.ViewJeu
     * @return la vue du jeu
     */
    public ViewJeu getVue() {
        return this.vue;
    }

    /**
     * Méthode qui définit le comportement de fin de manche.
     * Elle ajoute un ActionListener au bouton de fin de manche, celle-ci est différente selon le mode de jeu.
     * @see model.JeuAleatoire
     * @see model.JeuMulti
     */
    public void setEndRoundBeaviour(){
        if(modele instanceof JeuAleatoire){
            vue.getBoutonFin().addActionListener(e -> {
                double score = modele.evaluate();
                if(score >= 0){
                    JOptionPane.showMessageDialog(null, "Score de la manche :" + score + "/ 100");
                    }
                else{
                    throw new IllegalStateException("Impossible de finir la manche");
                }
                if (modele.isOver()) {
                    double average = averageScore(modele.getScores());
                    JOptionPane.showMessageDialog(null, "Partie terminée.\n Score moyen : " + average + " / 100");
                    endGame();
                }
                else {
                    modele.turn(NOMBREDEFORMES);
                    
                    freeze(TIMER);
                }
            });
        }
        else if(modele instanceof JeuMulti){
            JeuMulti modele = (JeuMulti) this.modele;
            vue.getBoutonFin().addActionListener(e -> {
                if(modele.getJoueurActuel() == modele.getTesteurActuel()){
                    freeze(TIMER);
                    modele.setJoueurActuel((modele.getJoueurActuel()+1)%2);
                    JOptionPane.showMessageDialog(null, "C'est le tour du joueur "+ (modele.getJoueurActuel()+1) +", il dispose de "+TIMER/1000+" secondes pour observer");
                    
                    
                }
                else{
                    double score = modele.evaluate();
                    if(score >= 0){
                        JOptionPane.showMessageDialog(null, "Score de la manche :" + score + "/ 100\n");
                        modele.showFormes();
                        }
                    else{
                        throw new IllegalStateException("Impossible de finir la manche");
                    }
                    if (modele.isOver()) {
                        ArrayList<Double> scores1 = new ArrayList<>();
                        ArrayList<Double> scores2 = new ArrayList<>();
                        boolean joueur1 = true;
                        for (double s : modele.getScores()) {
                            if(s == -1.){
                                joueur1 = false;
                            }
                            else{   
                                if(joueur1){
                                    scores1.add(s);
                                }
                                else{
                                    scores2.add(s);
                                }
                            }
                            

                        }

                        JOptionPane.showMessageDialog(null, "Partie terminée.\n Score moyen du joueur1: " + averageScore(scores1) + " / 100\n Score moyen du joueur2: " + averageScore(scores2) + " / 100");
                        endGame();
                    }
                    else {
                        
                        modele.turn(NOMBREDEFORMES);
                    }
                        
                

                    
                    modele.switchTesteur();
                    modele.setJoueurActuel(modele.getTesteurActuel());
                }
                
            });
        }
    }

    /**
     * Méthode qui termine le jeu.
     * Elle supprime la vue du jeu de la fenêtre principale et réinitialise les références.
     * @see view.ViewJeu
     * @see view.ViewMenu
     */
    public void endGame() {
        vue.setVisible(false);
        vue.removeAll();
        vue.repaint();
        frame.remove(this.vue);
        vue = null;
        controleur = null;
        initializeMenu();
        
    }
    /**
     * Méthode qui renvoie la moyenne des socres de la liste.
     * @param scores Liste des scores
     * @return La moyenne des scores
     */
    public double averageScore(List<Double> scores) {
        int n = scores.size();
        double total = 0.;
        for (double score : scores) {
            total += score;

        }
        return total / n;
    }

    /**
     * Méthode gèle les formes actuelles.
     * @param time, temps (en millisecondes) à attendre
     */
    public void freeze(int time){
        controleur.placeur.lock();
        javax.swing.Timer timer = new javax.swing.Timer(time, t -> {
            modele.hideFormes();
            controleur.placeur.unlock();
        });
        timer.setRepeats(false);
        timer.start();
    }
    
}
