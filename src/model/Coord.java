package src.model;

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
    
    public static boolean egale(Coord x, Coord y){
        return (x.getX() == y.getX() && x.getY() == y.getY());
    }

    public void translate(int x, int y){
        this.x+=x;
        this.y+=y;
    }

    public String toString(){
        return ("(" + x + "," + y + ")");
    }

    public Coord clone(){
        return new Coord(x, y);
    }
}  
