package src.model;
import java.awt.Polygon;
import src.model.Entite.Objet;

public class Hitbox {
    Polygon contenu = new Polygon();
    Coord actuelPos;

    public Hitbox(Objet obj){
        contenu.addPoint(obj.getVect().getOrigine().getX(), obj.getVect().getOrigine().getY());
        contenu.addPoint(obj.getVect().getOrigine().getX()+obj.getImgChar().getSprite().getWidth(), obj.getVect().getOrigine().getY());
        contenu.addPoint(obj.getVect().getOrigine().getX()+obj.getImgChar().getSprite().getWidth(), obj.getVect().getOrigine().getY() + obj.getImgChar().getSprite().getHeight());
        contenu.addPoint(obj.getVect().getOrigine().getX(), obj.getVect().getOrigine().getY() + obj.getImgChar().getSprite().getHeight());
        actuelPos=obj.getVect().getOrigine();
    }

    public Polygon getContenu() {
        return contenu;
    }

    public Coord getActuelPos() {
        return actuelPos;
    }
}
