package src.model;


/*
 * Classe utilisée pour modéliser un Vecteur composé de deux points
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

    public Straight clone(){
        return new Straight(origine, arrive);
    }
}
