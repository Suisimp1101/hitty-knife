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
        actuelPos=obj.getVect().getOrigine().clone();
        this.obj=obj;
    }

    public Polygon getContenu() {
        return contenu;
    }

    public Coord getActuelPos() {
        return actuelPos;
    }

    public boolean objectifAtteint(){
        return (Coord.egale(actuelPos, obj.getVect().getArrive()));
    }

    public void deplacementEnVecteur(){
        int x;
        int y;
        if (obj.getVect().getArrive().getX() < actuelPos.getX()){
            x = actuelPos.getX() - 1;
        } else {
            x = actuelPos.getX() + 1;
        }
        y = obj.getVect().calculY(x);
        x = x - actuelPos.getX();
        y = y - actuelPos.getY();
        x *= obj.getVitesseDeplacement();
        y *= obj.getVitesseDeplacement();
        contenu.translate(x, y);
        actuelPos.translate(x, y);
        if (objectifAtteint()){
            obj.setVect(obj.getVect().getVecteurInverse());
            System.out.println(obj.getVect());
        }
    }

}
