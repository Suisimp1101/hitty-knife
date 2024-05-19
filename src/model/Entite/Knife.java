package src.model.Entite;

import src.model.Coord;
import src.model.GameMode;
import src.model.GameState;
import src.model.Players;
import src.model.Straight;
import src.view.Board;
import src.view.LoadImage;

import java.util.ArrayList;

public class Knife extends AncestorEntity {
    private Players owner;


    public Knife(Straight vect, LoadImage imgChar, int vitesseRota, int vitesseDep , int numplayer, GameState game){
        super(vect, imgChar, vitesseDep, AncestorEntity.straightDeplacement, numplayer, game, vitesseRota, true);
    }

    public Knife(ArrayList<Straight> vect, LoadImage imgChar, int vitesseRota, int vitesseDep , int numplayer, GameState game){
        super(vect, imgChar, vitesseDep, AncestorEntity.straightDeplacement, numplayer, game, vitesseRota, true);
    }

    public Players getOwner() {
        return owner;
    }

    public void setOwner(Players owner) {
        this.owner = owner;
    }

    public static int getCos(int x){
        double a = Math.toRadians(x);
        return (int) Math.round(Math.cos(a)*10000);
    }

    public static int getSin(int x){
        double a = Math.toRadians(x);
        return (int) Math.round(Math.sin(a)*10000);
    }


    /**
     * launches the knife in a straight direction 
     */
    public void launchKnife(){
        if (game.getGameMode() != GameMode.FOLLOWMODE) {
            this.stopRotation();
        }
        int x = (int)Math.round( this.getPosition().getX()+(this.getHitbox().getContenu().getBounds2D().getWidth()/2) );
        int y = (int)Math.round( this.getPosition().getY() + (this.getHitbox().getContenu().getBounds2D().getHeight()/2) );
        Coord pointe=new Coord(getCos(this.angle)+x,getSin(this.angle)+y);
        listVectDeplacement = new ArrayList<>();
        listVectDeplacement.add(new Straight(this.getPosition(), pointe));
        init();
    } 

    //public static Coord debugPoint = new Coord(0,0); //debug

    /**
     * moves the knife and its hitbox according to its vector and the game mode in which it is, also manages the moment when the knife leaves the screen
     */
    @Override
    public void move() {
        super.move();
        hitbox.translate(0, 0, this.angle);
        if (isOut()){
            if (game.getGameMode() == GameMode.COOP){
                for (Players p:game.getPlayers()){
                    p.incrementLives(-1);
                    p.setCombo(0);
                }
            } else {
                owner.incrementLives(-1);
                owner.setCombo(0);
            }

            if(owner.getLives()>0){
                if (getGameState().getGameMode() == GameMode.FOLLOWMODE) {
                    Straight temporaryOriginStraight = new Straight(new Coord((int) Board.tailleEcran.getWidth()/2-LoadImage.couteau.getSprite().getWidth()/2, (int) Board.tailleEcran.getHeight()-LoadImage.couteau.getSprite().getHeight()), new Coord((int) Board.tailleEcran.getWidth()/2-LoadImage.couteau.getSprite().getWidth()/2, (int) Board.tailleEcran.getHeight()-LoadImage.couteau.getSprite().getWidth()));
                    listVectDeplacement = new ArrayList<>();
                    listVectDeplacement.add(temporaryOriginStraight);

                } else {
                    this.startRotation();
                    listVectDeplacement = new ArrayList<>();
                    listVectDeplacement.add(game.getGameMode().getOriginsVect()[this.getPlayerNumber()].clone());
                }
                this.updatePos();
                init();
            } else {
                setPosition(new Coord(-1000, -1000));
                stopMoving();
            }
        }
    }

    /**
     * handles knife collision depending on game mode
     */
    public void knifeCollision(){
        if (game.getGameMode() != GameMode.FOLLOWMODE) {
            if (game.getGameMode() == GameMode.SOLO){
                    this.startRotation();
                    init();
            } else {
                listVectDeplacement = new ArrayList<>();
                listVectDeplacement.add(game.getGameMode().getOriginsVect()[this.getPlayerNumber()].clone());
                this.updatePos();
                this.startRotation();
                init();
            }
        }
    }

    @Override
    public void updatePos(){
        super.updatePos();
        position = game.getGameMode().getOriginsVect()[getPlayerNumber()].getOrigine().clone();
    }

    public void destroy(){}

    /**
     * this function allows you to clone a knife (according to the prototype pattern) and give it a new movement vector and assign it to a player
     * @param strai the movement vector 
     * @param playerNumber the player to whom to assign the knife
     * @param game current game mode
     * @return the cloned knife with the correct parameters
     */
    public Knife clone(Straight strai, int playerNumber, GameState game){
        return new Knife(strai, (playerNumber == 1 ? LoadImage.blueKnife : LoadImage.redKnife), this.rotationSpeed, deplacementSpeed, playerNumber, game);
    }

    /**
     * this function allows you to clone a knife (according to the prototype pattern) and give it a new movement vector and assign it to a player
     * @param strai the list of movement vector 
     * @param playerNumber the player to whom to assign the knife
     * @param game current game mode
     * @return the cloned knife with the correct parameters
     */
    public Knife clone(ArrayList<Straight> strai, int playerNumber, GameState game){
        return new Knife(strai, (playerNumber == 1 ? LoadImage.blueKnife : LoadImage.redKnife), this.rotationSpeed, deplacementSpeed, playerNumber, game);
    }

    public static Knife firstKnife = new Knife(new Straight(new Coord(0, 0), new Coord(0, 0)), LoadImage.couteau, 2, 2, 0, null);
    public static Knife speedyKnife = new Knife(new Straight(new Coord(0, 0), new Coord(0, 0)), LoadImage.couteau, 4, 5, 0, null);
}