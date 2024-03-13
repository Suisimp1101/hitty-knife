package src.model.Entite;

import java.awt.Rectangle;
import java.awt.geom.Rectangle2D;
import java.util.ArrayList;

import src.model.Coord;
import src.model.GameMode;
import src.model.GameState;
import src.model.Vector;
import src.view.Board;
import src.view.LoadImage;
import src.view.Sounds;

public class Knife extends Unit{
    private int rotationSpeed;
    private int actualRotation;
    private boolean isRotating;
    private int originalSpeed;


    public Knife(Vector vect, LoadImage imgChar, int vitesseRota, int vitesseDep , int numplayer, GameState game){
        super(vect, imgChar, vitesseDep, Unit.straightDeplacement, numplayer, game);
        rotationSpeed = vitesseRota;
        actualRotation = 0;
        isRotating=true;
        originalSpeed = vitesseDep;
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
        GameState.removeKnife(this);
    }

    public int getCos(int x){
        double a = Math.toRadians(x);
        return (int) Math.round(Math.cos(a)*10000);
    }

    public int getSin(int x){
        double a = Math.toRadians(x);
        return (int) Math.round(Math.sin(a)*10000);
    }

    public void launchKnife(){
        this.stopRotation();
        int x = (int)Math.round( this.getActualPos().getX()+(this.getHitbox().getContenu().getBounds2D().getWidth()/2) );
        int y = (int)Math.round( this.getActualPos().getY() + (this.getHitbox().getContenu().getBounds2D().getHeight()/2) );
        Coord pointe=new Coord(this.getCos(this.actualRotation)+x,this.getSin(this.actualRotation)+y);
        vectDeplacement = new Vector(this.getActualPos(), pointe);
        initialiazed = false;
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
    
    public static Coord point = new Coord(0,0); //debug
    @Override
    public void deplacementBezier() {
        if (vectDeplacement != null && deplacementSpeed > 0) {
            if(!initialiazed) {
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

                point = controlPoint; //debug

                for(int i = 0; i < numberOfPoints; i++) {
                    progression = (double) i / (double) numberOfPoints;
                    int x = (int) Math.round(Math.pow((1-progression),2) * x1 + 2 * (1-progression) * progression * controlPoint.getX() + 
                        Math.pow(progression, 2) * x2);

                    int y = (int) Math.round(Math.pow((1-progression),2) * y1 + 2 * (1-progression) * progression * controlPoint.getY() + 
                        Math.pow(progression, 2) * y2);

                    direction.add(new Coord(x, y));
                    initialiazed = true;
                }
            }
            if(initialiazed) {
                hitbox.translate(direction.get(0).getX()-actualPos.getX(), direction.get(0).getY() - actualPos.getY(), this.getActualRotation());
                actualPos.translate(direction.get(0).getX()-actualPos.getX(), direction.get(0).getY() - actualPos.getY());;
                direction.remove(0);
                if(objectifAtteint() || direction.size() == 0) {
                    vectDeplacement = vectDeplacement.getVecteurInverse();
                    initialiazed = false;
                    return;
                } else if (knifeOut()){
                    game.setLives(this.getPlayerNumber(),game.getLives(this.getPlayerNumber())-1);
                    if(game.getGameMode()==GameMode.COOP){
                        if(this.getPlayerNumber()==0){
                            game.setLives(1,game.getLives(this.getPlayerNumber()));
                        }
                        else{
                            game.setLives(0,game.getLives(this.getPlayerNumber()));
                        }
                    }
                    game.setCombo(0, this.getPlayerNumber());
        
                    if(game.getLives(this.getPlayerNumber())>0){
                        this.startRotation();
                        this.vectDeplacement = game.getGameMode().getOriginsVect()[this.getPlayerNumber()].clone();
                        this.updatePos(game);
                        initialiazed = false;

                    }
                }
            }
        }
    }

    public void knifeCollision(){
        if (game.getGameMode() == GameMode.SOLO){
                this.startRotation();
                initialiazed = false;
        } else {
            this.vectDeplacement = game.getGameMode().getOriginsVect()[this.getPlayerNumber()].clone();
            this.updatePos(game);
            this.startRotation();
            initialiazed = false;
        }

    }
}