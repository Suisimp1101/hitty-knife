package src.model.Entite;

import src.model.Coord;
import src.model.GameState;
import src.model.Vector;
import src.view.Board;
import src.view.LoadImage;
import src.view.Sounds;

public class Target extends Unit {
    private int pv; //les pv d'une cible, si une cible est plus solide qu'une autre par exemple

    public int getPv() {
        return pv;
    }

    public void setPv(int pv) {
        this.pv = pv;
    }

    public Target(Vector vect, LoadImage imgChar, int vitesseDep, int typeDeplacement) {
        super(vect, imgChar, vitesseDep, typeDeplacement);
    }

    public void destroy(){
        Sounds.playTargetHitSound();
        GameState.removeTarget(this);
    }

    public static Target randomMotionlessTarget() {
        int x = GameState.getRandomNumber(100, (int) Board.tailleEcran.getWidth() - 100);
        int y = GameState.getRandomNumber(100, (int) Board.tailleEcran.getHeight() - 100);
        Coord pos = new Coord(x,y);
        return new Target(new Vector(pos.clone(), pos.clone()), LoadImage.cible, straightDeplacement, curvedDeplacement);
    }
}