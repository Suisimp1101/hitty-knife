package src.model.Entite;

import src.model.GameState;
import src.model.Vecteur;
import src.view.ChargeImage;

public class Cible extends Objet {
    private int pv; //les pv d'une cible, si une cible est plus solide qu'une autre par exemple

    public int getPv() {
        return pv;
    }

    public void setPv(int pv) {
        this.pv = pv;
    }

    public Cible(Vecteur vect, ChargeImage imgChar, int vitesseDep, int typeDeplacement) {
        super(vect, imgChar, vitesseDep, typeDeplacement);
    }

    public void destroy(){
        GameState.removeTarget(this);
    }
}
