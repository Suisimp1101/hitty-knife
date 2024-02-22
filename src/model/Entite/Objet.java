package src.model.Entite;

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

        int xParcours = vectDeplacement.getArrive().getX() - actualPos.getX();
        int yParcours = vectDeplacement.getArrive().getY() - actualPos.getY();

        if (Math.abs(xParcours) > Math.abs(yParcours)){
            deplacementEnFonctionDeX(xParcours, yParcours);
        } else if (Math.abs(xParcours) < Math.abs(yParcours)) {
            deplacementEnFonctionDeY(xParcours, yParcours);
        } else {
            int xVitesse = (xParcours > 0 ? vitesseDeplacement : -vitesseDeplacement);
            int yVitesse = (yParcours > 0 ? vitesseDeplacement : -vitesseDeplacement);
            hitbox.getContenu().translate(xVitesse, yVitesse);
            actualPos.translate(xVitesse, yVitesse);
        }

        //System.out.println(actualPos);
        
        if (objectifAtteint()){
            Vecteur v =  vectDeplacement.getVecteurInverse();
            this.vectDeplacement = v;
        } else if (actualPos.getX() > Board.tailleEcran.getWidth() || actualPos.getY() > Board.tailleEcran.getHeight()){
            destroy();
            if (this instanceof Couteau){
                //game.setCombo(0);
            }
        } else if (actualPos.getX() < 0 || actualPos.getY() < 0){
            destroy();
            //game.setCombo(0);
        }
    }

    public void deplacementEnFonctionDeX(int xParcours, int yParcours){
        int x;
        int y;
        if (xParcours==0 && yParcours!=0){
            x = 0;
            y = (yParcours<0 ? -vitesseDeplacement : vitesseDeplacement);
        } else {
            x = (xParcours < 0 ? actualPos.getX()-vitesseDeplacement : actualPos.getX()+vitesseDeplacement);
            y = vectDeplacement.calculY(x);
            x = (x - actualPos.getX());
            y = (y - actualPos.getY());
        }
        hitbox.getContenu().translate(x, y);
        actualPos.translate(x, y);
    }


    
    public void deplacementEnFonctionDeY(int xParcours, int yParcours){
        int x;
        int y;
        if (yParcours==0 && xParcours!=0){
            y = 0;
            x = (xParcours<0 ? -vitesseDeplacement : vitesseDeplacement);
        } else {
            y = (yParcours < 0 ? actualPos.getY()-vitesseDeplacement : actualPos.getY()+vitesseDeplacement);
            x = vectDeplacement.calculX(y);
            x = (x - actualPos.getX());
            y = (y - actualPos.getY());
        }
        hitbox.getContenu().translate(x, y);
        actualPos.translate(x, y);
    }

    public static boolean collision(Couteau c,Cible d,GameState game){
        if(c.getHitbox().getContenu().intersects(d.getHitbox().getContenu().getBounds2D())){
            d.destroy();
            /*if(game.getCombo()<3){
                c.destroy();
            }
            game.setCombo(game.getCombo()+1);
            game.setScore(game.getCombo()>3 ? game.getScore()+2+game.getCombo()*2 : game.getScore()+game.getCombo());
            game.setArgent(game.getArgent()+10);*/
            return true;
        }
        return false;
    }

    public abstract void destroy();
    
}
