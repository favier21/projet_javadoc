package controller;

import java.awt.Color;
import javax.swing.JColorChooser;
import javax.swing.JPanel;

/**
 * Class qui permet de controler le jeu
 * @author Hugo Favier
 */
public class ColorPicker extends JPanel{

    
    /**
     * Méthode qui permet de choisir une couleur
     * @param initialColor Couleur initiale
     * @return
     */
    public static Color pickColor(Color initialColor) {
        return JColorChooser.showDialog(null, "Choose a Color", initialColor);
    }
}