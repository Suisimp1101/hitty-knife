package src.model.Entite;

import java.awt.Rectangle;

import src.model.Coord;
import src.model.Hitbox;
import src.model.Vecteur;
import src.model.GameState;
import src.view.Board;
import src.view.ChargeImage;


public abstract class Objet {
    protected Vecteur vectDeplacement;
    protected ChargeImage imgChar;
    protected int vitesseDeplacement;
    protected int typeDeplacement;
    protected Hitbox hitbox;
    protected Coord actualPos;
    public static final int deplacementDroit = 0;
    public static final int deplacementCourbe = 1;
    
    public Objet(Vecteur v, ChargeImage img, int vitesse, int typeDeplacement){
        vectDeplacement=v;
        imgChar=img;
        vitesseDeplacement=vitesse;
        this.typeDeplacement = typeDeplacement;
        actualPos = vectDeplacement.getOrigine().clone();
        hitbox = new Hitbox(this);
    }

    public Vecteur getVect() {
        return vectDeplacement;
    }

    public void setVect(Vecteur vectDeplacement) {
        this.vectDeplacement = vectDeplacement;
    }

    public ChargeImage getImgChar() {
        return imgChar;
    }

    public void setImgChar(ChargeImage imgChar) {
        this.imgChar = imgChar;
    }

    public int getVitesseDeplacement() {
        return vitesseDeplacement;
    }

    public void setVitesseDeplacement(int vitesseDeplacement) {
        this.vitesseDeplacement = vitesseDeplacement;
    }

    public int getTypeDeplacement() {
        return typeDeplacement;
    }

    public void setTypeDeplacement(int typeDeplacement) {
        this.typeDeplacement = typeDeplacement;
    }

    public Hitbox getHitbox() {
        return hitbox;
    }

    public void setHitbox(Hitbox hitbox) {
        this.hitbox = hitbox;
    }

    public Coord getActualPos(){
        return actualPos;
    }

    public void setActualPos(Coord coord){
        actualPos = coord;
    }

    public boolean objectifAtteint(){
        return (Coord.egale(actualPos, vectDeplacement.getArrive()));
    }
    
    public void deplacementEnVecteur(GameState game){
        if (vectDeplacement == null){
            return;
        }

        int x = vectDeplacement.getArrive().getX() - actualPos.getX();
        int y = vectDeplacement.getArrive().getY() - actualPos.getY();

        if (Math.abs(x) > Math.abs(y))
            deplacementEnFonctionDeX();
        else 
            deplacementEnFonctionDeY();

        
        if (objectifAtteint()){
            Vecteur v =  vectDeplacement.getVecteurInverse();
            this.vectDeplacement = v;
        } else if (actualPos.getX() > Board.tailleEcran.getWidth() || actualPos.getY() > Board.tailleEcran.getHeight()){
            destroy();
            game.setCombo(0);
        } else if (actualPos.getX() < 0 || actualPos.getY() < 0){
            destroy();
            game.setCombo(0);
        }
    }

    public void deplacementEnFonctionDeX(){
        int x;
        int y;
        if (actualPos.getX() == vectDeplacement.getArrive().getX() && actualPos.getY() != vectDeplacement.getArrive().getY()){
            x = 0;
            y = (vectDeplacement.getArrive().getY() < actualPos.getY() ? -vitesseDeplacement : vitesseDeplacement);
        } else {
            x = (vectDeplacement.getArrive().getX() < actualPos.getX() ? actualPos.getX() - 1 : actualPos.getX() + 1);
            y = vectDeplacement.calculY(x);
            x = (x - actualPos.getX())*vitesseDeplacement;
            y = (y - actualPos.getY())*vitesseDeplacement;
        }
        hitbox.getContenu().translate(x, y);
        actualPos.translate(x, y);
    }

    public void deplacementEnFonctionDeY(){
        int x;
        int y;
        if (actualPos.getY() == vectDeplacement.getArrive().getY() && actualPos.getX() != vectDeplacement.getArrive().getX()){
            y = 0;
            x = (vectDeplacement.getArrive().getX() < actualPos.getX() ? -vitesseDeplacement : vitesseDeplacement);
        } else {
            y = (vectDeplacement.getArrive().getY() < actualPos.getY() ? actualPos.getY() - 1 : actualPos.getY() + 1);
            x = vectDeplacement.calculX(y);
            y = (y - actualPos.getY())*vitesseDeplacement;
            x = (x - actualPos.getX())*vitesseDeplacement;
        }
        hitbox.getContenu().translate(x, y);
        actualPos.translate(x, y);
    }

    public static boolean collision(Couteau c,Cible d,GameState game){
        if(c.getHitbox().getContenu().intersects(new Rectangle(d.getVect().getOrigine().getX(), d.getVect().getOrigine().getY(),d.getImgChar().getSprite().getWidth(),d.getImgChar().getSprite().getHeight()))){
            d.destroy();
            if(game.getCombo()<3){
                c.destroy();
            }
            game.setCombo(game.getCombo()+1);
            game.setScore(game.getCombo()>3 ? game.getScore()+2+game.getCombo()*2 : game.getScore()+game.getCombo());
            game.setArgent(game.getArgent()+10);
            return true;
        }
        return false;
    }

    public abstract void destroy();
    
}
