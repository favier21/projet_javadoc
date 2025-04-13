package model.scoring;

import java.awt.geom.Area;

import model.forme.Forme;

public class BasicAreaScoring implements ScoringStrategy {

    @Override
    public double evaluate(Forme forme1, Forme forme2) {
        Area area1 = forme1.getArea();
        Area area2 = forme2.getArea();
        Area intersection = new Area(area1);
        intersection.intersect(area2);
        double score = (2*tailleAire(intersection)/ (tailleAire(area1) + tailleAire(area2))) * 100;
        
        double poidColeur = 0.5;

        if(!forme1.getCouleur().equals(forme2.getCouleur())){
            score -= score * poidColeur;
        }
        return score;
    }
    public double tailleAire(Area area1){
        return area1.getBounds().getWidth() * area1.getBounds().getHeight();
    }

    
}
