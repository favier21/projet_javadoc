
package model;

import util.*;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Rectangle;
import java.util.*;

import model.forme.Forme;
import model.forme.FormeType;
import model.forme.factory.FormeFactory;
import model.forme.factory.FormeFactoryAlea;



public class JeuAleatoire extends JeuFormes{

    private Random random;

    /**
     * Liste des formes montrées au Joueur pour être mémorisée et les replacé
     */
    protected ArrayList<Forme> formesOriginales = new ArrayList<>();

    /**
     * Liste des formes placées par le Joueur
     */
    protected ArrayList<Forme> formesUser = new ArrayList<>();

    /**
     * Booléen représentant l'affichage des formes
     */
    protected boolean showFormes = true;

    /**
     * Liste des double contenant les scores des différent jeu
     */
    protected final List<Double> scores = new ArrayList<>();


    public JeuAleatoire(int longueur, int largeur, int nombreDeManches) {
        super(new Dimension(longueur, largeur), nombreDeManches);
        this.random = new Random();
    }
    public JeuAleatoire(int longueur, int largeur, int nombreDeManches, long seed) {
        this(longueur, largeur,nombreDeManches);
        this.random.setSeed(seed);
    }

    /**
     * Méthode qui génère les Formes Originales du tour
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

    @Override
    public void start(int nombreDeFormes) {
        this.turn(nombreDeFormes);
    }

    @Override
    public void turn(int nombreDeFormes) {
        formesOriginales.clear();
        formesUser.clear();
        this.generateFormes(nombreDeFormes);
        showFormes = true;
        
        super.turn(nombreDeFormes);
    }

    @Override
    public Forme addForme(Forme forme) {
        formesUser.add(forme);
        notifyObservers();
        return forme;
    }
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

    public void deleteForme(Forme forme) {
        formesUser.remove(forme);
        notifyObservers();
    }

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

    public ArrayList<Forme> getFormesShown(){
        return showFormes ? formesOriginales : formesUser;
    }

    @Override
    public void hideFormes() {
        showFormes = false;
        formesUser.clear();
        notifyObservers();
    }
    @Override
    public void showFormes() {
        showFormes = true;
        notifyObservers();
    }
    public List<Double> getScores() {
        return this.scores;
    }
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
        scores.add(score / formesOriginales.size());
        return score / formesOriginales.size();

    }
}
