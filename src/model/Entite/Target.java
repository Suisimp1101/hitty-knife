package src.model.Entite;

import src.model.Coord;
import src.model.GameState;
import src.model.Vector;
import src.view.Board;
import src.view.LoadImage;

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
        GameState.removeTarget(this);
    }

    public void targetCollision(){
        this.destroy();
    }

    public static Target randomMotionlessTarget() {
        int x = GameState.getRandomNumber(100, (int) Board.tailleEcran.getWidth() - 100);
        int y = GameState.getRandomNumber(100, (int) Board.tailleEcran.getHeight() - 100);
        Coord pos = new Coord(x,y);
        return new Target(new Vector(pos.clone(), pos.clone()), LoadImage.cible, 1, curvedDeplacement);
    }

    public static void spawnTarget(int x1 , int x2 , int y1 , int y2 ,GameState game){
        int x = GameState.getRandomNumber(x1,x2);
        int y = GameState.getRandomNumber(y1,y2);
        int xbis = GameState.getRandomNumber(x1,x2);
        int ybis = GameState.getRandomNumber(y1,y2);
        Coord pos1 = new Coord(x,y);
        Coord pos2 = new Coord(xbis,ybis);
        game.addTargets(new Target(new Vector(pos1.clone(), pos2.clone()), LoadImage.cible, 1, curvedDeplacement));
    }

    public static void newTargets(GameState game){
        if(game.getLevel()%3==1 || game.getLevel()%3==2){
            for(int i = 0 ; i<3 ; i++){
                spawnTarget(100+i*((int) Board.tailleEcran.getWidth()/3),(i+1)*((int) Board.tailleEcran.getWidth()/3) - 100,100, (int) Board.tailleEcran.getHeight()/2-100,game);
            }
            if(game.getLevel()%3==2){
                for(int i = 0 ; i<3 ; i++){
                    if(i!=1){
                        spawnTarget(100+i*((int) Board.tailleEcran.getWidth()/3), (i+1)*((int) Board.tailleEcran.getWidth()/3) - 100,(int) Board.tailleEcran.getHeight()/2 +100, (int) Board.tailleEcran.getHeight() -100,game);
                    }
                }
            }
        }
        if(game.getLevel()%3==0){
            //Changer par le boss
            spawnTarget((int) Board.tailleEcran.getWidth()/2,(int) Board.tailleEcran.getWidth()/5,(int) Board.tailleEcran.getWidth()/2,(int) Board.tailleEcran.getWidth()/5,game);
        }
    }
}