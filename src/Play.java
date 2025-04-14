import model.*;

import javax.swing.*;

import controller.*;
import view.*;
// import util.*;


public class Play{
    public static void main(String[] args) {

        JFrame frame = new JFrame("Game of Memory");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        Orchestrator orchestrator = new Orchestrator(frame);
        frame.pack();
        frame.setVisible(true);

    }
}