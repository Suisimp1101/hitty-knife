package src.model.Entite;

import src.model.Coord;
import src.model.GameMode;
import src.model.GameState;
import src.model.Straight;
import src.view.Board;
import src.view.LoadImage;
import src.view.Sounds;

import java.util.ArrayList;
import java.util.Timer;
import java.util.TimerTask;

public class Target extends AncestorEntity {
    private int pv; //les pv d'une cible, si une cible est plus solide qu'une autre par exemple
    private int basePv;

    public int getPv() {
        return pv;
    }

    public void setPv(int pv) {
        this.pv = pv;
    }

    public Target(ArrayList<Straight> vects, LoadImage imgChar, int vitesseDep, int typeDeplacement, int pv, int player, GameState game) {
        super(vects, imgChar, vitesseDep, typeDeplacement, player, game, 0, false);
        this.pv = pv;
        this.basePv = pv;
    }

    public Target(Straight vect, LoadImage imgChar, int vitesseDep, int typeDeplacement, int pv, int player, GameState game) {
        super(vect, imgChar, vitesseDep, typeDeplacement, player, game, 0, false);
        this.pv = pv;
        this.basePv = pv;
    }

    /**
     * Initializes a new target according to the prototype pattern depending on the player number to whom the target will be assigned and its new vector
     * @param numplayer the player to assign the target to
     * @param vect the displacement vector that the target will have
     * @return the new target with the correct parameters
     */
    public static Target initialiseTarget(int numplayer, Straight vect) {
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

    /**
     * launches a timer which will regularly spawn a gold target, it is a target which can be broken by both players without giving a penalty and which gives more points than a normal target.
     * @param game current game mode
     */
    public static void initialiseGoldenTarget(GameState game) {
        int x1 = (int) Board.tailleEcran.getWidth()/3;
        int x2 = (2*(int) Board.tailleEcran.getWidth()/3)-(int)(Board.tailleEcran.getWidth()/9.6);
        int y1 = (int)(Board.tailleEcran.getHeight()/21.6);
        int y2 = (int)(Board.tailleEcran.getHeight()/3);
        new Timer().schedule(new TimerTask() {
            public void run() {
                if (game.getCiblesActives().size() < 3) {
                    Target goldenTarget = initialiseTarget(-1, GameState.randomStraight(x1,x2,y1,y2));
                    goldenTarget.setGameState(game);
                    game.addTargets(goldenTarget);
                }
            }
        }, GameState.getRandomNumber(3000, 7000));
    }

    /**
     * function managing the reduction of HP and destruction if necessary
     */
    public void destroy(){
        pv--;
        if(this.pv==0){
            Sounds.playTargetDestroyedSound();
            Board.toDestroy = this;
            getGameState().removeTarget(this);
            if(this.getPlayerNumber() == -1 && getGameState().getGameMode() != GameMode.COOP) {
                initialiseGoldenTarget(getGameState());
            }
        }
        else{
            Sounds.playTargetHitSound();
            if(this.pv==2) {
                this.setVect(new Straight(new Coord((int)(Board.tailleEcran.getWidth()/4), 4*(int)(Board.tailleEcran.getHeight()/5)), new Coord((int)(Board.tailleEcran.getWidth()/2), (int)(Board.tailleEcran.getHeight()/6))));
                this.setTypeDeplacement(upperCurvedDeplacement);
                init();
            }
            else{
                this.setVect(new Straight(new Coord((int)(Board.tailleEcran.getWidth()/6), (int)(Board.tailleEcran.getHeight()/2)), new Coord(5*(int)(Board.tailleEcran.getWidth()/6), (int)(Board.tailleEcran.getHeight()/2))));
                this.setTypeDeplacement(upperCurvedDeplacement);
                init();
            }
        }
    }

    @Override
    public void move() {
        super.move();
        if (isOut()) {
            if(game.getGameMode() == GameMode.FOLLOWMODE) {
                game.getPlayers()[0].setLives(game.getPlayers()[0].getLives() - 1);
            }
            this.destroy();
        }
    }

    /**
     * manage the collision of this target
     */
    public void targetCollision(){
        this.destroy();
        this.setTouched(true);
        Target tar = this;
        new Timer().schedule(new TimerTask() {
            public void run() {
                tar.setTouched(false);
            }
        }, 500);
    }

    /**
     * return a clone of this target
     */
    public Target clone(){
        return new Target (new ArrayList<>(listVectDeplacement), this.imgChar, this.deplacementSpeed, this.typeDeplacement, this.basePv, getPlayerNumber(), getGameState());
    }

    public static Target defaultTarget = new Target(new Straight(new Coord((int)Board.tailleEcran.getWidth(),0), new Coord(0,0)), LoadImage.cible, 1, straightDeplacement, 1, 0, null);
    public static Target blueTarget = new Target(new Straight(new Coord((int)Board.tailleEcran.getWidth(),0), new Coord(0,0)), LoadImage.blueTarget, 1, straightDeplacement, 1, 1, null); //cible pour le second joueur
    public static Target goldTarget = new Target(new Straight(new Coord((int)Board.tailleEcran.getWidth(),0), new Coord(0,0)), LoadImage.goldenTarget, 1, straightDeplacement, 1, -1, null); //cible pour les deux joueurs
    public static Target Boss1 = new Target(new Straight(new Coord(3 * (int) (Board.tailleEcran.getWidth() / 4), 4 * (int) (Board.tailleEcran.getHeight() / 5)), new Coord((int) (Board.tailleEcran.getWidth() / 2), (int) (Board.tailleEcran.getHeight() / 6))),LoadImage.imgBOSS1,4,lowerCurvedDeplacement , 3, -2, null);

    //  public static Target Boss2 = new Target(null,LoadImage.imgBOSS1,3,Unit.curvedDeplacement);
    //  public static Target Boss3 = new Target(null,LoadImage.imgBOSS1,2,Unit.curvedDeplacement);
}