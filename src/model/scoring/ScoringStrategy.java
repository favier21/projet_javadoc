package model.scoring;

import model.forme.Forme;

public interface ScoringStrategy {
    public static final BasicAreaScoring AREA_SCORING = new BasicAreaScoring();
    public static final PixelScoring PIXELS_SCORING = new PixelScoring();
    /**
     * Calcule le score d'une forme en fonction de la stratégie de scoring
     * @param forme La forme à évaluer
     * @return Le score de la forme
     */
    public double evaluate(Forme forme1, Forme forme2);

}