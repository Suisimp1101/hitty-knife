package src.model.Entite;

import src.model.GameState;
import src.model.Vector;
import src.view.LoadImage;

public class Boss extends Target{

    private int pv; //points de vie du boss 

    public Boss(Vector vect, LoadImage imgChar, int vitesseDep, int typeDeplacement){
        super(vect, imgChar, vitesseDep, typeDeplacement);
    }

    

    @Override
    public void destroy(){
        GameState.removeTarget(this);
    }

}
