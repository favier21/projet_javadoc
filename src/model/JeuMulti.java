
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

/**
 * Classe Modèle pour utilisé le pattern MVC
 * @author Hugo favier
 */

public class JeuMulti extends ModeleJeu{
    

    private int nombreDeFormes = 4;
    private int joueurActuel;

    public JeuMulti(int longueur, int largeur) {
        super(longueur, largeur);
        this.joueurActuel = 0;
    }


    public void generateFormes(int n){
        formesOriginales.clear();
        this.nombreDeFormes = n;
        
        showFormes = true;
        notifyObservers();
    }
    
    public Forme makeForme(FormeFactory factory) {
        return factory.createForme(0,0, Color.RED, 0, 0);
    }

    @Override
    public double finishRound() {
        if(this.joueurActuel == 0){
            this.formesOriginales = new ArrayList<>(this.formesUser);
            this.formesUser.clear();
            this.endShow();
        }
        else{
            double score = evaluate();
            scores.add(score);
            currentTurn++;
        }
        return this.joueurActuel;

    }

    @Override
    public void addFormesUser(Forme f) {
        if (formesUser.size() >= nombreDeFormes) {
            return;
        }
        super.addFormesUser(f);
    }
    public int getJoueurActuel(){
        return this.joueurActuel;
    }
    
    public void switchJoueur(){
        this.joueurActuel = (this.joueurActuel+1)%2;       
    }
}
