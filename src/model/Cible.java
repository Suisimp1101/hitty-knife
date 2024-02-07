package src.model;

import src.view.ChargeImage;

public class Cible {
    private Vecteur vect;
    private ChargeImage imgChar;
    private int pv; //les pv d'une cible, si une cible est plus solide qu'une autre par exemple

    public Vecteur getVect() {
        return vect;
    }

    public ChargeImage getImgChar() {
        return imgChar;
    }

    public void setImgChar(ChargeImage imgChar) {
        this.imgChar = imgChar;
    }

    public int getPv() {
        return pv;
    }

    public void setPv(int pv) {
        this.pv = pv;
    }

    public Cible(Vecteur vect) {
        this.vect = vect;
    }
}
