package src.model.Entite;

import java.util.ArrayList;

import src.model.Vecteur;
import src.view.ChargeImage;

public class Couteau extends Objet{
    public static ArrayList<Couteau> couteauActif = new ArrayList<Couteau>();
    private int vitesseRotation;


    public Couteau(Vecteur vect, ChargeImage imgChar, int vitesseRota, int vitesseDep){
        super(vect, imgChar, vitesseDep, Objet.deplacementDroit);
        vitesseRotation = vitesseRota;
        couteauActif.add(this);
    }

    public int getVitesseRotation() {
        return vitesseRotation;
    }

    public void setVitesseRotation(int vitesseRotation) {
        this.vitesseRotation = vitesseRotation;
    }

    public void rotation(){
        /*
         * a faire
         */
    }

    /*
     * supprime son instance de la liste des couteaux actifs
     */
    public void remove(){
        couteauActif.remove(this);
    }
}
