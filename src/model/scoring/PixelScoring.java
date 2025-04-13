package model.scoring;

import java.awt.geom.Area;

import model.forme.Forme;

public class PixelScoring implements ScoringStrategy {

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
