package src.model;

import src.model.Entite.AncestorEntity;

import java.util.ArrayList;

public interface Moveable {
    /*default void initBezier(Straight vectDeplacement, int typeDeplacement, int deplacementSpeed) {
        double progression = 0;
        int distanceBetweenOriginEnd = (int) AncestorEntity.euclidianDistance(vectDeplacement.getOrigine(), vectDeplacement.getArrive());
        int numberOfPoints = distanceBetweenOriginEnd / deplacementSpeed;
        ArrayList<Coord> direction = new ArrayList<>();

        int x1 = vectDeplacement.getOrigine().getX();
        int x2 = vectDeplacement.getArrive().getX();
        int y1 = vectDeplacement.getOrigine().getY();
        int y2 = vectDeplacement.getArrive().getY();

        Coord controlPoint = new Coord((x1+x2)/2, (y1+y2)/2);

        if(typeDeplacement == AncestorEntity.lowerCurvedDeplacement) {
            int ax = controlPoint.getX() - x1;
            int ay = controlPoint.getY() - y1;

            controlPoint.setX(controlPoint.getX() - ay);
            controlPoint.setY(controlPoint.getY() + ax);
        } else if (typeDeplacement == AncestorEntity.upperCurvedDeplacement) {
            int ax = controlPoint.getX() - x1;
            int ay = controlPoint.getY() - y1;

            controlPoint.setX(controlPoint.getX() + ay);
            controlPoint.setY(controlPoint.getY() - ax);
        }

        //debugPoint = controlPoint; //debug (affiche un rond indiquant le point de controle (voir deplacementBezier)

        for(int i = 0; i < numberOfPoints; i++) {
            progression = (double) i / (double) numberOfPoints;
            int x = (int) Math.round(Math.pow((1-progression),2) * x1 + 2 * (1-progression) * progression * controlPoint.getX() +
                    Math.pow(progression, 2) * x2);

            int y = (int) Math.round(Math.pow((1-progression),2) * y1 + 2 * (1-progression) * progression * controlPoint.getY() +
                    Math.pow(progression, 2) * y2);

            direction.add(new Coord(x, y));
        }
    }*/

    void initBezier();

    void nextPos();


}
