package src.model.Entite;

import src.model.Coord;
import src.model.GameState;
import src.model.Vector;
import src.view.Board;
import src.view.LoadImage;
import src.view.Sounds;

public class Target extends Unit {
    private int pv; //les pv d'une cible, si une cible est plus solide qu'une autre par exemple
    private int basePv;
    public int getPv() {
        return pv;
    }

    public void setPv(int pv) {
        this.pv = pv;
    }

    public Target(Vector vect, LoadImage imgChar, int vitesseDep, int typeDeplacement, int pv, int player) {
        super(vect, imgChar, vitesseDep, typeDeplacement, player);
        this.pv = pv;
        this.basePv = pv;
    }

    public static Target initialiseTarget(int numplayer, Vector vect) {
        Target newTarget;
        switch(numplayer) {
            case 1 :
                newTarget = blueTarget.clone();
                newTarget.setVect(vect.clone());
                return newTarget;
            default :
                newTarget = defaultTarget.clone();
                newTarget.setVect(vect.clone());
                return newTarget;
        }
    }

    public static int selectTargetTwoPlayer() {
        int player1 = 0;
        int player2 = 0;
        for(Target t : GameState.getCiblesActives()) {
            if(t.getPlayerNumber() == 0) {
                player1++;
            } else {
                player2++;
            }
        }
        if (player1 > player2) {
            return 1;
        } else {
            return 0;
        }
    }

    public void destroy(){
        pv--;
        if(this.pv==0){
            Sounds.playTargetDestroyedSound();
            GameState.removeTarget(this);
        }
        else{
            Sounds.playTargetHitSound();
        }
    }

    public void targetCollision(){
        this.destroy();
    }

    public Target clone(){
        return new Target (this.vectDeplacement.clone(), this.imgChar, this.deplacementSpeed, this.typeDeplacement, this.basePv, getPlayerNumber());
    }

    public static Target randomMotionlessTarget() {
        int x = GameState.getRandomNumber(100, (int) Board.tailleEcran.getWidth() - 100);
        int y = GameState.getRandomNumber(100, (int) Board.tailleEcran.getHeight() - 100);
        Coord pos = new Coord(x,y);
        return new Target(new Vector(pos.clone(), pos.clone()), LoadImage.cible, 1, straightDeplacement,1, 0);
    }

    public static void spawnTarget(int x1 , int x2 , int y1 , int y2 ,GameState game){
        int x = GameState.getRandomNumber(x1,x2);
        int y = GameState.getRandomNumber(y1,y2);
        int xbis = GameState.getRandomNumber(x1,x2);
        int ybis = GameState.getRandomNumber(y1,y2);
        Coord pos1 = new Coord(x,y);
        Coord pos2 = new Coord(xbis,ybis);
        //game.addTargets(new Target(new Vector(pos1.clone(), pos2.clone()), LoadImage.cible, 1, straightDeplacement,1, 0));
        switch(game.getGameMode().getNbKnife()) {
            default :
                game.addTargets(initialiseTarget(0, new Vector(pos1.clone(), pos2.clone())));
                break;

            case 2 :
                game.addTargets(initialiseTarget(selectTargetTwoPlayer(), new Vector(pos1.clone(), pos2.clone())));
        }
    }

    public static void newTargets(GameState game){
        if(game.getLevel()%3!=0){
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
        else{
            //Changer par le boss
            game.addTargets(Boss1.clone());
        }
    }

    public static Target defaultTarget = new Target(new Vector(new Coord(0,0), new Coord(0,0)), LoadImage.cible, 1, straightDeplacement, 1, 0);
    public static Target blueTarget = new Target(new Vector(new Coord(0,0), new Coord(0,0)), LoadImage.erreur, 1, straightDeplacement, 1, 1); //cible pour le second joueur
    public static Target Boss1 = new Target(new Vector(new Coord(200, 200), new Coord(1300, 400)),LoadImage.imgBOSS1,8,Unit.upperCurvedDeplacement , 3, -1);
//  public static Target Boss2 = new Target(null,LoadImage.imgBOSS1,3,Unit.curvedDeplacement);
//  public static Target Boss3 = new Target(null,LoadImage.imgBOSS1,2,Unit.curvedDeplacement);
}