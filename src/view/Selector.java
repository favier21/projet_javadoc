package view;

import javax.swing.JComboBox;

import model.forme.FormeType;
/**
 * Classe Selector Permettant d'afficher la liste des formes sélectionnables
 */
public class Selector extends JComboBox<FormeType> {
    private static final long serialVersionUID = 1L;

    public Selector() {
        super();
        for (FormeType type : FormeType.values()) {
            addItem(type);
        } 
        
        this.setBounds(10, 10, 100, 25);
    }

    public FormeType getSelectedForme() {
        return (FormeType) getSelectedItem();
    }
    
}
