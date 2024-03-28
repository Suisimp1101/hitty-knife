package src.model;


public interface Moveable {
    void initBezier();
    void nextPos();
    void reset();
    int getRotationSpeed();
    void setRotationSpeed(int i);
    int getActualRotation();
    void addRotation();
    void stopRotation();
    void startRotation();
    void negateRotation();
    boolean isRotating();
    void setAngle(int i);
}
