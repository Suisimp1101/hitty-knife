package src.model.Entite;

import src.model.Vecteur;
import src.view.ChargeImage;

public class Cible extends Objet {
    private int pv; //les pv d'une cible, si une cible est plus solide qu'une autre par exemple
    private int dureeDeVie = 10; //provisoire pour les tests, les cibles se détruisent après 10sec

    public int getPv() {
        return pv;
    }

    public void setPv(int pv) {
        this.pv = pv;
    }

    public Cible(Vecteur vect, ChargeImage imgChar, int vitesseDep, int typeDeplacement) {
        super(vect, imgChar, vitesseDep, typeDeplacement);
    }
}
