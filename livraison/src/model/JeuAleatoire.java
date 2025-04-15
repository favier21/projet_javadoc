
package model;


import java.awt.Color;
import java.awt.Dimension;
import java.util.*;

import model.forme.Forme;
import model.forme.FormeType;
import model.forme.factory.FormeFactory;
import model.forme.factory.FormeFactoryAlea;


/**
 * Classe JeuAleatoire définissant le comportement d'un jeu de mémorisation avec des formes générées aléatoirement.
 * @see JeuFormes
 */
public class JeuAleatoire extends JeuFormes{

    private Random random;

    /**
     * Liste des formes montrées au Joueur pour être mémorisée et les replacé.
     */
    protected ArrayList<Forme> formesOriginales = new ArrayList<>();

    /**
     * Liste des formes placées par le Joueur, permet de les differencier des formes montrées.
     */
    protected ArrayList<Forme> formesUser = new ArrayList<>();

    /**
     * Booléen représentant l'affichage des formes.
     */
    protected boolean showFormes = true;

    /**
     * Liste des double contenant les scores des différent jeu.
     */
    protected final List<Double> scores = new ArrayList<>();

    /**
     * Constructeur Principal de la classe.
     * @param longueur longueur du plateau dans lequel les formes sont créés
     * @param largeur largeur du plateau dans lequel les formes sont créés
     * @param nombreDeManches Nombre de manches à jouer (fournis par l'orchestrateur)
     */
    public JeuAleatoire(int longueur, int largeur, int nombreDeManches) {
        super(new Dimension(longueur, largeur), nombreDeManches);
        this.random = new Random();
    }
    /**
     * Constructeur de la classe permettant de donner une seed pour l'aléatoire.
     * @param longueur longueur du plateau dans lequel les formes sont créés
     * @param largeur largeur du plateau dans lequel les formes sont créés
     * @param nombreDeManches Nombre de manches à jouer (fournis par l'orchestrateur)
     * @param seed Graine servant à générer des formes aléatoires
     */
    public JeuAleatoire(int longueur, int largeur, int nombreDeManches, long seed) {
        this(longueur, largeur,nombreDeManches);
        this.random.setSeed(seed);
    }

    /**
     * Méthode qui génère les Formes Originales du tour.
     * @param n Nombre de formes a créer
     */
    public void generateFormes(int n){
        formesOriginales.clear();
        ArrayList<FormeFactory> factories = new ArrayList<FormeFactory>();
        for(FormeType formeType : FormeType.values()){
            factories.add(formeType.getFactory());
        }
        FormeFactory factory = new FormeFactoryAlea(factories);


        for (int i = 0; i < n; i++) {
            formesOriginales.add(makeForme(factory));
        }
        showFormes = true;
        notifyObservers();
    }
    
    /**
     * Méthode qui génère une forme aléatoirement à partir de sa factory.
     * @param factory factory permettant de créer la forme
     */
    public Forme makeForme(FormeFactory factory) {
        // TODO : pouvoir definir la taille de la forme en paramètre
        int maxSize = 200;
        int minSize = 10;

        int x = maxSize + random.nextInt((int) this.getCadre().getWidth() - 2*maxSize);
        int y = maxSize + random.nextInt((int) this.getCadre().getHeight() - 2*maxSize);

        Color couleur = new Color(random.nextInt(256), random.nextInt(256), random.nextInt(256));
        int x2 = x + minSize + random.nextInt(maxSize - minSize);
        int y2 = y + minSize + random.nextInt(maxSize - minSize);

        
        return factory.createForme(x, y, couleur, x2, y2);
    }

    /**
     * Méthode démarant un tour. Pour un jeu random, elle équivaux à commencer directement le premier tour.
     * @param nombreDeFormes Nombre de formes a créer
     */
    @Override
    public void start(int nombreDeFormes) {
        this.turn(nombreDeFormes);
    }

    /**
     * Méthode initialisant le modèle pour un nouveau tour.
     * @param nombreDeFormes Nombre de formes a créer
     */
    @Override
    public void turn(int nombreDeFormes) {
        formesOriginales.clear();
        formesUser.clear();
        this.generateFormes(nombreDeFormes);
        showFormes = true;
        
        super.turn(nombreDeFormes);
    }

    /**
     * Méthode ajoutant la forme aux formes faites par le joueur.
     * @param forme La forme faite par l'utilisateur à placer
     */
    @Override
    public Forme addForme(Forme forme) {
        formesUser.add(forme);
        notifyObservers();
        return forme;
    }
    
    /**
     * Méthode qui supprime la forme la plus proche des coordonnées données. Pour un jeu aléatoire, seules les pièces du joueur sont supprimable.
     * @param x abscisse des coordonnées
     * @param y ordonnée des coordonnées
     */
    public void deleteForme(int x, int y) {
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
     * Méthode qui supprime la forme donnée. Pour un jeu aléatoire, seules les pièces du joueur sont supprimable.
     * @param forme La forme à supprimer
     */
    public void deleteForme(Forme forme) {
        formesUser.remove(forme);
        notifyObservers();
    }
    /**
     * Méthode qui renvoie la Forme la première forme qui contient les coordonnées. Seules les pièces du joueur sont récupérables de cette manière.
     * @param x abscisse des coordonnées 
     * @param y ordonnées des coordonées
     * @return La première Forme qui contient les coordonnées ou null si il n'y a aucune Forme a ces coordonnées
     */
    @Override
    public Forme getFormeNear(int x, int y) {
        for (int i = formesUser.size()-1; i >= 0; i--) {
            Forme f = formesUser.get(i);
            if (f.contient(x, y)) {
                return f;
            }
        }
        return null;
    }

    /**
     * Méthode qui renvoie la liste des Formes à afficher. Permet de cacher les pieces appres un certain temps.
     * @return La liste des formes à afficher
     */
    public ArrayList<Forme> getFormesShown(){
        return showFormes ? formesOriginales : formesUser;
    }

    /**
     * Méthode qui cache les formes générées.
     */
    @Override
    public void hideFormes() {
        showFormes = false;
        formesUser.clear();
        notifyObservers();
    }
    /**
     * Méthode qui affiche les formes générées.
     */
    @Override
    public void showFormes() {
        showFormes = true;
        notifyObservers();
    }
    /**
     * Méthode qui renvoie la liste des scores.
     * @return La liste des scores
     */
    public List<Double> getScores() {
        return this.scores;
    }
    /**
     * Méthode qui évalue le score du joueur.
     * Ajoute également le score à la liste des scores du joueur.
     * @return le score du joueur
     */
    public double evaluate() {
        if(formesUser.size()==0){
            this.scores.add(0.);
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
        scores.add(score / formesOriginales.size());
        return score / formesOriginales.size();

    }
}
