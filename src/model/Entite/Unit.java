package src.model.Entite;

import java.util.ArrayList;

import src.model.Coord;
import src.model.Hitbox;
import src.model.Vector;
import src.model.GameState;
import src.view.Board;
import src.view.LoadImage;


public abstract class Unit {
    protected Vector vectDeplacement;
    protected LoadImage imgChar;
    protected int deplacementSpeed;
    protected int typeDeplacement;
    protected Hitbox hitbox;
    protected Coord actualPos;
    public static final int straightDeplacement = 0;
    public static final int upperCurvedDeplacement = 1;
    public static final int lowerCurvedDeplacement = 2;
    
    public Unit(Vector v, LoadImage img, int vitesse, int typeDeplacement){
        vectDeplacement=v;
        imgChar=img;
        deplacementSpeed=vitesse;
        this.typeDeplacement = typeDeplacement;
        actualPos = vectDeplacement.getOrigine().clone();
        hitbox = new Hitbox(this);
    }

    public Vector getVect() {
        return vectDeplacement;
    }

    public void setVect(Vector vectDeplacement) {
        this.vectDeplacement = vectDeplacement;
    }

    public LoadImage getImgChar() {
        return imgChar;
    }

    public void setImgChar(LoadImage imgChar) {
        this.imgChar = imgChar;
    }

    public int getDeplacementSpeed() {
        return deplacementSpeed;
    }

    public void setDeplacementSpeed(int deplacementSpeed) {
        this.deplacementSpeed = deplacementSpeed;
    }

    public int getTypeDeplacement() {
        return typeDeplacement;
    }

    public void setTypeDeplacement(int typeDeplacement) {
        this.typeDeplacement = typeDeplacement;
    }

    public Hitbox getHitbox() {
        return hitbox;
    }

    public void setHitbox(Hitbox hitbox) {
        this.hitbox = hitbox;
    }

    public Coord getActualPos(){
        return actualPos;
    }

    public void setActualPos(Coord coord){
        actualPos = coord;
    }

    public boolean objectifAtteint(){
        return (Coord.nextTo(actualPos, vectDeplacement.getArrive(), deplacementSpeed));
    }
    
    public void deplacementEnVecteur(GameState game){
        if (vectDeplacement == null){
            return;
        }

        int xParcours = vectDeplacement.getArrive().getX() - actualPos.getX();
        int yParcours = vectDeplacement.getArrive().getY() - actualPos.getY();

        if (Math.abs(xParcours) > Math.abs(yParcours)){
            deplacementEnFonctionDeX(xParcours, yParcours);
        } else if (Math.abs(xParcours) < Math.abs(yParcours)) {
            deplacementEnFonctionDeY(xParcours, yParcours);
        } else {
            int xVitesse = (xParcours > 0 ? deplacementSpeed : -deplacementSpeed);
            int yVitesse = (yParcours > 0 ? deplacementSpeed : -deplacementSpeed);
            hitbox.translate(xVitesse, yVitesse, 0);
            actualPos.translate(xVitesse, yVitesse);
        }

        //System.out.println(actualPos);
        
        if (objectifAtteint()){
            Vector v =  vectDeplacement.getVecteurInverse();
            this.vectDeplacement = v;
        } else if (actualPos.getX() > Board.tailleEcran.getWidth() || actualPos.getY() > Board.tailleEcran.getHeight()){
            destroy();
        }
    }

    public void deplacementEnFonctionDeX(int xParcours, int yParcours){
        int x;
        int y;
        if (xParcours==0 && yParcours!=0){
            x = 0;
            y = (yParcours<0 ? -deplacementSpeed : deplacementSpeed);
        } else {
            x = (xParcours < 0 ? actualPos.getX()-deplacementSpeed : actualPos.getX()+deplacementSpeed);
            y = vectDeplacement.calculY(x);
            x = (x - actualPos.getX());
            y = (y - actualPos.getY());
        }
        hitbox.translate(x, y, 0);
        actualPos.translate(x, y);
    }


    
    public void deplacementEnFonctionDeY(int xParcours, int yParcours){
        int x;
        int y;
        if (yParcours==0 && xParcours!=0){
            y = 0;
            x = (xParcours<0 ? -deplacementSpeed : deplacementSpeed);
        } else {
            y = (yParcours < 0 ? actualPos.getY()-deplacementSpeed : actualPos.getY()+deplacementSpeed);
            x = vectDeplacement.calculX(y);
            x = (x - actualPos.getX());
            y = (y - actualPos.getY());
        }
        hitbox.translate(x, y, 0);
        actualPos.translate(x, y);
    }

    private int numberOfPoints;
    private double progression;
    private ArrayList<Coord> direction;
    private boolean initialiazed = false;
    //public static Coord point = new Coord(0, 0); //debug

    /**
     * Calculates and return the euclidian distance between 2 points of real coordinates.
     * 
     * {@a}{@b} two points of RealCoordinates.
     * @return the distance (in double) between the points.
    */
    protected static double euclidianDistance(Coord a, Coord b){
        return Math.sqrt(Math.pow((b.getX() - a.getX()), 2) + Math.pow((b.getY() - a.getY()), 2));
    }

    public void deplacementBezier(GameState game) {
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

                //point = controlPoint; //debug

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
                if(objectifAtteint() || direction.size() == 0) {
                    vectDeplacement = vectDeplacement.getVecteurInverse();
                    initialiazed = false;
                    return;
                }
                hitbox.translate(direction.get(0).getX()-actualPos.getX(), direction.get(0).getY() - actualPos.getY(), 0);
                actualPos = new Coord(direction.get(0).getX(), direction.get(0).getY());
                direction.remove(0);
            }
        }
    }

    public static boolean collision(Knife c,Target d,GameState game){
        if(c.getHitbox().getContenu().intersects(d.getHitbox().getContenu().getBounds2D())){
            d.destroy();
            if(game.getCombo()[c.getPlayerNumber()]<3){
                c.startRotation();
                c.vectDeplacement = game.getGameMode().getOriginsVect()[c.getPlayerNumber()].clone();
                c.updatePos(game);                
            }
            else{
                c.setTouched(true);
            }
            game.setCombo(game.getCombo()[c.getPlayerNumber()]+1, c.getPlayerNumber());
            game.setScore(game.getCombo()[c.getPlayerNumber()]>3 ? game.getScore()[c.getPlayerNumber()]+2+game.getCombo()[c.getPlayerNumber()]*2 : game.getScore()[c.getPlayerNumber()]+game.getCombo()[c.getPlayerNumber()], c.getPlayerNumber());
            game.setMoney(game.getMoney()[c.getPlayerNumber()]+10, c.getPlayerNumber());
            return true;
        }
        return false;
    }

    public void updatePos(GameState game){
        this.hitbox = new Hitbox(this);
        if (this instanceof Knife){
            Knife c = (Knife) this;
            c.actualPos = game.getGameMode().getOriginsVect()[c.getPlayerNumber()].getOrigine().clone();
        }
    }

    public abstract void destroy();
    
}
