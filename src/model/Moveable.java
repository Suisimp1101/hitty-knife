package src.model;


public interface Moveable {
    /**
     * initializes a list of coordinates through which the entity will pass
     */
    void init();

    /**
     * applies the displacement
     */
    void move();
    /**
     * applies the rotation
     */
    void moveRotation();
    

    int getAngle();
    Coord getPosition();

    void setAngle(int i); // pour le mode follow uniquement
    void setPosition(Coord coord);

    /**
     * reverse the list of coordinates
     */
    void reverse();
    /**
     * reverse the rotation
     */
    void reverseRotation();

    void stopRotation();
    void startRotation();

    void stopMoving();
    void startMoving();

    boolean isRotating();
    boolean isMoving();
}
