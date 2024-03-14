package src.model.Entite;

import java.util.ArrayList;

import src.model.Coord;
import src.model.Hitbox;
import src.model.Vector;
import src.model.GameState;
import src.view.LoadImage;


public abstract class AncestorEntity {
    protected Vector vectDeplacement;
    protected LoadImage imgChar;
    protected int deplacementSpeed;
    protected int typeDeplacement;
    private final int playerNumber;
    protected Hitbox hitbox;
    protected Coord actualPos;
    protected GameState game;
    public static final int straightDeplacement = 0;
    public static final int upperCurvedDeplacement = 1;
    public static final int lowerCurvedDeplacement = 2;
    
    public AncestorEntity(Vector v, LoadImage img, int vitesse, int typeDeplacement, int player, GameState game){
        vectDeplacement=v;
        imgChar=img;
        deplacementSpeed=vitesse;
        playerNumber = player;
        this.game = game;
        this.typeDeplacement = typeDeplacement;
        actualPos = (vectDeplacement != null) ? vectDeplacement.getOrigine().clone() : null;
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

    public int getPlayerNumber(){
        return playerNumber;
    }
    public GameState getGameState() { return game; }

    public void setGameState(GameState game) { this.game = game; }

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
    
    protected int numberOfPoints;
    protected double progression;
    protected ArrayList<Coord> direction;
    protected boolean initialized = false;

    //public static Coord debugPoint = new Coord(0, 0); //debug (affiche un rond indiquant le point de controle (voir deplacementBezier)

    /**
     * Calculates and return the euclidian distance between 2 points of real coordinates.
     * 
     * {@a}{@b} two points of RealCoordinates.
     * @return the distance (in double) between the points.
    */
    protected static double euclidianDistance(Coord a, Coord b){
        return Math.sqrt(Math.pow((b.getX() - a.getX()), 2) + Math.pow((b.getY() - a.getY()), 2));
    }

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

                //debugPoint = controlPoint; //debug (affiche un rond indiquant le point de controle (voir deplacementBezier)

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
                if(objectifAtteint() || direction.size() == 0) {
                    vectDeplacement = vectDeplacement.getVecteurInverse();
                    initialized = false;
                    return;
                }
                hitbox.translate(direction.get(0).getX()-actualPos.getX(), direction.get(0).getY() - actualPos.getY(), 0);
                actualPos = new Coord(direction.get(0).getX(), direction.get(0).getY());
                direction.remove(0);
            }
        }
    }

    public static boolean collision(AncestorEntity c, AncestorEntity d, GameState game){
        return(c.getHitbox().getContenu().intersects(d.getHitbox().getContenu().getBounds2D()));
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
