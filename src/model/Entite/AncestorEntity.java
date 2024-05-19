package src.model.Entite;

import java.awt.geom.Rectangle2D;
import java.util.ArrayList;
import java.util.List;

import src.model.*;
import src.view.Board;
import src.view.LoadImage;


/**
 * The parent class of all game entities
 */
public abstract class AncestorEntity implements Moveable {
    protected List<Straight> listVectDeplacement;
    protected List<Straight> originalListVectDeplacement;
    protected boolean touched = false; //Invulnérabilité
    protected LoadImage imgChar;
    protected int deplacementSpeed;
    protected int typeDeplacement;
    private final int playerNumber;
    protected Hitbox hitbox;
    protected Coord position;
    protected ArrayList<Coord> direction;
    protected ArrayList<Coord> originDirection;
    protected GameState game;
    public static final int straightDeplacement = 0;
    public static final int upperCurvedDeplacement = 1;
    public static final int lowerCurvedDeplacement = 2;
    //public static Coord debugPoint = new Coord(0, 0); //debug (affiche un rond indiquant le point de controle (voir deplacementBezier)

    protected int rotationSpeed;
    protected int angle;
    protected boolean isRotating;
    protected int originalSpeed;

    protected boolean isMoving;
    
    public AncestorEntity(Straight v, LoadImage img, int vitesse, int typeDeplacement, int player, GameState game, int rotationSpeed, boolean isRotating){
        listVectDeplacement = new ArrayList<>();
        listVectDeplacement.add(v);
        originalListVectDeplacement = new ArrayList<>(listVectDeplacement);
        imgChar=img;
        deplacementSpeed=vitesse;
        playerNumber = player;
        this.game = game;
        this.typeDeplacement = typeDeplacement;
        position = (listVectDeplacement.get(0) != null) ? listVectDeplacement.get(0).getOrigine().clone() : null;
        hitbox = new Hitbox(this);

        this.rotationSpeed = rotationSpeed;
        angle = 0;
        this.isRotating = isRotating;
        originalSpeed = vitesse;
    }

    public AncestorEntity(ArrayList<Straight> v, LoadImage img, int vitesse, int typeDeplacement, int player, GameState game, int rotationSpeed, boolean isRotating){
        listVectDeplacement = v;
        originalListVectDeplacement = new ArrayList<>(listVectDeplacement);
        imgChar=img;
        deplacementSpeed=vitesse;
        playerNumber = player;
        this.game = game;
        this.typeDeplacement = typeDeplacement;
        position = (listVectDeplacement.get(0) != null) ? listVectDeplacement.get(0).getOrigine().clone() : null;
        hitbox = new Hitbox(this);

        this.rotationSpeed = rotationSpeed;
        angle = 0;
        this.isRotating = isRotating;
        originalSpeed = vitesse;
    }

    /**
     * @return true if a collision has occurred, false otherwise
     */
    public boolean getTouched(){
        return touched;
    }

    public void setTouched(boolean t){
        this.touched = t;
    }

    /**
     * 
     * @return the displacement vector
     */
    public Straight getVect() {
        return listVectDeplacement.get(0);
    }

