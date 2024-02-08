package src.model;
import java.awt.Polygon;
import src.model.Entite.Objet;


public class Hitbox {
    Polygon contenu = new Polygon();
    Coord actuelPos;
    Objet obj;

    public Hitbox(Objet obj){
        contenu.addPoint(obj.getVect().getOrigine().getX(), obj.getVect().getOrigine().getY());
        contenu.addPoint(obj.getVect().getOrigine().getX()+obj.getImgChar().getSprite().getWidth(), obj.getVect().getOrigine().getY());
        contenu.addPoint(obj.getVect().getOrigine().getX()+obj.getImgChar().getSprite().getWidth(), obj.getVect().getOrigine().getY() + obj.getImgChar().getSprite().getHeight());
        contenu.addPoint(obj.getVect().getOrigine().getX(), obj.getVect().getOrigine().getY() + obj.getImgChar().getSprite().getHeight());
        actuelPos=obj.getVect().getOrigine();
        this.obj=obj;
    }

    public Polygon getContenu() {
        return contenu;
    }

    public Coord getActuelPos() {
        return actuelPos;
    }

    public void deplacementEnVecteur(){
        int x;
        int y;
        float angle = (float)(Math.atan2(obj.getVect().getArrive().getY()-obj.getVect().getOrigine().getY(), obj.getVect().getArrive().getX()-obj.getVect().getOrigine().getX()));
        x=Math.min((int) ((Math.cos(angle))*2), obj.getVect().distance());
        y=Math.min((int) ((Math.sin(angle))*2), obj.getVect().distance());
        contenu.translate(x, y);
        actuelPos.translate(x, y);
    }

}
