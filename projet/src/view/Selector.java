package view;

import javax.swing.JComboBox;

import model.forme.FormeType;
/**
 * Classe Selector permettant d'afficher la liste des formes sélectionnables
 */
public class Selector extends JComboBox<FormeType> {

    /**
     * Constructeur de la classe
     */
    public Selector() {
        super();
        for (FormeType type : FormeType.values()) {
            addItem(type);
        } 
        
        this.setBounds(10, 10, 100, 25);
    }
    /**
     * Méthode permettant de sélectionner un item
     * @return Le type d'item sélectionné
     */
    public FormeType getSelectedForme() {
        return (FormeType) getSelectedItem();
    }
    
}