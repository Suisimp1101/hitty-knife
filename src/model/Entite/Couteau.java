package src.model.Entite;

import java.util.ArrayList;

import src.model.Vecteur;
import src.view.ChargeImage;

public class Couteau extends Objet{
    public static ArrayList<Couteau> couteauActif = new ArrayList<Couteau>();
    private int vitesseRotation;
    private int actuelRotation;
    private boolean isRotating;


    public Couteau(Vecteur vect, ChargeImage imgChar, int vitesseRota, int vitesseDep){
        super(vect, imgChar, vitesseDep, Objet.deplacementDroit);
        vitesseRotation = vitesseRota;
        actuelRotation = 0;
        isRotating=true;
        couteauActif.add(this);
    }

    public int getVitesseRotation() {
        return vitesseRotation;
    }

    public void setVitesseRotation(int vitesseRotation) {
        this.vitesseRotation = vitesseRotation;
    }

    /*
     * supprime son instance de la liste des couteaux actifs
     */
    public void remove(){
        couteauActif.remove(this);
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
}
