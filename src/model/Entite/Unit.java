package src.model.Entite;

import src.model.Coord;
import src.model.Hitbox;
import src.model.Vector;
import src.model.GameState;
import src.view.Board;
import src.view.LoadImage;


public abstract class Unit {
    protected Vector vectDeplacement;
    protected LoadImage imgChar;
    protected int deplacementSpeed;
    protected int typeDeplacement;
    protected Hitbox hitbox;
    protected Coord actualPos;
    public static final int straightDeplacement = 0;
    public static final int curvedDeplacement = 1;
    
    public Unit(Vector v, LoadImage img, int vitesse, int typeDeplacement){
        vectDeplacement=v;
        imgChar=img;
        deplacementSpeed=vitesse;
        this.typeDeplacement = typeDeplacement;
        actualPos = vectDeplacement.getOrigine().clone();
        hitbox = new Hitbox(this);
    }

    public Vector getVect() {
        return vectDeplacement;
    }

    public void setVect(Vector vectDeplacement) {
        this.vectDeplacement = vectDeplacement;
    }

    public LoadImage getImgChar() {
        return imgChar;
    }

    public void setImgChar(LoadImage imgChar) {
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
            int xVitesse = (xParcours > 0 ? deplacementSpeed : -deplacementSpeed);
            int yVitesse = (yParcours > 0 ? deplacementSpeed : -deplacementSpeed);
            hitbox.translate(xVitesse, yVitesse, (this instanceof Knife ? ((Knife)this).getActualRotation() : 0 ));
            actualPos.translate(xVitesse, yVitesse);
        }

        //System.out.println(actualPos);
        
        if (objectifAtteint()){
            Vector v =  vectDeplacement.getVecteurInverse();
            this.vectDeplacement = v;
        } else if (actualPos.getX() > Board.tailleEcran.getWidth() || actualPos.getY() > Board.tailleEcran.getHeight()){
            if(this instanceof Knife){
                Knife knife = (Knife) this;
                game.setCombo(0, knife.getPlayerNumber());
                if(!(knife.getTouched())){
                    game.setLives(knife.getPlayerNumber(),game.getLives(knife.getPlayerNumber())-1);
                }
                knife.setTouched(false);
                if(game.getLives(knife.getPlayerNumber())>0){
                    knife.startRotation();
                    knife.vectDeplacement = game.getGameMode().getOriginsVect()[knife.getPlayerNumber()].clone();
                    knife.updatePos(game);
                }
            }
            else{
                destroy();
            }
        } else if (actualPos.getX() < 0 || actualPos.getY() < 0){
            if(this instanceof Knife){
                Knife knife = (Knife)this;
                game.setCombo(0, knife.getPlayerNumber());
                if(!(knife.getTouched())){
                    game.setLives(knife.getPlayerNumber(),game.getLives(knife.getPlayerNumber())-1);
                }
                knife.setTouched(false);
                if(game.getLives(knife.getPlayerNumber())>0){
                    knife.startRotation();
                    knife.vectDeplacement = game.getGameMode().getOriginsVect()[knife.getPlayerNumber()].clone();
                    knife.updatePos(game);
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
        hitbox.translate(x, y, (this instanceof Knife ? ((Knife)this).getActualRotation() : 0 ));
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
        hitbox.translate(x, y, (this instanceof Knife ? ((Knife)this).getActualRotation() : 0 ));
        actualPos.translate(x, y);
    }

    public static boolean collision(Knife c,Target d,GameState game){
        if(c.getHitbox().getContenu().intersects(d.getHitbox().getContenu().getBounds2D())){
            d.destroy();
            if(game.getCombo()[c.getPlayerNumber()]<3){
                c.startRotation();
                c.vectDeplacement = game.getGameMode().getOriginsVect()[c.getPlayerNumber()].clone();
                c.updatePos(game);                
            }
            else{
                c.setTouched(true);
            }
            game.setCombo(game.getCombo()[c.getPlayerNumber()]+1, c.getPlayerNumber());
            game.setScore(game.getCombo()[c.getPlayerNumber()]>3 ? game.getScore()[c.getPlayerNumber()]+2+game.getCombo()[c.getPlayerNumber()]*2 : game.getScore()[c.getPlayerNumber()]+game.getCombo()[c.getPlayerNumber()], c.getPlayerNumber());
            game.setMoney(game.getMoney()[c.getPlayerNumber()]+10, c.getPlayerNumber());
            return true;
        }
        return false;
    }

    public void updatePos(GameState game){
        this.hitbox = new Hitbox(this);
        if (this instanceof Knife){
            Knife c = (Knife) this;
            c.actualPos = game.getGameMode().getOriginsVect()[c.getPlayerNumber()].getOrigine().clone();
        }
    }

    public abstract void destroy();
    
}
