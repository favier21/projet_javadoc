package model.forme;

import java.awt.Color;
import java.lang.Math;
import static org.junit.Assert.*;
import org.junit.Test;


/**
 * Classe de Test pour les cercle
 * @author Laloux Loic
 */
public class CercleTest {

    /**
     * Constructeur de la classe de test
     */
    public CercleTest(){

    }

    /**
     * Méthode qui va tester les différent getter
     */
    @Test
    public void testGetter(){
        Cercle cercle1 = new Cercle(0, 0, 10,Color.BLACK );
        Cercle cercle2 = new Cercle(100, 100, 1000,Color.WHITE );
        Cercle cercle3 = new Cercle(50, 100, 500,Color.WHITE );

        assertTrue(cercle1.getX()==0);

        assertTrue(cercle2.getX()==100);
        assertTrue(cercle3.getX()==50);

        assertTrue(cercle1.getY()==0);
        assertTrue(cercle2.getY()==100);
        assertTrue(cercle3.getY()==100);

        assertTrue(cercle1.getRayon()==10);
        assertTrue(cercle2.getRayon()==1000);
        assertTrue(cercle3.getRayon()==500);

        assertTrue(cercle1.getCenter()[0]==0);
        assertTrue(cercle1.getCenter()[1]==0);
        assertTrue(cercle2.getCenter()[0]==0);
        assertTrue(cercle2.getCenter()[1]==0);
        assertTrue(cercle3.getCenter()[0]==0);
        assertTrue(cercle3.getCenter()[1]==0);



    }


    /**
     * Méthode qui vérifie les différents setter
     */
    @Test
    public void testSetter(){
        Cercle cercle1 = new Cercle(0, 0, 10,Color.BLACK );
        Cercle cercle2 = new Cercle(100, 100, 1000,Color.WHITE );
        Cercle cercle3 = new Cercle(50, 100, 500,Color.WHITE );

        cercle1.setX(10);
        cercle2.setX(110);
        cercle3.setX(60);

        assertTrue(cercle1.getX()==10);
        assertTrue(cercle2.getX()==110);
        assertTrue(cercle3.getX()==60);

        cercle1.setY(10);
        cercle2.setY(110);
        cercle3.setY(110);

        assertTrue(cercle1.getY()==10);
        assertTrue(cercle2.getY()==110);
        assertTrue(cercle3.getY()==110);

        cercle1 = new Cercle(0, 0, 10,Color.BLACK );
        cercle2 = new Cercle(100, 100, 1000,Color.WHITE );
        cercle3 = new Cercle(50, 100, 500,Color.WHITE );

        cercle1.setOffset(0,15);
        cercle2.setOffset(100,110);
        cercle3.setOffset(50,110);

        assertTrue(cercle1.getRayon()==15); 
        assertTrue(cercle2.getRayon()==10);
        assertTrue(cercle3.getRayon()==10);

    }

    /**
     * Méthode qui vérifie la méthode contient
     */
    @Test
    public void testContient(){
        Cercle cercle1 = new Cercle(0, 0, 10,Color.BLACK );
        Cercle cercle2 = new Cercle(100, 100, 1000,Color.WHITE );
        Cercle cercle3 = new Cercle(50, 100, 500,Color.WHITE );

        for(int j=-10;j<11;j++){
            assertTrue(cercle1.contient(j, 0));
            assertTrue(cercle1.contient(0, j));
        }
        assertFalse(cercle1.contient(10, 10));
        assertFalse(cercle1.contient(-10, -10));
        assertFalse(cercle1.contient(10, -10));
        assertFalse(cercle1.contient(-10, 10));

        for(int j=-899;j<1100;j++){
            assertTrue(cercle2.contient(j, 100));
            assertTrue(cercle2.contient(100, j));
        }

        assertFalse(cercle2.contient(1100, 1100));
        assertFalse(cercle2.contient(-900, -900));
        assertFalse(cercle2.contient(1100, -900));
        assertFalse(cercle2.contient(-900, 1100));


        for(int j=-450;j<550;j++){
            assertTrue(cercle3.contient(j, 100));
        }
        for(int j=-400;j<600;j++){
            assertTrue(cercle3.contient(50, j));
        }

        assertFalse(cercle3.contient(1100, 1100));
        assertFalse(cercle3.contient(-900, -900));
        assertFalse(cercle3.contient(1100, -900));
        assertFalse(cercle3.contient(-900, 1100));
    }


    /**
     * Méthode qui détermine si une autre forme est égale à cette forme
     */
    @Test
    public void testIsEqual(){
        Cercle cercle1 = new Cercle(0, 0, 10,Color.BLACK );
        Cercle cercle2 = new Cercle(100, 100, 1000,Color.WHITE );
        Cercle cercle3 = new Cercle(50, 100, 500,Color.WHITE );

        assertTrue(cercle1.isEqual(cercle1));
        assertTrue(cercle2.isEqual(cercle2));
        assertTrue(cercle3.isEqual(cercle3));

        assertFalse(cercle1.isEqual(cercle3));
        assertFalse(cercle1.isEqual(cercle2));

        assertFalse(cercle2.isEqual(cercle3));
        assertFalse(cercle2.isEqual(cercle1));

        assertFalse(cercle3.isEqual(cercle1));
        assertFalse(cercle3.isEqual(cercle2));

    }

}
