package src.model.Entite;

import src.model.Coord;
import src.model.GameMode;
import src.model.GameState;
import src.model.Players;
import src.model.Straight;
import src.view.Board;
import src.view.LoadImage;

public class Knife extends AncestorEntity {
    private Players owner;


    public Knife(Straight vect, LoadImage imgChar, int vitesseRota, int vitesseDep , int numplayer, GameState game){
        super(vect, imgChar, vitesseDep, AncestorEntity.straightDeplacement, numplayer, game, vitesseRota, true);
    }

    public Players getOwner() {
        return owner;
    }

    public void setOwner(Players owner) {
        this.owner = owner;
    }

    public void destroy(){
    }

    public static int getCos(int x){
        double a = Math.toRadians(x);
        return (int) Math.round(Math.cos(a)*10000);
    }

    public static int getSin(int x){
        double a = Math.toRadians(x);
        return (int) Math.round(Math.sin(a)*10000);
    }

    public void launchKnife(){
        if (game.getGameMode() != GameMode.FOLLOWMODE) {
            this.stopRotation();
        }
        int x = (int)Math.round( this.getActualPos().getX()+(this.getHitbox().getContenu().getBounds2D().getWidth()/2) );
        int y = (int)Math.round( this.getActualPos().getY() + (this.getHitbox().getContenu().getBounds2D().getHeight()/2) );
        Coord pointe=new Coord(getCos(this.actualRotation)+x,getSin(this.actualRotation)+y);
        vectDeplacement = new Straight(this.getActualPos(), pointe);
        initBezier();
    } 

    //public static Coord debugPoint = new Coord(0,0); //debug
    @Override
    public void nextPos() {
        super.nextPos();
        hitbox.translate(0, 0, this.actualRotation);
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
                    /* VALEUR DE ORIGINSTRAIGHT TEMPORAIRE, A CHANGER DANS LE GAMEMODE */
                    Straight temporaryOriginStraight = new Straight(new Coord((int) Board.tailleEcran.getWidth()/2-LoadImage.couteau.getSprite().getWidth()/2, (int) Board.tailleEcran.getHeight()-LoadImage.couteau.getSprite().getHeight()), new Coord((int) Board.tailleEcran.getWidth()/2-LoadImage.couteau.getSprite().getWidth()/2, (int) Board.tailleEcran.getHeight()-LoadImage.couteau.getSprite().getWidth()));
                    this.vectDeplacement = temporaryOriginStraight;
                } else {
                    this.startRotation();
                    this.vectDeplacement = game.getGameMode().getOriginsVect()[this.getPlayerNumber()].clone();

                if(owner.getLives()>0){
                    if (getGameState().getGameMode() == GameMode.FOLLOWMODE) {
                        /* VALEUR DE ORIGINSTRAIGHT TEMPORAIRE, A CHANGER DANS LE GAMEMODE */
                        Straight temporaryOriginStraight = new Straight(new Coord((int) Board.tailleEcran.getWidth()/2-LoadImage.couteau.getSprite().getWidth()/2, (int) Board.tailleEcran.getHeight()-LoadImage.couteau.getSprite().getHeight()), new Coord((int) Board.tailleEcran.getWidth()/2-LoadImage.couteau.getSprite().getWidth()/2, (int) Board.tailleEcran.getHeight()-LoadImage.couteau.getSprite().getWidth()));
                        this.vectDeplacement = temporaryOriginStraight;
                    } else {
                        this.startRotation();
                        this.vectDeplacement = game.getGameMode().getOriginsVect()[this.getPlayerNumber()].clone();
                    }
                    this.updatePos(game);
                    initialized = false;
                }
                this.updatePos(game);
                initBezier();
            }
        }
    }

    public void knifeCollision(){
        if (game.getGameMode() == GameMode.SOLO){
                this.startRotation();
                initBezier();
        } else if (game.getGameMode() == GameMode.FOLLOWMODE) {
            /* VALEUR DE ORIGINSTRAIGHT TEMPORAIRE, A CHANGER DANS LE GAMEMODE */
            Straight temporaryOriginStraight = new Straight(new Coord((int) Board.tailleEcran.getWidth()/2-LoadImage.couteau.getSprite().getWidth()/2, (int) Board.tailleEcran.getHeight()-LoadImage.couteau.getSprite().getHeight()), new Coord((int) Board.tailleEcran.getWidth()/2-LoadImage.couteau.getSprite().getWidth()/2, (int) Board.tailleEcran.getHeight()-LoadImage.couteau.getSprite().getWidth()));
            this.vectDeplacement = temporaryOriginStraight;
            this.updatePos(game);
            initBezier();
        } else {
            this.vectDeplacement = game.getGameMode().getOriginsVect()[this.getPlayerNumber()].clone();
            this.updatePos(game);
            this.startRotation();
            initBezier();
        }

    }

    @Override
    public void updatePos(GameState game){
        super.updatePos(game);
        actualPos = game.getGameMode().getOriginsVect()[getPlayerNumber()].getOrigine().clone();
    }

    public Knife clone(Straight strai, int playerNumber, GameState game){
        return new Knife(strai, (playerNumber == 0 ? LoadImage.blueKnife : LoadImage.redKnife), this.rotationSpeed, deplacementSpeed, playerNumber, game);
    }

    public static Knife firstKnife = new Knife(new Straight(new Coord(0, 0), new Coord(0, 0)), LoadImage.couteau, 2, 2, 0, null);
    public static Knife speedyKnife = new Knife(new Straight(new Coord(0, 0), new Coord(0, 0)), LoadImage.couteau, 4, 5, 0, null);
}