package model.forme;


import model.forme.factory.CercleFactory;
import model.forme.factory.FormeFactory;
import model.forme.factory.RectangleFactory;

public enum FormeType {

    // Enumération des types de formes

    CERCLE("Cercle", Cercle.class, new CercleFactory()),
    RECTANGLE("Rectangle", RectangleForme.class, new RectangleFactory());


    private final String displayName;
    private final Class<? extends Forme> formeClass;
    private final FormeFactory factory;


    FormeType(String displayName, Class<? extends Forme> formeClass, FormeFactory factory) {
        this.displayName = displayName;
        this.formeClass = formeClass;
        this.factory = factory;
    }

    public String getDisplayName() {
        return displayName;
    }

    public Class<? extends Forme> getFormeClass() {
        return formeClass;
    }

    public FormeFactory getFactory() {
        return factory;
    }


    public static FormeType fromDisplayName(String displayName) {
        for (FormeType type : values()) {
            if (type.displayName.equals(displayName)) {
                return type;
            }
        }
        return null;
    }
}
