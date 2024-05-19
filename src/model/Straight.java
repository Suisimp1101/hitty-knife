package src.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;


/*
 * Class used to model a Vector composed of two points
 */
public class Straight {
    private Coord origine;
    private Coord arrive;

    public Straight(Coord or, Coord ar){
        origine = or;
        arrive = ar;
    }

    public Coord getOrigine() {
        return origine;
    }

    public void setOrigine(Coord origine) {
        this.origine = origine;
    }

    public Coord getArrive() {
        return arrive;
    }

    public void setArrive(Coord arrive) {
        this.arrive = arrive;
    }

    public Straight getVecteurInverse(){
        return new Straight(arrive, origine);
    }

    public int distance(){
        return Math.abs((arrive.getX()-origine.getX()) + (arrive.getY()-origine.getY()));
    }

    @Override
    public String toString(){
        return origine + " -> " + arrive;
    }

    /**
     * @return a copy of the current straight
     */
    public Straight clone(){
        return new Straight(origine, arrive);
    }

    /**
     * calculating the angle between the actual straight lines and the b straight
     * @param b the straight to compare
     * @return the angle between the two straight
     */
    public int angleBetweenTwoStraight(Straight b) {
        double x1 = getArrive().getX() - getOrigine().getX();
        double x2 = getArrive().getY() - getOrigine().getY();
        double y1 = b.getArrive().getX() - b.getOrigine().getX();
        double y2 = b.getArrive().getY() - b.getOrigine().getY();
        double distanceA = Math.sqrt(Math.pow(x1, 2)+Math.pow(x2, 2));
        double distanceB = Math.sqrt(Math.pow(y1, 2)+Math.pow(y2, 2));
        if (x2 < 0) {
            return (int) Math.round((0 - Math.acos(((x1 * y1 + x2 * y2) / (distanceA * distanceB))) * (180/Math.PI)));
        }
        return (int) Math.round(Math.acos((x1 * y1 + x2 * y2) / (distanceA * distanceB)) * (180/Math.PI));
    }

    /**
     * returns the list of straight
     * @param l the list to return
     */
    public static void reverseList(List<Straight> l) {
        for(int i = 0; i < l.size(); i++) {
            l.set(i, l.get(i).getVecteurInverse());
        }
        Collections.reverse(l);
    }
}
