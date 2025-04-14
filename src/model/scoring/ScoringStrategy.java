package model.scoring;

import model.forme.*;

/**
 * Interface du pattern Strategy pour le scoring
 */
public interface ScoringStrategy {

    /**
     * Variable static de la stratégie Aire
     */
    public static final BasicAreaScoring AREA_SCORING = new BasicAreaScoring();
    
    /**
     * Variable static de la stratégie Pixel
     */
    public static final PixelScoring PIXELS_SCORING = new PixelScoring();
    /**
     * Calcule le score d'une forme en fonction de la stratégie de scoring
     * @param forme1 La première forme à évaluer
     * @param forme2 la deuxième forme à évaluer
     * @return Le score de la forme
     */
    public double evaluate(Forme forme1, Forme forme2);

}