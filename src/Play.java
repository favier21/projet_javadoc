import model.*;
import model.forme.Forme;
import model.forme.RectangleForme;
import model.forme.factory.RectangleFactory;

import java.awt.Color;

import javax.swing.*;

import controller.*;
import view.*;
// import util.*;


public class Play{
    public static void main(String[] args) {

        RectangleForme test1 = new RectangleForme(0, 0, 100, 100, Color.RED);
        RectangleForme testf1 =(RectangleForme) new RectangleFactory().createForme(100, 100, Color.RED, 0, 0);

        System.out.println(testf1.getLargeur() + " " + testf1.getLongueur());
        System.out.println(test1.getLargeur() + " " + test1.getLongueur());
        System.out.println(test1.isEqual(testf1));

        JFrame frame = new JFrame("Game of Memory");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        Orchestrator orchestrator = new Orchestrator(frame);
        frame.pack();
        frame.setVisible(true);

    }
}