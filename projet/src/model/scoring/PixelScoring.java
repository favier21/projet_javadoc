package model.scoring;

import java.awt.geom.Area;

import model.forme.*;

/**
 * Classe représentant le score vérifiant pixel par pixel
 */
public class PixelScoring implements ScoringStrategy {


    /**
     * Méthode qui donne un score en comparant deux formes pixel par pixel
     * @param forme1 Première Forme a comparer
     * @param forme2 Deuxième Forme a comparer
     * @return un pourcentage de similarité
     */
    @Override
    public double evaluate(Forme forme1, Forme forme2) {
        Area area1 = forme1.getArea();
        
        double poidColeur = 0.5;

        double score = 0;

        for (int x = 0; x < area1.getBounds().width; x++) {
            for (int y = 0; y < area1.getBounds().height; y++) {
                if (forme1.contient(x, y) && forme2.contient(x, y)) {
                    score += 1;
                    if(!forme1.getCouleur().equals(forme2.getCouleur())){
                        score -= 1*poidColeur;
                    }
                }
            }
        }

        return score;
    }

}
