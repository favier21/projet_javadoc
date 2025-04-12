package model;

import util.*;

import java.util.*;

public class ModeleJeu extends ObservableCustom {

    private ArrayList<Forme> formesOriginales = new ArrayList<>();
    private ArrayList<Forme> formesUser = new ArrayList<>();
    private boolean showFormes = true;

    public void generateFormes(FormeFactory factory, int n) {
        formesOriginales.clear();
        for (int i = 0; i < n; i++) {
            formesOriginales.add(factory.createForme());
        }
        showFormes = true;
        notifyObservers();
    }

    // TODO: à revoir, vu que ça ne fonctionne pas comme je le veux maison rentre bien dedans, 
    // faudra revoir pour supprimer quand on a la souris sur la forme, et non dans son radius, et éviter de faire pour chaque cas de forme
    public void deleteForme(int x, int y) {
        System.out.println("on rentre bien dans la fonction supprimer, avec les coords " + x + " et " + y);
        Forme toDeletForme = null;
        for (Forme f : formesUser) {

            // TODO: ajouter le moyen de ne supprimer que la forme sélectionné
            double dist = Math.hypot(x - f.x, y - f.y);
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

    public void endShow() {
        showFormes = false;
        notifyObservers();
    }

    public void addFormesUser(Forme f) {
        formesUser.add(f);
        notifyObservers();
    }

    public ArrayList<Forme> getFormesShown() {
        return showFormes ? formesOriginales : formesUser;
    }

    public Forme getFormeUserNear(int x, int y) {
        for (int i = formesUser.size()-1; i >= 0; i--) {
            Forme f = formesUser.get(i);
            if (f.contient(x, y)) {
                return f;
            }
        }
        return null;
    }
    
    public int evaluate() {
        return 0;
        // TODO : faire une fonction d'évaluation des formes
    }

    public void observerNotifier() {
        notifyObservers();
    }

}
