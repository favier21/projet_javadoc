package view;

import model.*;
import util.Observer;

import java.awt.*;
import javax.swing.*;

public class ViewJeu extends JPanel implements Observer {

    private final ModeleJeu modele;
    private final JComboBox<String> selector;
    

    public ViewJeu(ModeleJeu modele) {
        this.modele = modele;
        modele.addObserver(this);

        setPreferredSize(new Dimension(800, 600));
        setLayout(null);

        selector = new JComboBox<>(new String[]{"Cercle", "Rectangle"});
        selector.setBounds(10, 10, 100, 25);
        add(selector);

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
    
    public JComboBox<String> getSelector() {
        return this.selector;
    }

}
