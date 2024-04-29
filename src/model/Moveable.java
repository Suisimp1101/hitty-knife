package src.model;


public interface Moveable {
    void init();

    void move();
    void moveRotation();
    
    int getAngle();
    Coord getPosition();

    void setAngle(int i); // pour le mode follow uniquement
    void setPosition(Coord coord);

    void reverse();
    void reverseRotation();

    void stopRotation();
    void startRotation();

    void stopMoving();
    void startMoving();

    boolean isRotating();
    boolean isMoving();
}
