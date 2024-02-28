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
        return (Coord.nextTo(actualPos, vectDeplacement.getArrive(), deplacementSpeed));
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
            hitbox.translate(xVitesse, yVitesse, 0);
            actualPos.translate(xVitesse, yVitesse);
        }

        //System.out.println(actualPos);
        
        if (objectifAtteint()){
            Vector v =  vectDeplacement.getVecteurInverse();
            this.vectDeplacement = v;
        } else if (actualPos.getX() > Board.tailleEcran.getWidth() || actualPos.getY() > Board.tailleEcran.getHeight()){
            destroy();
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
        hitbox.translate(x, y, 0);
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
        hitbox.translate(x, y, 0);
        actualPos.translate(x, y);
    }

    public static boolean collision(Unit c,Unit d,GameState game){
        return(c.getHitbox().getContenu().intersects(d.getHitbox().getContenu().getBounds2D()));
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
