package util;

import java.util.*;

/**
 * Classe permettant d'utiliser le pattern Observer
 * @author Nicolas Galot
 */
public abstract class ObservableCustom {
    
    /**
     * Liste des différents modèle observer
     */
    private final ArrayList<Observer> observers = new ArrayList<>();

    /**
     * Méthode qui permet d'ajouter un Observer a la liste des modèle observer
     * @param o Observer a ajouter
     */
    public void addObserver(Observer o) {
        observers.add(o);
    }

    /**
     * Méthode qui supprime de la liste le modèle donné en argument
     * @param o modèle à supprimer de la liste
     */
    public void removeObserver(Observer o) {
        observers.remove(o);
    }

    /**
     * Méthode qui met a jour tous les observer
     */
    public void notifyObservers() {
        for (Observer o : observers) {
            o.update();
        }
    }


}
