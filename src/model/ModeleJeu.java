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
    
    public int evaluate() {
        return 0;
        // TODO : faire une fonction d'évaluation des formes
    }
}
