package controller;

import java.awt.Color;
import javax.swing.JColorChooser;
import javax.swing.JPanel;

/**
 * Classe qui permet de choisir une couleur.
 */
public class ColorPicker extends JPanel{

    
    /**
     * Méthode qui permet de choisir une couleur
     * @param initialColor Couleur initiale
     * @return La couleur sélectionnée
     */
    public static Color pickColor(Color initialColor) {
        return JColorChooser.showDialog(null, "Choose a Color", initialColor);
    }
}