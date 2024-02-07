package src.model;

import java.util.ArrayList;

import src.view.ChargeImage;

public class Couteau {
    public static ArrayList<Couteau> couteauActif = new ArrayList<Couteau>();
    private Vecteur vect;
    private ChargeImage imgChar;
    private int vitesseRotation;


    public Couteau(Vecteur vect, ChargeImage imgChar, int vitesse){
        this.vect = vect;
        this.imgChar = imgChar;
        vitesseRotation = vitesse;
        couteauActif.add(this);
    }


    public void addRotation(){
        if (vect.getDirection() < 360)
            vect.addDirection(3);
        else
            vect.setDirection(0);
    }


    public Vecteur getVect() {
        return vect;
    }


    public int getVitesseRotation() {
        return vitesseRotation;
    }


    public void setVitesseRotation(int vitesseRotation) {
        this.vitesseRotation = vitesseRotation;
    }


    public int getActuelRotation() {
        return vect.getDirection();
    }


    public void setVect(Vecteur vect) {
        this.vect = vect;
    }


    public ChargeImage getImgChar() {
        return imgChar;
    }


    public void setImgChar(ChargeImage imgChar) {
        this.imgChar = imgChar;
    }


    /*
     * supprime son instance de la liste des couteaux actifs
     */
    public void remove(){
        couteauActif.remove(this);
    }
}
