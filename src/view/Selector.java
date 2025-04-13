package view;

import javax.swing.JComboBox;

import model.Forme;
import model.forme.FormeType;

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
