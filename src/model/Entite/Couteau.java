package src.model.Entite;

import src.model.Coord;
import src.model.GameState;
import src.model.Vecteur;
import src.view.ChargeImage;

public class Couteau extends Objet{
    private int rotationSpeed;
    private int actualRotation;
    private boolean isRotating;
    private final int playerNumber;
    private boolean touched;


    public Couteau(Vecteur vect, ChargeImage imgChar, int vitesseRota, int vitesseDep , int numplayer){
        super(vect, imgChar, vitesseDep, Objet.straightDeplacement);
        rotationSpeed = vitesseRota;
        actualRotation = 0;
        isRotating=true;
        playerNumber = numplayer;
        touched = false;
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
    }
    public void startRotation(){
        isRotating=true;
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
        this.stopRotation();
        int x = (int)Math.round( this.getActualPos().getX()+(this.getHitbox().getContenu().getBounds2D().getWidth()/2) );
        int y = (int)Math.round( this.getActualPos().getY() + (this.getHitbox().getContenu().getBounds2D().getHeight()/2) );
        Coord pointe=new Coord(this.getCos(this.actualRotation)+x,this.getSin(this.actualRotation)+y);
        this.vectDeplacement.setOrigine(this.getActualPos().clone());
        this.vectDeplacement.setArrive(pointe.clone());
        vectDeplacement = new Vecteur(this.getActualPos(), pointe);
    } 
}