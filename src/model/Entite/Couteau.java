package src.model.Entite;

import src.model.GameState;
import src.model.Vecteur;
import src.view.ChargeImage;

public class Couteau extends Objet{
    private int vitesseRotation;
    private int actuelRotation;
    private boolean isRotating;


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
        actuelRotation+=vitesseRotation;
        actuelRotation = actuelRotation%360;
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
}
