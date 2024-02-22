package src.model.Entite;

import src.model.Coord;
import src.model.GameState;
import src.model.Vecteur;
import src.view.Board;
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

    public static Cible randomMotionlessTarget() {
        int x = GameState.getRandomNumber(100, (int) Board.tailleEcran.getWidth() - 100);
        int y = GameState.getRandomNumber(100, (int) Board.tailleEcran.getHeight() - 100);
        Coord pos = new Coord(x,y);
        return new Cible(new Vecteur(pos.clone(), pos.clone()), ChargeImage.cible, straightDeplacement, deplacementCourbe);
    }
}
