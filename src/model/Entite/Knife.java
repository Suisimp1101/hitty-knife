package src.model.Entite;

import java.awt.geom.Rectangle2D;
import java.util.ArrayList;

import src.model.Coord;
import src.model.GameMode;
import src.model.GameState;
import src.model.Players;
import src.model.Straight;
import src.view.Board;
import src.view.LoadImage;

public class Knife extends AncestorEntity {
    private int rotationSpeed;
    private int actualRotation;
    private boolean isRotating;
    private int originalSpeed;
    private Players owner;


    public Knife(Straight vect, LoadImage imgChar, int vitesseRota, int vitesseDep , int numplayer, GameState game){
        super(vect, imgChar, vitesseDep, AncestorEntity.straightDeplacement, numplayer, game);
        rotationSpeed = vitesseRota;
        actualRotation = 0;
        isRotating=true;
        originalSpeed = vitesseDep;
    }

    public Players getOwner() {
        return owner;
    }

    public void setOwner(Players owner) {
        this.owner = owner;
    }

    public int getRotationSpeed() {
        return rotationSpeed;
    }

    public void setRotationSpeed(int rotationSpeed) {
        this.rotationSpeed = rotationSpeed;
    }

    public int getActualRotation() {
        return actualRotation;
    }

    public void addRotation() {
        if (isRotating()){
            actualRotation+=rotationSpeed;
            actualRotation = actualRotation%360;
        }
    }

    public void setAngle(int a) {
        actualRotation = Math.floorMod(a, 360);
    } 

    public void stopRotation(){
        isRotating=false;
        super.deplacementSpeed += 6;
    }

    public void startRotation(){
        isRotating=true;
        super.deplacementSpeed=originalSpeed;
    }

    public void negateRotation(){
        isRotating=!isRotating;
    }

    public boolean isRotating(){
        return isRotating;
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
        this.stopRotation();
        int x = (int)Math.round( this.getActualPos().getX()+(this.getHitbox().getContenu().getBounds2D().getWidth()/2) );
        int y = (int)Math.round( this.getActualPos().getY() + (this.getHitbox().getContenu().getBounds2D().getHeight()/2) );
        Coord pointe=new Coord(getCos(this.actualRotation)+x,getSin(this.actualRotation)+y);
        vectDeplacement = new Straight(this.getActualPos(), pointe);
        initialized = false;
    } 

    /*
     * return true if all the image of the knife is out of the bounds of the screen 
     */
    public boolean knifeOut(){
        Rectangle2D bordure = this.hitbox.getContenu().getBounds2D();
        double x1 = bordure.getX();
        double x2 = bordure.getX() + bordure.getWidth();
        double y1 = bordure.getY();
        double y2 = bordure.getY()+bordure.getHeight();
        if (x1 > Board.tailleEcran.getWidth() && x2 > Board.tailleEcran.getWidth()){
            return true;
        } else if (y1 > Board.tailleEcran.getHeight() && y1 > Board.tailleEcran.getHeight()) {
            return true;
        } else if (x1 < 0 && x2 < 0){
            return true;
        } else if (y1<0 && y2<0){
            return true;
        } else {
            return false;
        }
    }
    
