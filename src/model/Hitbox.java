package src.model;
import java.awt.Point;
import java.awt.Polygon;
import java.util.ArrayList;

import src.model.Entite.Unit;
import src.view.LoadImage;


public class Hitbox {
    Polygon contenu = new Polygon();
    ArrayList<Coord> listPoint = new ArrayList<>();

    public Hitbox(Unit obj){
        // !!!!!!!!!!!!!!!!!!! A MODIFIER REFAIRE LES CONTOURS DE LA HITBOX POUR QUELLE SADAPTE A UNE IMAGE CARRE 
        listPoint.add(new Coord(obj.getVect().getOrigine().getX(), obj.getVect().getOrigine().getY()));
        listPoint.add(new Coord(obj.getVect().getOrigine().getX()+obj.getImgChar().getSprite().getWidth(), obj.getVect().getOrigine().getY()));
        listPoint.add(new Coord(obj.getVect().getOrigine().getX()+obj.getImgChar().getSprite().getWidth(), obj.getVect().getOrigine().getY() + obj.getImgChar().getSprite().getHeight()));
        listPoint.add(new Coord(obj.getVect().getOrigine().getX(), obj.getVect().getOrigine().getY() + obj.getImgChar().getSprite().getHeight()));
        for (Coord p : listPoint){
            contenu.addPoint(p.getX(), p.getY());
        }
    }

    public Polygon getContenu() {
        return contenu;
    }

    public void translate(int x, int y, int angle){
        for (Coord c:listPoint){
            c.setX(c.getX()+x);
            c.setY(c.getY()+y);
        }
        contenu.translate(x, y);
        rotate(angle);
    }

    public void rotate(int angle){
        double angleRadians = Math.toRadians(angle);
        double centerX = 0, centerY = 0;
        for (Coord c : listPoint){
            centerX += c.getX();
            centerY += c.getY();
        }
        centerX /= listPoint.size(); centerY /= listPoint.size();
        ArrayList<Coord> listPointRotated = new ArrayList<>();
        
        for (Coord c : listPoint){
            double translatedX = c.getX() - centerX;
            double translatedY = c.getY() - centerY;
            double rotatedX = translatedX * Math.cos(angleRadians) - translatedY * Math.sin(angleRadians);
            double rotatedY = translatedX * Math.sin(angleRadians) + translatedY * Math.cos(angleRadians);
            rotatedX += centerX;
            rotatedY += centerY;
            listPointRotated.add(new Coord((int)Math.round(rotatedX), (int)Math.round(rotatedY)));
        }

        this.contenu.reset();
        for (Coord c:listPointRotated){
            this.contenu.addPoint(c.getX(), c.getY());
        }
    }
}
