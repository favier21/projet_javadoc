
package model;

import java.awt.Dimension;
import java.util.*;

import model.forme.Forme;

/**
 * Classe JeuMulti définissant le comportement d'un jeu de mémorisation avec des formes générées à tour de rôle par deux joueurs.
 * @see JeuFormes
 */
public class JeuMulti extends JeuFormes{
    
    /**
     * Formes du joueur 1
     */
    private ArrayList<Forme> formesj1;
    /**
     * Formes du joueur 2
     */
    private ArrayList<Forme> formesj2;

    /**
     * Score du joueur 1
     */
    private List<Double> scoresj1;
     /**
     * Score du joueur 2
     */
    private List<Double> scoresj2;

     /**
     * Nombre correspondant au Joueur qui créait les formes à reproduire
     */
    private int testeurActuel;
    /**
     * Nombre correspondant au Joueur pouvant placer des formes
     */
    private int joueurActuel;
    /**
     * Nombre de formes maximum pouvant être créés.
     */
    private int limiteFormes;

    /**
     * Variable définissant si les formes du joueur testeur sont affichées ou non
     */
    private boolean showFormes;
    /**
     * Constructeur de la classe JeuMulti.
     * @param longueur Longueur du cadre
     * @param largeur Largeur du cadre
     * @param nombreDeManches Nombre de manches
     */
    public JeuMulti(int longueur, int largeur, int nombreDeManches) {
        super(new Dimension(longueur, largeur), nombreDeManches);
        this.testeurActuel = 0;
        this.joueurActuel = 0;
        this.formesj1 = new ArrayList<>();
        this.formesj2 = new ArrayList<>();
        this.scoresj1 = new ArrayList<>();
        this.scoresj2 = new ArrayList<>();

        this.limiteFormes = 4;

    }
    /**
     * Méthode qui démarre le jeu.
     * @param nombreDeFormes Nombre de formes maximale qu'un joueur peut placer
     */
    public void start(int nombreDeFormes) {
        formesj1.clear();
        formesj2.clear();
        this.showFormes = true;
        super.turn(nombreDeFormes);
    }

    /**
     * Méthode qui passe au tour suivant
     * @param nombreDeFormes Nombre de formes maximale qu'un joueur peut placer
     */
    public void turn(int nombreDeFormes){

        formesj1.clear();
        formesj2.clear();
        super.turn(nombreDeFormes);
    }
    /**
     * Getter du joueur plaçant les formes à retenir.
     * @return le joueur qui doit placer les formes
     */
    public int getTesteurActuel(){
        return this.testeurActuel;
    }
    /**
     * Getter du joueur courant.
     * @return le joueur courant
     */
    public int getJoueurActuel(){
        return this.joueurActuel;
    }
    /**
     * Setter du joueur courant.
     * @param joueur le joueur courant
     */
    public void setJoueurActuel(int joueur){
        this.joueurActuel = joueur; 
    }

    /**
     * Méthode qui change le joueur testeur
     */
    public void switchTesteur(){
        this.testeurActuel = (this.testeurActuel+1)%2;  
    }

