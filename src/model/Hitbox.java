package src.model;
import java.awt.Point;
import java.awt.Polygon;
import java.awt.image.BufferedImage;

import src.model.Entite.Objet;
import src.view.Board;
import src.view.ChargeImage;


public class Hitbox {
    Polygon contenu = new Polygon();

    public Hitbox(Objet obj){
        contenu.addPoint(obj.getVect().getOrigine().getX(), obj.getVect().getOrigine().getY());
        contenu.addPoint(obj.getVect().getOrigine().getX()+obj.getImgChar().getSprite().getWidth(), obj.getVect().getOrigine().getY());
        contenu.addPoint(obj.getVect().getOrigine().getX()+obj.getImgChar().getSprite().getWidth(), obj.getVect().getOrigine().getY() + obj.getImgChar().getSprite().getHeight());
        contenu.addPoint(obj.getVect().getOrigine().getX(), obj.getVect().getOrigine().getY() + obj.getImgChar().getSprite().getHeight());
    }

    public Hitbox(ChargeImage imgChar){
        for (int i=0; i<imgChar.getSprite().getWidth(); i++){

        }
    }

    public Hitbox(){
    }

    public Polygon getContenu() {
        return contenu;
    }
}
