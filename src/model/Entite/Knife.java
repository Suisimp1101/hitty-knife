package src.model.Entite;

import src.model.Coord;
import src.model.GameState;
import src.model.Vector;
import src.view.Board;
import src.view.LoadImage;
import src.view.Sounds;

public class Knife extends Unit{
    private int rotationSpeed;
    private int actualRotation;
    private boolean isRotating;
    private final int playerNumber;
    private boolean touched;
    private int originalSpeed;


    public Knife(Vector vect, LoadImage imgChar, int vitesseRota, int vitesseDep , int numplayer){
        super(vect, imgChar, vitesseDep, Unit.straightDeplacement); 
        rotationSpeed = vitesseRota;
        actualRotation = 0;
        isRotating=true;
        playerNumber = numplayer;
        touched = false;
        originalSpeed = vitesseDep;
    }

    public boolean getTouched(){
        return touched;
    }

    public void setTouched(boolean touch){
        touched = touch;
    }

    public int getPlayerNumber(){
        return playerNumber;
    }

    public int getRotationSpeed() {
        return rotationSpeed;
    }

    public void setRotationSpeed(int rotationSpeed) {
        this.rotationSpeed = rotationSpeed;
    }

    public int getActualRotation() {
        return actualRotation;
    }

    public void addRotation() {
        if (isRotating()){
            actualRotation+=rotationSpeed;
            actualRotation = actualRotation%360;
        }
    }

    public void stopRotation(){
        isRotating=false;
        super.deplacementSpeed += 6;
    }

    public void startRotation(){
        isRotating=true;
        super.deplacementSpeed=originalSpeed;
    }

    public void negateRotation(){
        isRotating=!isRotating;
    }

    public boolean isRotating(){
        return isRotating;
    }

    public void destroy(){
        GameState.removeKnife(this);
    }

    public int getCos(int x){
        double a = Math.toRadians(x);
        return (int) Math.round(Math.cos(a)*10000);
    }

    public int getSin(int x){
        double a = Math.toRadians(x);
        return (int) Math.round(Math.sin(a)*10000);
    }

    public void launchKnife(){
        Sounds.playKnifeThrowSound();
        this.stopRotation();
        int x = (int)Math.round( this.getActualPos().getX()+(this.getHitbox().getContenu().getBounds2D().getWidth()/2) );
        int y = (int)Math.round( this.getActualPos().getY() + (this.getHitbox().getContenu().getBounds2D().getHeight()/2) );
        Coord pointe=new Coord(this.getCos(this.actualRotation)+x,this.getSin(this.actualRotation)+y);
        this.vectDeplacement.setOrigine(this.getActualPos().clone());
        this.vectDeplacement.setArrive(pointe.clone());
        vectDeplacement = new Vector(this.getActualPos(), pointe);
    } 

    @Override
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
            hitbox.translate(xVitesse, yVitesse, this.getActualRotation());
            actualPos.translate(xVitesse, yVitesse);
        }

        if (super.objectifAtteint()){
            Vector v =  vectDeplacement.getVecteurInverse();
            this.vectDeplacement = v;
        } else if (actualPos.getX() > Board.tailleEcran.getWidth() || actualPos.getY() > Board.tailleEcran.getHeight() || actualPos.getX() < 0 || actualPos.getY() < 0){
            game.setCombo(0, this.getPlayerNumber());
            if(!(this.getTouched())){
                game.setLives(this.getPlayerNumber(),game.getLives(this.getPlayerNumber())-1);
            }

            this.setTouched(false);

            if(game.getLives(this.getPlayerNumber())>0){
                this.startRotation();
                this.vectDeplacement = game.getGameMode().getOriginsVect()[this.getPlayerNumber()].clone();
                this.updatePos(game);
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
        hitbox.translate(x, y, this.getActualRotation());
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

    public void knifeCollision(GameState game){
        if(game.getCombo()[this.getPlayerNumber()]<3){
            this.startRotation();
            this.vectDeplacement = game.getGameMode().getOriginsVect()[this.getPlayerNumber()].clone();
            this.updatePos(game);
        }
        else{
            this.setTouched(true);
        }
        game.setCombo(game.getCombo()[this.getPlayerNumber()]+1, this.getPlayerNumber());
        game.setScore(game.getCombo()[this.getPlayerNumber()]>3 ? game.getScore()[this.getPlayerNumber()]+2+game.getCombo()[this.getPlayerNumber()]*2 : game.getScore()[this.getPlayerNumber()]+game.getCombo()[this.getPlayerNumber()], this.getPlayerNumber());
        game.setMoney(game.getMoney()[this.getPlayerNumber()]+10, this.getPlayerNumber());
    }
}