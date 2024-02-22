package src.model;
import java.awt.Polygon;

import src.model.Entite.Unit;
import src.view.LoadImage;


public class Hitbox {
    Polygon contenu = new Polygon();

    public Hitbox(Unit obj){
        contenu.addPoint(obj.getVect().getOrigine().getX(), obj.getVect().getOrigine().getY());
        contenu.addPoint(obj.getVect().getOrigine().getX()+obj.getImgChar().getSprite().getWidth(), obj.getVect().getOrigine().getY());
        contenu.addPoint(obj.getVect().getOrigine().getX()+obj.getImgChar().getSprite().getWidth(), obj.getVect().getOrigine().getY() + obj.getImgChar().getSprite().getHeight());
        contenu.addPoint(obj.getVect().getOrigine().getX(), obj.getVect().getOrigine().getY() + obj.getImgChar().getSprite().getHeight());
    }

    public Polygon getContenu() {
        return contenu;
    }

    public void translate(int x, int y){
        contenu.translate(x, y);
    }
}
