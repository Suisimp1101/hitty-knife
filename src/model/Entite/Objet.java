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
    protected int deplacementSpeed;
    protected int typeDeplacement;
    protected Hitbox hitbox;
    protected Coord actualPos;
    public static final int straightDeplacement = 0;
    public static final int curvedDeplacement = 1;
    
    public Objet(Vecteur v, ChargeImage img, int vitesse, int typeDeplacement){
        vectDeplacement=v;
        imgChar=img;
        deplacementSpeed=vitesse;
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

    public int getDeplacementSpeed() {
        return deplacementSpeed;
    }

    public void setDeplacementSpeed(int deplacementSpeed) {
        this.deplacementSpeed = deplacementSpeed;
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
            if(this instanceof Couteau){
                game.setCombo(0);
                Couteau knife = (Couteau) this;
                if(!(knife.getTouched())){
                    game.setLives(knife.getPlayerNumber(),game.getLives(knife.getPlayerNumber())-1);
                }
                knife.setTouched(false);
                System.out.println(game.getVecteurSpawn1().clone());
                if(game.getLives(knife.getPlayerNumber())>0){
                    knife.startRotation();
                    knife.vectDeplacement = game.getVecteurSpawn1().clone();
                }
            }
            else{
                destroy();
            }
        } else if (actualPos.getX() < 0 || actualPos.getY() < 0){
            if(this instanceof Couteau){
                Couteau knife = (Couteau)this;
                game.setCombo(0);
                if(!(knife.getTouched())){
                    game.setLives(knife.getPlayerNumber(),game.getLives(knife.getPlayerNumber())-1);
                }
                knife.setTouched(false);
                if(game.getLives(knife.getPlayerNumber())>0){
                    knife.startRotation();
                    knife.vectDeplacement = game.getVecteurSpawn1().clone();
                }
            }
            else{
                destroy();
            }
        }
    }

    public void deplacementEnFonctionDeX(int xParcours, int yParcours){
        int x;
        int y;
        if (xParcours==0 && yParcours!=0){
            x = 0;
            y = (yParcours<0 ? -deplacementSpeed : deplacementSpeed);
        } else {
            x = (xParcours < 0 ? actualPos.getX()-deplacementSpeed : actualPos.getX()+deplacementSpeed);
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
            x = (xParcours<0 ? -deplacementSpeed : deplacementSpeed);
        } else {
            y = (yParcours < 0 ? actualPos.getY()-deplacementSpeed : actualPos.getY()+deplacementSpeed);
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
            if(game.getCombo()<3){
                c.startRotation();
                c.actualPos = game.getVecteurSpawn1().getOrigine().clone();
                c.vectDeplacement = game.getVecteurSpawn1().clone();
            }
            else{
                c.setTouched(true);
            }
            game.setCombo(game.getCombo()+1);
            game.setScore(game.getCombo()>3 ? game.getScore()+2+game.getCombo()*2 : game.getScore()+game.getCombo());
            game.setMoney(game.getMoney()+10);
            return true;
        }
        return false;
    }

    public abstract void destroy();
    
}
