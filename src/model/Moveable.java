package src.model;


public interface Moveable {
    void init();  // init neutre
    void move(); // fait les deux
    
    int getActualRotation();
    int getActualPosition();

    
    //centre, question... appele le move, envisage qu'il ne soit pas void
    // moveAngle + pos ?
    // idem pour nextangle, le nom doit ressembler

    void reset(); // reverse ?
    void negateRotation(); // trouver un nom de mp=ême nature


    //void addRotation();
    void stopRotation();
    void startRotation();
    // idem pour position
    boolean isRotating();
    // idem pour moving

    void setAngle(int i); // mode follow
// alors il faut un setPos
// discuter vav de init ?



    int getRotationSpeed(); // utily=té ??
    void setRotationSpeed(int i);
       
}
