package src.model.Entite;

import src.model.Coord;
import src.model.GameMode;
import src.model.GameState;
import src.model.Vector;
import src.view.Board;
import src.view.LoadImage;
import src.view.Sounds;
import java.util.Timer;
import java.util.TimerTask;

public class Target extends Unit {
    private int pv; //les pv d'une cible, si une cible est plus solide qu'une autre par exemple
    private int basePv;
    public int getPv() {
        return pv;
    }

    public void setPv(int pv) {
        this.pv = pv;
    }

    public Target(Vector vect, LoadImage imgChar, int vitesseDep, int typeDeplacement, int pv, int player, GameState game) {
        super(vect, imgChar, vitesseDep, typeDeplacement, player, game);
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
            case -1 :
                newTarget = goldTarget.clone();
                newTarget.setVect(vect.clone());
                return newTarget;
            default :
                newTarget = defaultTarget.clone();
                newTarget.setVect(vect.clone());
                return newTarget;
        }
    }

    public static void initialiseGoldenTarget(GameState game) {
        int x1 = (int) Board.tailleEcran.getWidth()/3;
        int x2 = (2*(int) Board.tailleEcran.getWidth()/3)-200;
        int y1 = 50;
        int y2 = (int) Board.tailleEcran.getHeight()/2-300;
        new Timer().schedule(new TimerTask() {
            public void run() {
                if (GameState.getCiblesActives().size() < 3) {
                    int x = GameState.getRandomNumber(x1, x2);
                    int y = GameState.getRandomNumber(y1, y2);
                    int xbis = GameState.getRandomNumber(x1, x2);
                    int ybis = GameState.getRandomNumber(y1, y2);
                    Coord pos1 = new Coord(x, y);
                    Coord pos2 = new Coord(xbis, ybis);
                    Target goldenTarget = initialiseTarget(-1, new Vector(pos1.clone(), pos2.clone()));
                    goldenTarget.setGameState(game);
                    game.addTargets(goldenTarget);
                }
            }
        }, GameState.getRandomNumber(3000, 7000));
    }

    public static int selectTargetTwoPlayer() {
        int player1 = 0;
        int player2 = 0;
        int golden = 0;
        for(Target t : GameState.getCiblesActives()) {
            if(t.getPlayerNumber() == 0) {
                player1++;
            } else if(t.getPlayerNumber() == 1){
                player2++;
            } else if(t.getPlayerNumber() == -1){
                golden++;
            }
        }
        if (player1 > player2 || GameState.getCiblesActives().isEmpty() || (player1 == player2 && player1 == 0)) {
            return 1;
        } if (player1 < player2) {
            return 0;
        } else {
            return -1;
        }
    }

    public void destroy(){
        pv--;
        if(this.pv==0){
            Sounds.playTargetDestroyedSound();
            Board.toDestroy = this;
            GameState.removeTarget(this);
            if(this.getPlayerNumber() == -1 && game.getGameMode()!= GameMode.COOP) {
                initialiseGoldenTarget(super.game);
            }
        }
        else{
            Sounds.playTargetHitSound();
        }
    }

    public void targetCollision(){
        this.destroy();
    }

    public Target clone(){
        return new Target (this.vectDeplacement.clone(), this.imgChar, this.deplacementSpeed, this.typeDeplacement, this.basePv, getPlayerNumber(), super.game);
    }

    public static void spawnTarget(int x1 , int x2 , int y1 , int y2 ,GameState game){
        int x = GameState.getRandomNumber(x1,x2);
        int y = GameState.getRandomNumber(y1,y2);
        int xbis = GameState.getRandomNumber(x1,x2);
        int ybis = GameState.getRandomNumber(y1,y2);
        Coord pos1 = new Coord(x,y);
        Coord pos2 = new Coord(xbis,ybis);
        //game.addTargets(new Target(new Vector(pos1.clone(), pos2.clone()), LoadImage.cible, 1, straightDeplacement,1, 0));
        Target newTarget;
        switch(game.getGameMode()) {
            case VERSUS :
                newTarget = initialiseTarget(selectTargetTwoPlayer(), new Vector(pos1.clone(), pos2.clone()));
                newTarget.setGameState(game);
                game.addTargets(newTarget);
                break;
            case SOLO :
                newTarget = initialiseTarget(0, new Vector(pos1.clone(), pos2.clone()));
                newTarget.setGameState(game);
                game.addTargets(newTarget);
                break;
            case COOP :
                newTarget = initialiseTarget(-1, new Vector(pos1.clone(), pos2.clone()));
                newTarget.setGameState(game);
                game.addTargets(newTarget);
                break;
                //Rajouter le mode FOLLOW
        }
    }

    public static void newTargets(GameState game){
        switch(game.getGameMode()){
            case SOLO :
                if(game.getCiblesActives().isEmpty()){
                    game.setLevel(game.getLevel()+1);
                    if(game.getLevel()%3!=0){
                        if(game.getLevel()%3==1){
                            game.setLives(0,3);
                        }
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
                        Target boss = Boss1.clone();
                        boss.setGameState(game);
                        game.addTargets(boss);
                    }
                }
                break;
            case VERSUS :
                if(game.getCiblesActives().size()<3){
                    switch(selectTargetTwoPlayer()){
                        case 0 : spawnTarget(100,(int) Board.tailleEcran.getWidth()/3 - 100,50, (int) Board.tailleEcran.getHeight()/2-300,game);break;
                        case 1 : spawnTarget((2*(int) Board.tailleEcran.getWidth())/3 - 100,(int) Board.tailleEcran.getWidth() - 100,50, (int) Board.tailleEcran.getHeight()/2-300,game);break;
                        case -1 : /*spawnTarget((int) Board.tailleEcran.getWidth()/3,(2*(int) Board.tailleEcran.getWidth()/3)-200,50, (int) Board.tailleEcran.getHeight()/2-300,game);*/
                            //initialiseGoldenTarget(game);
                            break;
                    }
                }
                break;
            case COOP :
                if(game.getCiblesActives().size()<1){
                    spawnTarget(100,(int) Board.tailleEcran.getWidth() - 100,50, (int) Board.tailleEcran.getHeight()/2-300,game);
                }
                break;
                //Rajouter mode FOLLOW
        }
    }

    public static Target defaultTarget = new Target(new Vector(new Coord((int)Board.tailleEcran.getWidth(),0), new Coord(0,0)), LoadImage.cible, 1, straightDeplacement, 1, 0, null);
    public static Target blueTarget = new Target(new Vector(new Coord((int)Board.tailleEcran.getWidth(),0), new Coord(0,0)), LoadImage.blueTarget, 1, straightDeplacement, 1, 1, null); //cible pour le second joueur
    public static Target goldTarget = new Target(new Vector(new Coord((int)Board.tailleEcran.getWidth(),0), new Coord(0,0)), LoadImage.goldenTarget, 1, straightDeplacement, 1, -1, null); //cible pour les deux joueurs
    public static Target Boss1 = new Target(new Vector(new Coord(200, 200), new Coord(1300, 400)),LoadImage.imgBOSS1,8,Unit.upperCurvedDeplacement , 3, -1, null);
//  public static Target Boss2 = new Target(null,LoadImage.imgBOSS1,3,Unit.curvedDeplacement);
//  public static Target Boss3 = new Target(null,LoadImage.imgBOSS1,2,Unit.curvedDeplacement);
}