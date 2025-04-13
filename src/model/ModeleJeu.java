package model;

import util.*;

import java.awt.Dimension;
import java.util.*;

import model.forme.Forme;
import model.forme.factory.FormeFactory;

import model.scoring.ScoringStrategy;
/**
 * Classe Modèle pour utilisé le pattern MVC
 * @author Nicolas Galot
 */
public abstract class ModeleJeu extends ObservableCustom {

    private ScoringStrategy scoringStrategy;

    /**
     * Liste des formes montrées au Joueur pour être mémorisée et les replacé
     */
    private ArrayList<Forme> formesOriginales = new ArrayList<>();

    /**
     * Liste des formes placées par le Joueur
     */
    private ArrayList<Forme> formesUser = new ArrayList<>();

    /**
     * Booléen représentant l'affichage des formes
     */
    private boolean showFormes = true;

    /**
     * Liste des double contenant les scores des différent jeu
     */
    private final List<Double> scores = new ArrayList<>();

    /**
     * entier représentant le tour courant
     */
    private int currentTurn = 0;
    
    /**
     * entier représentant le nombre de manche total
     */
    private int nbManches = 3;

    private Dimension cadre;

    public ModeleJeu(int longueur, int largeur) {
        this.cadre = new Dimension(longueur, largeur);
        this.scoringStrategy = ScoringStrategy.AREA_SCORING;
    }

    /**
     * Méthode qui génère les Formes Originales du tour
     * @param factory Factory utilisé pour créer les formes
     * @param n Nombre de formes a créer
     */
    public void generateFormes(FormeFactory factory, int n) {
        formesOriginales.clear();
        for (int i = 0; i < n; i++) {
            formesOriginales.add(makeForme(factory));
        }
        showFormes = true;
        notifyObservers();
    }

    public abstract Forme makeForme(FormeFactory factory);
    /**
     * Méthode pour supprimer la forme qui se trouve aux coordonnéens donnée en argument
     * @param x abscisse du point ou il faut supprimer la forme
     * @param y ordonnées du point ou il faut supprimer la forme
     */
    public void deleteForme(int x, int y) {
        // System.out.println("on rentre bien dans la fonction supprimer, avec les coords " + x + " et " + y);
        Forme toDeletForme = null;
        for (Forme f : formesUser) {

            // TODO: ajouter le moyen de ne supprimer que la forme sélectionné sinon on laisse pour la figure la pros proche la plus récente
            double dist = Math.hypot(x - f.getX(), y - f.getY());
            if (dist <= 50) {
                toDeletForme = f;
                break;
            }
        }
        if (toDeletForme != null) {
            formesUser.remove(toDeletForme);
            notifyObservers();
        }
        
    }

    /**
     * Méthode pour arréter l'affichage des formes
     */
    public void endShow() {
        showFormes = false;
        formesUser.clear();
        notifyObservers();
    }

    /**
     * Méthode pour ajouter des Formes à la liste des Formes placées par le Joueur
     * @param f Nouvelle Forme a ajouter a la liste des Formes placées par le Joueur
     */
    public void addFormesUser(Forme f) {
        formesUser.add(f);
        notifyObservers();
    }
    public void removeFormesUser(Forme f) {
        formesUser.remove(f);
        notifyObservers();
    }

    /**
     * Méthode qui renvoie la liste des Formes à afficher selon l'argument showFormes
     * @return La liste des formes à afficher
     */
    public ArrayList<Forme> getFormesShown() {
        return showFormes ? formesOriginales : formesUser;
    }

    /**
     * Méthode qui renvoie la Forme la première forme qui contient les coordonnées
     * @param x abscisse des coordonnées 
     * @param y ordonnées des coordonées
     * @return La première Forme qui contient les coordonnées ou null si il n'y a aucune Forme a ces coordonnées
     */
    public Forme getFormeUserNear(int x, int y) {
        for (int i = formesUser.size()-1; i >= 0; i--) {
            Forme f = formesUser.get(i);
            if (f.contient(x, y)) {
                return f;
            }
        }
        return null;
    }
    
