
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

public class JeuAleatoire extends ModeleJeu{
    


    private Random random;


    public JeuAleatoire(int longueur, int largeur) {
        super(longueur, largeur);
        this.random = new Random();
    }
    public JeuAleatoire(int longueur, int largeur, long seed) {
        this(longueur, largeur);
        this.random.setSeed(seed);
    }

    /**
     * Méthode qui génère les Formes Originales du tour
     * @param factory Factory utilisé pour créer les formes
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
}