    public void setVect(Straight vectDeplacement) {
        this.listVectDeplacement = new ArrayList<>();
        listVectDeplacement.add(vectDeplacement);
        originalListVectDeplacement = new ArrayList<>(listVectDeplacement);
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

    public Coord getPosition(){
        return position;
    }

    public void setPosition(Coord coord){
        position = coord;
    }

    /**
     * 
     * @return boolean wether the entity arrived to its destination
     */
    public boolean hasArrived() {
        if(listVectDeplacement.isEmpty()) {
            return false;
        }
        return (position.nextTo(listVectDeplacement.get(0).getArrive(), deplacementSpeed));
    }

    /**
     * 
     * @return boolean wheter the entity moves or not
     */
    public boolean isMoving() {
        if(direction == null || !isMoving) {
            return false;
        }
        return !direction.isEmpty();
    }

    /**
     * activates the movement of the entity 
     */
    public void startMoving() {
        isMoving = true;
    }

    /**
     * stop the movement of the entity
     */
    public void stopMoving() {
        isMoving = false;
    }

    /**
     * 
     * @return the next position where the entity should be
     */
    public ArrayList<Coord> getNextPositions() {
        return direction;
    }


    /**
     * reverses the path of the entity
     */
    public void reverse() {
        Straight.reverseList(originalListVectDeplacement);
        listVectDeplacement = new ArrayList<>(originalListVectDeplacement);
        init();
    }

    public int getRotationSpeed() {
        return rotationSpeed;
    }

    public void setRotationSpeed(int rotationSpeed) {
        this.rotationSpeed = rotationSpeed;
    }

    public int getAngle() {
        return angle;
    }

    /**
     * correctly increments the current rotation of the entity
     */
    public void moveRotation() {
        if (isRotating()){
            angle +=rotationSpeed;
            angle = angle%360;
        }
    }

    /**
     * stops the rotation of an object
     */
    public void stopRotation(){
        isRotating=false;
        deplacementSpeed += 6;
    }

    /**
     * start the rotation of an object
     */
    public void startRotation(){
        isRotating=true;
        deplacementSpeed=originalSpeed;
    }


    

    /**
     * reverses the rotation of an object
     */
    public void reverseRotation(){
        isRotating=!isRotating;
    }

    /**
     * @return true if the object rotates, false otherwise
     */
    public boolean isRotating(){
        return isRotating;
    }

    public void setAngle(int a) {
        angle = Math.floorMod(a, 360);
    } 

    /**
     * 
     * @return true if all the image of the entity is out of the bounds of the screen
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


    /**
     * Calculates and return the euclidian distance between 2 points of real coordinates.
     * 
     * @param {@a}{@b} two points of RealCoordinates.
     * @return the distance (in double) between the points.
    */
    public static double euclidianDistance(Coord a, Coord b){
        return Math.sqrt(Math.pow((b.getX() - a.getX()), 2) + Math.pow((b.getY() - a.getY()), 2));
    }

    /**
     * initialize the ArrayList direction which will contain all the points through which the entity will go.
     * We calculate these points thanks to the formula of Bezier.
     * Each time an entity moves we remove the point from direction
     * originDirection contains all the points without removing any point
     */
    public void init() {
        if (listVectDeplacement != null && deplacementSpeed > 0) {
            Straight vectDeplacement = listVectDeplacement.get(0);
            double progression = 0;
            int distanceBetweenOriginEnd = (int) euclidianDistance(vectDeplacement.getOrigine(), vectDeplacement.getArrive());
            int numberOfPoints = distanceBetweenOriginEnd / deplacementSpeed;
            direction = new ArrayList<>();

            int x1 = vectDeplacement.getOrigine().getX();
            int x2 = vectDeplacement.getArrive().getX();
            int y1 = vectDeplacement.getOrigine().getY();
            int y2 = vectDeplacement.getArrive().getY();

            Coord controlPoint = new Coord((x1 + x2) / 2, (y1 + y2) / 2);

            if (typeDeplacement == lowerCurvedDeplacement) {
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

            for (int i = 0; i < numberOfPoints; i++) {
                progression = (double) i / (double) numberOfPoints;
                int x = (int) Math.round(Math.pow((1 - progression), 2) * x1 + 
                        2 * (1 - progression) * progression * controlPoint.getX() + Math.pow(progression, 2) * x2);

                int y = (int) Math.round(Math.pow((1 - progression), 2) * y1 + 
                        2 * (1 - progression) * progression * controlPoint.getY() + Math.pow(progression, 2) * y2);

                direction.add(new Coord(x, y));
            }
            originDirection = new ArrayList<>(direction);
        }
    }

    /**
     * moves the entity
     */
    public void move() {
        if (direction != null) {
            if (hasArrived() || direction.isEmpty()) {
                listVectDeplacement.remove(0);
                if (listVectDeplacement.isEmpty()) {
                    if (typeDeplacement == upperCurvedDeplacement) {
                        //Pour empêcher de faire un déplacement en cercle (pour le moment il n'y a pas de cercle)
                        typeDeplacement = lowerCurvedDeplacement;
                    } else if (typeDeplacement == lowerCurvedDeplacement) {
                        typeDeplacement = upperCurvedDeplacement;
                    }
                    reverse();
                } else {
                    init();
                }
                return;
            }
            hitbox.translate(direction.get(0).getX() - position.getX(), direction.get(0).getY() - position.getY(), 0);
            position.translate(direction.get(0).getX() - position.getX(), direction.get(0).getY() - position.getY());
            direction.remove(0);
        } else {
            init();
        }
    }

    /**
     * 
     * @param d any entity
     * @return true if d and the current object has collided
     */
    public boolean collision(AncestorEntity d){
        return(this.getHitbox().getContenu().intersects(d.getHitbox().getContenu().getBounds2D()));
    }

    /**
     * update hitbox position
     */
    public void updatePos(){
        this.hitbox = new Hitbox(this);
    }

    public abstract void destroy();
    
}