    //public static Coord debugPoint = new Coord(0,0); //debug
    @Override
    public void deplacementBezier() {
        if (vectDeplacement != null && deplacementSpeed > 0) {
            if(!initialized) {
                progression = 0;
                int distanceBetweenOriginEnd = (int) euclidianDistance(vectDeplacement.getOrigine(), vectDeplacement.getArrive());
                numberOfPoints = distanceBetweenOriginEnd / deplacementSpeed;
                direction = new ArrayList<>();
                Coord controlPoint = vectDeplacement.getOrigine().clone();
                
                int x1 = vectDeplacement.getOrigine().getX();
                int x2 = vectDeplacement.getArrive().getX();
                int y1 = vectDeplacement.getOrigine().getY();
                int y2 = vectDeplacement.getArrive().getY();
                
                if(typeDeplacement == straightDeplacement) {
                    if(x1 == x2) {
                        //je suppose que y1 != y2
                        controlPoint.setY(Math.min(y1, y2) + distanceBetweenOriginEnd/2);
                    } else if(y1 == y2) {
                        //je suppose que x1 != x2
                        controlPoint.setX(Math.min(x1, x2) + distanceBetweenOriginEnd/2);
                    } else {
                        //je suppose que x1 != x2 et y1 != y2
                        controlPoint.setX(Math.min(x1, x2) + Math.abs(x1-x2)/2);
                        controlPoint.setY(Math.min(y1, y2) + Math.abs(y1-y2)/2);
                    }
                } else if(typeDeplacement == upperCurvedDeplacement) {
                    if(x1 == x2) {
                        //je suppose que y1 != y2
                        controlPoint = new Coord(x1 + distanceBetweenOriginEnd, Math.min(y1,y2) + distanceBetweenOriginEnd/2);
                    } else if(y1 == y2) {
                        //je suppose que x1 != x2
                        controlPoint = new Coord(Math.min(x1,x2) + distanceBetweenOriginEnd/2, y1 - distanceBetweenOriginEnd);
                    } else {
                        //je suppose que x1 != x2 et y1 != y2
                        controlPoint = new Coord(Math.max(x1, x2), Math.min(y1,y2));
                    }
                } else if (typeDeplacement == lowerCurvedDeplacement) {
                    if(x1 == x2) {
                        //je suppose que y1 != y2
                        controlPoint = new Coord(x1 - distanceBetweenOriginEnd, Math.min(y1,y2) + distanceBetweenOriginEnd/2);
                    } else if(y1 == y2) {
                        //je suppose que x1 != x2
                        controlPoint = new Coord(Math.min(x1,x2) + distanceBetweenOriginEnd/2, y1 + distanceBetweenOriginEnd);
                    } else {
                        //je suppose que x1 != x2 et y1 != y2
                        controlPoint = new Coord(Math.min(x1, x2), Math.max(y1,y2));
                    }
                }

                //debugPoint = controlPoint; //debug

                for(int i = 0; i < numberOfPoints; i++) {
                    progression = (double) i / (double) numberOfPoints;
                    int x = (int) Math.round(Math.pow((1-progression),2) * x1 + 2 * (1-progression) * progression * controlPoint.getX() +
                        Math.pow(progression, 2) * x2);

                    int y = (int) Math.round(Math.pow((1-progression),2) * y1 + 2 * (1-progression) * progression * controlPoint.getY() + 
                        Math.pow(progression, 2) * y2);

                    direction.add(new Coord(x, y));
                    initialized = true;
                }
            }
            if(initialized) {
                hitbox.translate(direction.get(0).getX()-actualPos.getX(), direction.get(0).getY() - actualPos.getY(), this.getActualRotation());
                actualPos.translate(direction.get(0).getX()-actualPos.getX(), direction.get(0).getY() - actualPos.getY());;
                direction.remove(0);
                if(objectifAtteint() || direction.size() == 0) {
                    vectDeplacement = vectDeplacement.getVecteurInverse();
                    initialized = false;
                    return;
                } else if (knifeOut()){
                    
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
                            
                        }
                        this.updatePos(game);
                        initialized = false;
                    }
                }
            }
        }
    }

    public void knifeCollision(){
        if (game.getGameMode() == GameMode.SOLO){
                this.startRotation();
                initialized = false;
        } else if (game.getGameMode() == GameMode.FOLLOWMODE) {
            /* VALEUR DE ORIGINSTRAIGHT TEMPORAIRE, A CHANGER DANS LE GAMEMODE */
            Straight temporaryOriginStraight = new Straight(new Coord((int) Board.tailleEcran.getWidth()/2-LoadImage.couteau.getSprite().getWidth()/2, (int) Board.tailleEcran.getHeight()-LoadImage.couteau.getSprite().getHeight()), new Coord((int) Board.tailleEcran.getWidth()/2-LoadImage.couteau.getSprite().getWidth()/2, (int) Board.tailleEcran.getHeight()-LoadImage.couteau.getSprite().getWidth()));
            this.vectDeplacement = temporaryOriginStraight;
            this.updatePos(game);
            initialized = false;
        } else {
            this.vectDeplacement = game.getGameMode().getOriginsVect()[this.getPlayerNumber()].clone();
            this.updatePos(game);
            this.startRotation();
            initialized = false;
        }

    }

    @Override
    public void updatePos(GameState game){
        super.updatePos(game);
        actualPos = game.getGameMode().getOriginsVect()[getPlayerNumber()].getOrigine().clone();
    }

}