package src.model;

public class Vecteur {
    private Coord origine;
    private Coord arrive;

    public Vecteur(Coord or, Coord ar){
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

    public Vecteur getVecteurInverse(){
        return new Vecteur(arrive, origine);
    }

    public int distance(){
        return Math.abs((arrive.getX()-origine.getX()) + (arrive.getY()-origine.getY()));
    }
}
