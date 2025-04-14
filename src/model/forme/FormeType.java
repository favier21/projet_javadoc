package model.forme;


import model.forme.factory.*;


/**
 * Enum des différentes type de formes préenregistrés
 */
public enum FormeType {

    // Enumération des types de formes

    /**
     * Variable contenant la classe Cercle ainsi que le nom de celle -ci
     */
    CERCLE("Cercle", Cercle.class, new CercleFactory()),
    
    /**
     * Variable contenant la classe RectangleForme ainsi que le nom de celle-ci
     */
    RECTANGLE("Rectangle", RectangleForme.class, new RectangleFactory());


    /**
     * Nom d'affichage
     */
    private final String displayName;

    /**
     * Classe de la Forme
     */
    private final Class<? extends Forme> formeClass;

    /**
     * Factory utilisé pour la fabriqué
     */
    private final FormeFactory factory;


    /**
     * Constructeur de l'enum
     * @param displayName nom d'affichage
     * @param formeClass Classe de la forme
     * @param factory Factory utilisé pour la fabriquée
     */
    FormeType(String displayName, Class<? extends Forme> formeClass, FormeFactory factory) {
        this.displayName = displayName;
        this.formeClass = formeClass;
        this.factory = factory;
    }

    /**
     * Méthode qui renvoie le nom d'affichage
     * @return le nom d'affichage
     */
    public String getDisplayName() {
        return displayName;
    }

    /**
     * Méthode qui renvoie la classe de la forme
     * @return la classe de la Forme
     */
    public Class<? extends Forme> getFormeClass() {
        return formeClass;
    }

    /**
     * Méthode qui renvoie la Factory utilisé pour fabriquer la forme
     * @return la Factory utilisé pour fabriquer la forme
     */
    public FormeFactory getFactory() {
        return factory;
    }


    /**
     * Méthode qui créer un FormeType a partir du nom donné
     * @param displayName nom donné
     * @return FormeType ayant le même nom d'affichage qu'un des enum préfabriquée ou null sinon
     */
    public static FormeType fromDisplayName(String displayName) {
        for (FormeType type : values()) {
            if (type.displayName.equals(displayName)) {
                return type;
            }
        }
        return null;
    }
}
