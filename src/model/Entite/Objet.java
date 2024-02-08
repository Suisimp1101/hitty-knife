package src.model.Entite;

import src.model.Hitbox;
import src.model.Vecteur;
import src.view.ChargeImage;


public class Objet {
    protected Vecteur vect;
    protected ChargeImage imgChar;
    protected int vitesseDeplacement;
    protected int typeDeplacement;
    protected Hitbox hitbox;
    public static final int deplacementDroit = 0;
    public static final int deplacementCourbe = 1;
    
    public Objet(Vecteur v, ChargeImage img, int vitesse, int typeDeplacement){
        vect=v;
        imgChar=img;
        vitesseDeplacement=vitesse;
        this.typeDeplacement = typeDeplacement;
        hitbox = new Hitbox(this);
    }

    public Vecteur getVect() {
        return vect;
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

    public int getVitesseDeplacement() {
        return vitesseDeplacement;
    }

    public void setVitesseDeplacement(int vitesseDeplacement) {
        this.vitesseDeplacement = vitesseDeplacement;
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
    
    
}
