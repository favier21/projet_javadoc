package model.forme.factory;

import java.awt.Color;
import java.lang.Math;
import static org.junit.Assert.*;
import org.junit.Test;

import model.forme.RectangleForme;
import model.forme.Forme;

/**
 * Classe qui teste les RectangleFactory
 * @author Laloux Loic
 */
public class RectangleFactoryTest {
    
    /**
     * Constructeur de la classe
     */
    public RectangleFactoryTest(){

    }

    /**
     * Méthode qui test la création des Cercle
     */
    @Test
    public void testCreateForme(){
        RectangleForme test1 = new RectangleForme(0, 0, 0, 0, Color.BLACK);
        RectangleForme test2 = new RectangleForme(100, 100, 100, 100, Color.RED);
        RectangleForme test3 = new RectangleForme(0, 0, 100, 100, Color.ORANGE);

        RectangleFactory Factory = new RectangleFactory();

        Forme fCreer1 = Factory.createForme(0, 0, Color.BLACK, 0, 0);
        Forme fCreer2 = Factory.createForme(100, 100, Color.RED, 200, 200);
        Forme fCreer3 = Factory.createForme(100, 100, Color.ORANGE, 0, 0);

        assertTrue(test1.isEqual(fCreer1));
        assertTrue(test2.isEqual(fCreer2));
        assertTrue(test3.isEqual(fCreer3));



    }

}
