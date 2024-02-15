package src.model.Entite;

import src.model.Coord;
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
        actuelRotation = 270;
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

    public int getCos(int x){
        double a = Math.toRadians(x);
        return (int) Math.round(Math.cos(a)*500);
    }

    public int getSin(int x){
        double a = Math.toRadians(x);
        return (int) Math.round(Math.sin(a)*500);
    }

    public void launchKnife(){
        this.stopRotation();
        Coord pointe=new Coord(this.getCos(this.actuelRotation)+this.getActualPos().getX(),this.getSin(this.actuelRotation)+this.getActualPos().getY());
        this.vectDeplacement.setOrigine(this.getActualPos());
        this.vectDeplacement.setArrive(pointe);
        System.out.println(pointe.getX()+" "+pointe.getY());
    } 
}