    /**
     * Méthode qui renvoie le score obtenu durant la manche, en fonction de la position de la forme et de sa taille
     * @return le score obtenu sur ce round
     */
     public double evaluate() {
        if(formesUser.size()==0){
            return 0;
        }
        double score = 0;
        int i = 0;
        for(Forme fo : formesOriginales){
            double scoretmp=0;
            for(Forme fu : formesUser){
                scoretmp=Math.max(scoretmp, this.scoringStrategy.evaluate(fo, fu));
            }
            score += scoretmp;
        }
        return score / formesOriginales.size();

    }
    
    // public int evaluate() {
    //     int scoreTotal = 0;
    //     int nb = Math.min(formesOriginales.size(), formesUser.size());
    //     int mb = Math.max(formesOriginales.size(), formesUser.size());

    //     // TODO: faut refaire cette... chose
    //     for (int i = 0; i < nb; i++) {
    //         Forme reference = formesOriginales.get(i);
    //         Forme userForme = formesUser.get(i);
    //         scoreTotal += evaluateForme(reference, userForme);
    //     }
    //     // test égualité ? Vrai : Faux
    //     return scoreTotal / (mb == 0 ? 1 : mb);
    // }


    // private int evaluateForme(Forme ref, Forme user) {
    //     int note = 100;

    //     int dx = ref.getX() - user.getX();
    //     int dy = ref.getY() - user.getY();
    //     double dist = Math.hypot(dx, dy);

    //     if (dist > 100) {
    //         note -= 50;
    //     }
    //     else {
    //         note -= dist/2;
    //     }

    //     if (ref instanceof Cercle && user instanceof Cercle) {
    //         int dr = Math.abs(((Cercle) ref).getRayon() - ((Cercle) user).getRayon());
    //         note -= dr;
    //     }

    //     if (ref instanceof RectangleForme && user instanceof RectangleForme) {
    //         int dw = Math.abs(((RectangleForme) ref).getLargeur() - ((RectangleForme) ref).getLargeur());
    //         int dh = Math.abs(((RectangleForme) ref).getLongueur() - ((RectangleForme) ref).getLongueur());
    //         note -= (dw + dh) / 2;

    //     }

    //     return Math.max(0, note);
        
    // }

    /**
     * Méthode pour notifier aux autres observer
     */
    public void observerNotifier() {
        notifyObservers();
    }

    /**
     * Getter du tour courant
     * @return le tour courant
     */
    public int getCurrentRound() {
        return this.currentTurn;
    }

    /**
     * Setter du nombre de Rounds
     * @param n nouveau round
     */
    public void setNbRounds(int n) {
        this.nbManches = n;
    }

    /**
     * Méthode qui lance un nouveau round
     * @param factory Factory qui va fabriquer les Formes
     * @param nFormes nombre de formes a créer
     */
    public void newRound(FormeFactory factory, int nFormes) {
        formesOriginales.clear();
        formesUser.clear();
        for (int i = 0; i < nFormes; i++) {
            formesOriginales.add(makeForme(factory));
        }
        showFormes = true;
        observerNotifier();
    }

    /**
     * Méthode qui finit un round
     * @return le score effectué
     */
    public double finishRound() {
        double score = evaluate();
        scores.add(score);
        currentTurn++;
        return score;
    }

    /**
     * Méthode qui fait la moyenne de tout les scores
     * @return le score moyen
     */
    public double averageScore() {
        int n = scores.size();
        double total = 0.;
        for (int i = 0; i < n; i++) {
            total += scores.get(i);
        }
        return total / n;
    }

    /**
     * Méthode qui vérifie si ce round est le dernier
     * @return true si on se trouve dans le dernier round et false sinon
     */
    public boolean isLastRound() {
        return currentTurn >= nbManches;
    }

    public Dimension getCadre() {
        return cadre;
    }

    public void setScoringStrategy(ScoringStrategy scoringStrategy) {
        this.scoringStrategy = scoringStrategy;
    }
}