    /**
     * Méthode qui renvoie la liste des Formes à afficher.
     * @return La liste des formes à afficher
     */
    public ArrayList<Forme> getFormesShown(){
        if(this.showFormes){
            if(this.testeurActuel == 0){
                return formesj1;
            }
            return formesj2;
        }
        if(this.testeurActuel == 0){
            return formesj2;
        }
        return formesj1;
    }
    /**
     * Méthode ajoute une forme au joueur courant.
     * @param forme La forme à ajouter
     * @return La forme ajoutée ou null si le joueur a déjà atteint la limite de formes
     */
    @Override
    public Forme addForme(Forme forme) {
        if(this.joueurActuel == 0){
            if(formesj1.size() >= limiteFormes){
                return null;
            }
            formesj1.add(forme);
        }else{
            if(formesj2.size() >= limiteFormes){
                return null;
            }
            formesj2.add(forme);
        }
        observerNotifier();
        return forme;
    }
    /**
     * Méthode qui évalue le score du joueur testé.
     * Ajoute le score à la liste des scores du joueur
     * @return le score du joueur testé
     */
    @Override
    public double evaluate(){
        ArrayList<Forme> formesOriginales ;
        ArrayList<Forme> formesUser ;
        

        if(this.getTesteurActuel() == 0){
            formesOriginales = new ArrayList<>(formesj1);
            formesUser = new ArrayList<>(formesj2);
        }else{
            formesOriginales = new ArrayList<>(formesj2);
            formesUser = new ArrayList<>(formesj1);
        }

        if(formesOriginales.size()==0){
            if(this.joueurActuel == 0){
                scoresj1.add(100.);
            }else{
                scoresj2.add(100.);
            }
            return 100;
        }
        if(formesUser.size()==0){
            if(this.joueurActuel == 0){
                scoresj1.add(0.);
            }else{
                scoresj2.add(0.);
            }
            return 0;
        }
        double score = 0;
        for(Forme fo : formesOriginales){
            double scoretmp=0;
            for(Forme fu : formesUser){
                scoretmp=Math.max(scoretmp, this.scoringStrategy.evaluate(fo, fu));
            }
            score += scoretmp;
        }
        if(this.joueurActuel == 0){
            scoresj1.add(score / formesOriginales.size());
        }else{
            scoresj2.add(score / formesOriginales.size());
        }
        return score / formesOriginales.size();

    }


    /**
     * Méthode qui supprime la forme la plus proche des coordonnées données.
     * @param x abscisse des coordonnées
     * @param y ordonnée des coordonnées
     */
    @Override
    public void deleteForme(int x, int y) {
        ArrayList<Forme> formesUser;
        if(this.testeurActuel == 0){
            formesUser = formesj1;

        }else{
            formesUser = formesj2;
        }
        Forme toDeletForme = null;
        for (Forme f : formesUser) {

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
     * Méthode qui supprime la forme donnée.
     * @param forme La forme à supprimer
     */
    public void deleteForme(Forme forme){
        if(this.testeurActuel == 0){
            formesj1.remove(forme);
        }else{
            formesj2.remove(forme);
        }
        notifyObservers();
    }
    /**
     * Méthode qui renvoie la Forme la première forme qui contient les coordonnées.
     * @param x abscisse des coordonnées
     * @param y ordonnées des coordonées
     * @return La première Forme qui contient les coordonnées ou null si il n'y a aucune Forme a ces coordonnées
     */
    @Override
    public Forme getFormeNear(int x, int y) {
        ArrayList<Forme> formesUser;
        if(this.joueurActuel == 0){
            formesUser = formesj1;

        }else{
            formesUser = formesj2;
        }

        for (int i = formesUser.size()-1; i >= 0; i--) {
            Forme f = formesUser.get(i);
            if (f.contient(x, y)) {
                return f;
            }
        }
        return null;
    }

    /**
     * Méthode qui cache les formes du testeur.
     */
    @Override
    public void hideFormes() {
        showFormes = false;
        if(this.testeurActuel == 0){
            formesj2.clear();
        } else{
            formesj1.clear();
        }
        notifyObservers();
    }
    /**
     * Méthode qui affiche les formes du testeur.
     */
    @Override
    public void showFormes() {
        showFormes = true;
        notifyObservers();
    }

    /**
     * Méthode qui renvoie la liste des scores.
     * la liste est séparée par un -1.
     * Le premier joueur est à gauche et le second à droite.
     * @return La liste des scores
     */
    @Override
    public List<Double> getScores() {
        List<Double> combinedScores = new ArrayList<>();
        int maxSize = Math.max(scoresj1.size(), scoresj2.size());
        for (int i = 0; i < maxSize; i++) {
            combinedScores.add(i < scoresj1.size() ? scoresj1.get(i) : 0.0);
        }
        combinedScores.add(-1.); // ajout d'un séparateur
        for (int i = 0; i < maxSize; i++) {
            combinedScores.add(i < scoresj2.size() ? scoresj2.get(i) : 0.0);
        }
        return combinedScores;
         
    }



}
