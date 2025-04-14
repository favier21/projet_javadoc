package controller;

import java.awt.Frame;
import java.util.List;

import javax.swing.JOptionPane;

import model.JeuAleatoire;
import model.JeuMulti;
import model.ModeleJeu;
import view.ViewJeu;
import view.ViewMenu;

public class Orchestrator {

    private Frame frame;

    private ModeleJeu modele;
    private ViewJeu vue;
    private ControllerJeu controleur;

    public Orchestrator(Frame frame) {

        this.frame = frame;
        initializeMenu();

        
    }

    public void initializeMenu(){
        ViewMenu vueMenu = new ViewMenu();
        frame.add(vueMenu);
        frame.setSize(vueMenu.getPreferredSize());
        
        //devrais etre fait avec un Enum mais ça impliquerait d'ajouter une classe jeu similaire à FormeType
        vueMenu.getJeu1().addActionListener(e -> {
            vueMenu.setVisible(false);
            this.modele = new JeuAleatoire(800, 600);
            frame.remove(vueMenu);
            startGame();

        });

        vueMenu.getJeu2().addActionListener(e -> {
            vueMenu.setVisible(false);
            this.modele = new JeuMulti(800, 600);
            frame.remove(vueMenu);
            startGame();
        });
    }


    public void startGame() {
        this.vue = new ViewJeu(modele);
        frame.setSize(this.vue.getPreferredSize());
        this.vue.setSize(modele.getCadre());
        this.vue.setVisible(true);
        setEndRoundBeaviour();
        frame.add(this.vue);
        this.controleur = new ControllerJeu(modele, vue);
        this.controleur.startGame();
        controleur.startGame();
    }
    public ViewJeu getVue() {
        return this.vue;
    }

    public void setEndRoundBeaviour(){
        if(modele instanceof JeuMulti){
            vue.getBoutonFin().addActionListener(e -> {
                double nextplayer = modele.finishRound();

                double score = modele.evaluate();
                if(score >= 0){
                    JOptionPane.showMessageDialog(null, "Score de la manche :" + score + "/ 100\n c'est au tour de " + (int)(nextplayer+1) + " de jouer");
                    
                }
                else{
                    throw new IllegalStateException("Impossible de finir la manche");
                }
                if (modele.isLastRound()) {
                    List<Double> scores = modele.getScores();
                    double average1 = 0;
                    double average2 = 0;
                    for(int i = 0; i < scores.size(); i++){
                        if(i%2 == 0){
                            average1+= scores.get(i);
                        }
                        else{
                            average2+= scores.get(i);
                        }
                    }
                    average1 /= (scores.size()/2);
                    average2 /= (scores.size()/2);

                    
                    JOptionPane.showMessageDialog(null, "Partie terminée.\n Score moyen du joueur 1 : " + average1 + " / 100\nScore moyen du joueur 2 : " + average2 + " / 100");                     
                    endGame();
                }
                else {
                    modele.finishRound();
                    controleur.launchRound();
                }
            });
        }
        else if(modele instanceof JeuAleatoire){
            vue.getBoutonFin().addActionListener(e -> {
                double score = modele.evaluate();
                if(score >= 0){
                    JOptionPane.showMessageDialog(null, "Score de la manche :" + score + "/ 100");
                    }
                else{
                    throw new IllegalStateException("Impossible de finir la manche");
                }
                if (modele.isLastRound()) {
                    double average = modele.averageScore();
                    JOptionPane.showMessageDialog(null, "Partie terminée.\n Score moyen : " + average + " / 100");
                    endGame();
                }
                else {
                    modele.finishRound();
                    controleur.launchRound();
                    javax.swing.Timer timer = new javax.swing.Timer(6000, f -> {
                        modele.endShow();
                        vue.repaint();
                    });
                    timer.setRepeats(false);
                    timer.start();
                }
            });
        }
    }


    public void endGame() {
        vue.setVisible(false);
        vue.removeAll();
        vue.repaint();
        frame.remove(this.vue);
        vue = null;
        controleur = null;
        initializeMenu();
        
    }
}
