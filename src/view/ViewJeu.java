package view;

import model.*;
import util.Observer;

import java.awt.*;
import javax.swing.*;

public class ViewJeu extends JPanel implements Observer {

    public final ModeleJeu modele;

    public ViewJeu(ModeleJeu modele) {
        this.modele = modele;
        modele.addObserver(this);
        setPreferredSize(new Dimension(800, 600));
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        for (Forme f : modele.getFormesShown()) {
            f.draw(g);
        }
    }
    
    @Override
    public void update() {
        repaint();
    }
    

}
