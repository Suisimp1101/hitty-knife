package src.model.Entite;

import src.model.Coord;
import src.model.GameState;
import src.model.Vecteur;
import src.view.ChargeImage;

public class Couteau extends Objet{
    private int vitesseRotation;
    private int actuelRotation;
    private boolean isRotating;
    public int numberKnife;

    public Couteau(Vecteur vect, ChargeImage imgChar, int vitesseRota, int vitesseDep){
        super(vect, imgChar, vitesseDep, Objet.deplacementDroit);
        vitesseRotation = vitesseRota;
        actuelRotation = 0;
        isRotating=true;
    }

    public int getVitesseRotation() {
        return vitesseRotation;
    }

    public void setVitesseRotation(int vitesseRotation) {
        this.vitesseRotation = vitesseRotation;
    }

    public int getActuelRotation() {
        return actuelRotation;
    }

    public void addRotation() {
        if (isRotating()){
            actuelRotation+=vitesseRotation;
            actuelRotation = actuelRotation%360;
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
        Coord pointe=new Coord(this.getCos(this.actuelRotation)+x,this.getSin(this.actuelRotation)+y);
        this.vectDeplacement.setOrigine(this.getActualPos().clone());
        this.vectDeplacement.setArrive(pointe.clone());
        vectDeplacement = new Vecteur(this.getActualPos(), pointe);
    } 
}
