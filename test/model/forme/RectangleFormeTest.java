package model.forme;

import java.awt.Color;
import java.lang.Math;
import static org.junit.Assert.*;
import org.junit.Test;


/**
 * Classe de Test pour les rectangles
 * @author Laloux Loic
 */
public class RectangleFormeTest {
    /**
     * Constructeur de la classe de test
     */
    public RectangleFormeTest(){

    }

    /**
     * Méthode qui va tester les différent getter
     */
    @Test
    public void testGetter(){
        RectangleForme rect1 = new RectangleForme(0, 0, 10,10,Color.BLACK );
        RectangleForme rect2 = new RectangleForme(100, 100, 1000,1000,Color.WHITE );
        RectangleForme rect3 = new RectangleForme(50, 100, 500,1000,Color.WHITE );

        assertTrue(rect1.getX()==0);
        assertTrue(rect2.getX()==100);
        assertTrue(rect3.getX()==50);

        assertTrue(rect1.getY()==0);
        assertTrue(rect2.getY()==100);
        assertTrue(rect3.getY()==100);

        assertTrue(rect1.getLongueur()==10);
        assertTrue(rect2.getLongueur()==1000);
        assertTrue(rect3.getLongueur()==500);


        assertTrue(rect1.getLargeur()==10);
        assertTrue(rect2.getLargeur()==1000);
        assertTrue(rect3.getLargeur()==1000);

        assertTrue(rect1.getCenter()[0]==rect1.getLongueur()/2);
        assertTrue(rect1.getCenter()[1]==rect1.getLargeur()/2);
        assertTrue(rect2.getCenter()[0]==rect2.getLongueur()/2);
        assertTrue(rect2.getCenter()[1]==rect2.getLargeur()/2);
        assertTrue(rect3.getCenter()[0]==rect3.getLongueur()/2);
        assertTrue(rect3.getCenter()[1]==rect3.getLargeur()/2);



    }


    /**
     * Méthode qui vérifie les différents setter
     */
    @Test
    public void testSetter(){
        RectangleForme rect1 = new RectangleForme(0, 0, 10,10,Color.BLACK );
        RectangleForme rect2 = new RectangleForme(100, 100, 1000,1000,Color.WHITE );
        RectangleForme rect3 = new RectangleForme(50, 100, 500,1000,Color.WHITE );


        rect1.setX(10);
        rect2.setX(110);
        rect3.setX(60);

        assertTrue(rect1.getX()==10);
        assertTrue(rect2.getX()==110);
        assertTrue(rect3.getX()==60);

        rect1.setY(10);
        rect2.setY(110);
        rect3.setY(110);

        assertTrue(rect1.getY()==10);
        assertTrue(rect2.getY()==110);
        assertTrue(rect3.getY()==110);


        rect1 = new RectangleForme(0, 0, 10,10,Color.BLACK );
        rect2 = new RectangleForme(100, 100, 1000,1000,Color.WHITE );
        rect3 = new RectangleForme(50, 100, 500,1000,Color.WHITE );

        rect1.setOffset(100,100);
        rect2.setOffset(110,110);
        rect3.setOffset(60,110);

        
        assertTrue(rect1.getLongueur()==100);
        assertTrue(rect2.getLongueur()==10);
        assertTrue(rect3.getLongueur()==10);


        assertTrue(rect1.getLargeur()==100);
        assertTrue(rect2.getLargeur()==10);
        assertTrue(rect3.getLargeur()==10);


    }

    /**
     * Méthode qui vérifie la méthode contient
     */
    @Test
    public void testContient(){
        RectangleForme rect1 = new RectangleForme(0, 0, 10,10,Color.BLACK );
        RectangleForme rect2 = new RectangleForme(100, 100, 1000,1000,Color.WHITE );
        RectangleForme rect3 = new RectangleForme(50, 100, 500,1000,Color.WHITE );

        assertTrue(rect1.contient(0, 0));
        assertTrue(rect2.contient(100, 100));
        assertTrue(rect3.contient(50,100));

        
        for(int i=0;i<10;i++){
            for(int j=0;j<10;j++){
                assertTrue(rect1.contient(i, j));
            }
        }

        for(int i=100;i<1100;i++){
            for(int j=100;j<1100;j++){
                assertTrue(rect2.contient(i, j));
            }
        }

        for(int i=500;i<550;i++){
            for(int j=100;j<1100;j++){
                assertTrue(rect3.contient(i, j));
            }
        }


    }

        /**
     * Méthode qui détermine si une autre forme est égale à cette forme
     */
    @Test
    public void testIsEqual(){
        RectangleForme rect1 = new RectangleForme(0, 0, 10,10,Color.BLACK );
        RectangleForme rect2 = new RectangleForme(100, 100, 1000,1000,Color.WHITE );
        RectangleForme rect3 = new RectangleForme(50, 100, 500,1000,Color.WHITE );

        assertTrue(rect1.isEqual(rect1));
        assertTrue(rect2.isEqual(rect2));
        assertTrue(rect3.isEqual(rect3));

        assertFalse(rect1.isEqual(rect3));
        assertFalse(rect1.isEqual(rect2));

        assertFalse(rect2.isEqual(rect3));
        assertFalse(rect2.isEqual(rect1));

        assertFalse(rect3.isEqual(rect1));
        assertFalse(rect3.isEqual(rect2));

    }
}
