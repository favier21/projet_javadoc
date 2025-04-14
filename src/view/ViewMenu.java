package view;

import java.awt.Dimension;

import javax.swing.JButton;
import javax.swing.JPanel;

public class ViewMenu extends JPanel {

    private JButton jeu1;
    private JButton jeu2;

    public ViewMenu() {
        // Initialisation de la vue du menu
        setPreferredSize(new Dimension(400, 300));
        setLayout(null);
        setBackground(java.awt.Color.LIGHT_GRAY);
        
        jeu1 = new JButton("Jeu Aléatoire");
        jeu1.setBounds(50, 50, 200, 50);
        add(jeu1);
        jeu2 = new JButton("Jeu Multi");
        jeu2.setBounds(50, 150, 200, 50);
        add(jeu2);
    }
    public JButton getJeu1() {
        
        return jeu1;
    }
    public JButton getJeu2() {
        return jeu2;
    }
}
