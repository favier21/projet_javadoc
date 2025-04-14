package model;

import util.*;

import java.awt.Dimension;
import java.util.*;

import model.forme.Forme;
import model.forme.factory.FormeFactory;

import model.scoring.ScoringStrategy;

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

    public boolean isOver(){
        return this.currentTurn >= this.nbTurns;
    }

    public void setScoringStrategy(ScoringStrategy scoringStrategy) {
        this.scoringStrategy = scoringStrategy;
    }

    /**
     * Méthode qui renvoie le score obtenu durant la manche, en fonction de la position de la forme et de sa taille
     * @return le score obtenu sur ce round
     */
    public abstract double evaluate();

    public Dimension getCadre() {
        return cadre;
    }
    
    public abstract List<Double> getScores();

    public abstract void hideFormes() ;
    
    public abstract void showFormes() ;
    /**
     * Méthode pour notifier aux autres observer
     */
    public void observerNotifier() {
        notifyObservers();
    }
    
} 

