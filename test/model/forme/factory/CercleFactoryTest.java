package model.forme.factory;

import java.awt.Color;
import java.lang.Math;
import static org.junit.Assert.*;
import org.junit.Test;

import model.forme.Cercle;
import model.forme.Forme;


/**
 * Classe qui teste les CercleFactory
 * @author Laloux Loic
 */
public class CercleFactoryTest {
    

    /**
     * Constructeur de la classe
     */
    public CercleFactoryTest(){

    }

    /**
     * Méthode qui test la création des Cercle
     */
    @Test
    public void testCreateForme(){
        Cercle test1 = new Cercle(0, 0, 0, Color.BLACK);
        Cercle test2 = new Cercle(10, 10, 10, Color.RED);
        Cercle test3 = new Cercle(-100, -100, 20, Color.ORANGE);

        CercleFactory Factory = new CercleFactory();
        Forme fCreer1 = Factory.createForme(0, 0, Color.BLACK, 0, 0);
        Forme fCreer2 = Factory.createForme(10, 10, Color.RED, 0, 10);
        Forme fCreer3 = Factory.createForme(-100, -100, Color.ORANGE, -100, -80);
        assertTrue(test1.isEqual(fCreer1));
        assertTrue(test2.isEqual(fCreer2));
        assertTrue(test3.isEqual(fCreer3));
    }

}
