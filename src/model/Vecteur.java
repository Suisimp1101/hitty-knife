package src.model;

public class Vecteur {
    private int force;
    private int direction; // = degré ou angle
    private boolean sens;
    private Coord pos;

    public Vecteur(int force1, int direction1, boolean sens1, Coord position){
        force=force1;
        direction=direction1;
        sens=sens1;
        pos=position;
    }

    public int getForce() {
        return force;
    }

    public void setForce(int force) {
        this.force = force;
    }

    public int getDirection() {
        return direction;
    }

    public void setDirection(int direction) {
        this.direction = direction;
    }
    
    public void addDirection(int direction){
        this.direction += direction;
    }

    public boolean isSens() {
        return sens;
    }

    public void setSens(boolean sens) {
        this.sens = sens;
    }

    public Coord getPos() {
        return pos;
    }

    public void setPos(Coord pos) {
        this.pos = pos;
    }
}
