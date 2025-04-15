package model;

import util.*;

import java.awt.Dimension;
import java.util.*;

import model.forme.Forme;

import model.scoring.ScoringStrategy;

/**
 * Classe abstraite JeuFormes définissant le comportement générale d'un jeu de mémorisation.
 */
public abstract class JeuFormes extends ObservableCustom {
    /**
     * Stratégie de scoring utilisée pour évaluer les formes
     */
    protected ScoringStrategy scoringStrategy;
    /**
     * Cadre de jeu
     */
    private Dimension cadre;
    /**
     * Nombre de tours dans le jeu
     */
    private int nbTurns;

    /**
     * Tour actuel 
     */
    private int currentTurn = 0;

    /**
     * Constructeur de la classe
     * @param cadre Cadre du jeu
     * @param nbManches Nombre de manches
     */
    public JeuFormes(Dimension cadre,int nbManches) {
        this.cadre = cadre;
        this.scoringStrategy = ScoringStrategy.AREA_SCORING;
        this.nbTurns = nbManches;
        this.currentTurn = 0;

    }

    /**
     * Méthode abstraite qui démarre le jeu
     * @param nombreDeFormes Nombre de formes maximale qu'un joueur peut placer
     */
    public abstract void start(int nombreDeFormes);

    /**
     * Méthode qui passe au tour suivant
     * @param nombreDeFormes Nombre de formes maximale qu'un joueur peut placer
     */
    public void turn(int nombreDeFormes){
        if(!isOver()){
            this.currentTurn++;
        }
        observerNotifier();
    }
    /**
     * Méthode qui renvoie la liste des Formes à afficher selon l'argument showFormes
     * @return La liste des formes à afficher
     */
    public abstract ArrayList<Forme> getFormesShown() ;

    /**
     * Méthode qui renvoie la liste des Formes à afficher selon l'argument showFormes
     * @param forme La forme à ajouter
     * @return La liste des formes à afficher
     */
    public abstract Forme addForme(Forme forme);

    /**
     * Méthode qui supprime la forme la plus proche des coordonnées données
     * @param x abscisse des coordonnées
     * @param y ordonnée des coordonnées
     */
    public abstract void deleteForme(int x, int y);
    /**
     * Méthode qui supprime la forme donnée
     * @param forme La forme à supprimer
     */
    public abstract void deleteForme(Forme forme);

    /**
     * Méthode qui renvoie la Forme la première forme qui contient les coordonnées
     * @param x abscisse des coordonnées 
     * @param y ordonnées des coordonées
     * @return La première Forme qui contient les coordonnées ou null si il n'y a aucune Forme a ces coordonnées
     */
    public abstract Forme getFormeNear(int x, int y) ;

    /**
     * Méthode vérifiant si tous les tours se sont écoulés
     * @return true si la partie est terminée
     */
    public boolean isOver(){
        return this.currentTurn >= this.nbTurns;
    }
    /**
     * Méthode qui Définie la stratégie utilisé pour calculer les scores
     * @param scoringStrategy La stratégie choisie
     */
    public void setScoringStrategy(ScoringStrategy scoringStrategy) {
        this.scoringStrategy = scoringStrategy;
    }

    /**
     * Méthode qui renvoie le score obtenu durant la manche, en fonction de la position de la forme et de sa taille.
     * @return le score obtenu sur ce round
     */
    public abstract double evaluate();

    /**
     * Méthode qui renvoie les dimensions du cadre du modèle. Permet de définir la taille de la vue.
     * @return Les dimensions du cadre du modèle
     */
    public Dimension getCadre() {
        return cadre;
    }
    /**
     * Méthode qui renvoie la liste des scores.
     * @return La liste des scores
     */
    public abstract List<Double> getScores();

    /**
     * Méthode qui cache des formes.
     */
    public abstract void hideFormes() ;
    
    /**
     * Méthode qui affiche des formes.
     */
    public abstract void showFormes() ;
    /**
     * Méthode pour notifier aux autres observer
     */
    public void observerNotifier() {
        notifyObservers();
    }
    
} 

