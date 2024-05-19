package src.model;

import java.awt.*;

public class Coord {
    private int x;
    private int y;

    public Coord(int x1, int y1){
        x=x1;
        y=y1;
    }

   
    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }   
    
    @Override
    public boolean equals(Object obj){
        if (getClass() != obj.getClass()){
            return false;
        }
        Coord coordinateY = (Coord) obj;
        return (coordinateY.getX() == coordinateY.getX() && coordinateY.getY() == coordinateY.getY());
    }

    /**
     * 
     * @param coordinate the Coord object to be compared
     * @param step the gap to be tested
     * @return true if the tested object is next to this with an interval of step, false otherwise
     */
    public boolean nextTo(Coord coordinate, int step){
        return (this.getX() >= coordinate.getX()-step && this.getX() <= coordinate.getX() + step) && (this.getY() >= coordinate.getY()-step && this.getY() <= coordinate.getY()+step);
    }

    public void translate(int x, int y){
        this.x+=x;
        this.y+=y;
    }

    public void translate(Coord coordinate){
        this.x += coordinate.x;
        this.y += coordinate.y;
    }

    @Override
    public String toString(){
        return ("(" + x + "," + y + ")");
    }

    @Override
    /*
     * Function that returns a new Coord object containing the same information as the object on which it is used. 
     * This function is used to not modify a Vector using a coordinate which can be used by different objects
     */
    public Coord clone(){
        return new Coord(x, y);
    }

    /**
     * convert a Point object to a Coord object
     * @param p the Point to convert
     * @return the Coord object
     */
    public static Coord fromPoint(Point p) {
        return new Coord((int) Math.round(p.getX()), (int) Math.round(p.getY()));
    }
}  
