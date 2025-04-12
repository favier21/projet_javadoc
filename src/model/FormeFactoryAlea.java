package model;

import java.util.*;

public class FormeFactoryAlea implements FormeFactory {

    private final ArrayList<FormeFactory> factories;
    private final Random random = new Random();

    public FormeFactoryAlea(ArrayList<FormeFactory> factories) {
        this.factories = factories;
    }


    @Override
    public Forme createForme() {
        int index = random.nextInt(factories.size());
        return factories.get(index).createForme();
    }
    
}
