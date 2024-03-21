package src.model.Entite;

import java.awt.geom.Rectangle2D;
import java.util.ArrayList;

import src.model.Coord;
import src.model.Hitbox;
import src.model.Straight;
import src.model.GameState;
import src.view.Board;
import src.view.LoadImage;


public abstract class AncestorEntity {
    protected Straight vectDeplacement;
    protected boolean touched = false; //Invulnérabilité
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
    
    public AncestorEntity(Straight v, LoadImage img, int vitesse, int typeDeplacement, int player, GameState game){
        vectDeplacement=v;
        imgChar=img;
        deplacementSpeed=vitesse;
        playerNumber = player;
        this.game = game;
        this.typeDeplacement = typeDeplacement;
        actualPos = (vectDeplacement != null) ? vectDeplacement.getOrigine().clone() : null;
        hitbox = new Hitbox(this);
    }

    public boolean getTouched(){
        return touched;
    }

    public void setTouched(boolean t){
        this.touched = t;
    }
    public Straight getVect() {
        return vectDeplacement;
    }

    public void setVect(Straight vectDeplacement) {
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
        return (actualPos.nextTo(vectDeplacement.getArrive(), deplacementSpeed));
    }
    
    protected int numberOfPoints;
    protected double progression;
    protected ArrayList<Coord> direction;
    protected boolean initialized = false;

    public boolean isMoving() {
        return initialized;
    }

    /*
     * return true if all the image of the entity is out of the bounds of the screen
     */
    public boolean isOut(){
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
                
                int x1 = vectDeplacement.getOrigine().getX();
                int x2 = vectDeplacement.getArrive().getX();
                int y1 = vectDeplacement.getOrigine().getY();
                int y2 = vectDeplacement.getArrive().getY();

                Coord controlPoint = new Coord((x1+x2)/2, (y1+y2)/2);
                
                if(typeDeplacement == lowerCurvedDeplacement) {
                    int ax = controlPoint.getX() - x1;
                    int ay = controlPoint.getY() - y1;

                    controlPoint.setX(controlPoint.getX() - ay);
                    controlPoint.setY(controlPoint.getY() + ax);
                } else if (typeDeplacement == upperCurvedDeplacement) {
                    int ax = controlPoint.getX() - x1;
                    int ay = controlPoint.getY() - y1;

                    controlPoint.setX(controlPoint.getX() + ay);
                    controlPoint.setY(controlPoint.getY() - ax);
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
                if(objectifAtteint() || direction.isEmpty()) {
                    vectDeplacement = vectDeplacement.getVecteurInverse();
                    if(typeDeplacement == upperCurvedDeplacement) {
                        //Pour empêcher de faire un déplacement en cercle (pour le moment il n'y a pas de cercle)
                        typeDeplacement = lowerCurvedDeplacement;
                    } else if (typeDeplacement == lowerCurvedDeplacement) {
                        typeDeplacement = upperCurvedDeplacement;
                    }
                    initialized = false;
                    return;
                }
                hitbox.translate(direction.get(0).getX()-actualPos.getX(), direction.get(0).getY() - actualPos.getY(), 0);
                actualPos.translate(direction.get(0).getX()-actualPos.getX(), direction.get(0).getY() - actualPos.getY());
                direction.remove(0);
            }
        }
    }

    public boolean collision(AncestorEntity d){
        return(this.getHitbox().getContenu().intersects(d.getHitbox().getContenu().getBounds2D()));
    }

    public void updatePos(GameState game){
        this.hitbox = new Hitbox(this);
    }

    public abstract void destroy();
    
}
