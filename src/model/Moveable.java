package src.model;


public interface Moveable {
    void initBezier(); // sous classe
    void nextPos(); // interface
    void reset(); // idem
    int getRotationSpeed(); // plutot sous classe, et getAngle dans l'interface
    void setRotationSpeed(int i); // idem
    int getActualRotation(); // ok, c'est la meme chose que mon getAnlge
    void addRotation(); // à coupler peut êtr avec getActual, il faut e^tre homogene : getNext ??
    void stopRotation();
    void startRotation(); // ok mais alors faites le aussi pour déplacement
    void negateRotation(); // c ressemnle au reset ?
    boolean isRotating(); //si utile, en toute logique il faut le meme pour isMoving
    void setAngle(int i);// bizarre, soit c'est dans le constructeur, a priori on semble d('accord pour l'enlever, l'integrer dans l=next angle (quitte à placer l'écouteur là ?))
}
