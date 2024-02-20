package src.model;

public class Vecteur {
    private Coord origine;
    private Coord arrive;
    private double coefDirecteur;
    private double ordonneAOrigine;

    public Vecteur(Coord or, Coord ar){
        origine = or;
        arrive = ar;
        coefDirecteur = (ar.getX() != or.getX() ? (ar.getY() - or.getY()) / (double) (ar.getX() - or.getX()) : 0); 
        ordonneAOrigine = ar.getY() - (coefDirecteur*ar.getX());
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
    
    /*
     * Calcule la valeur y de telle sorte que si x appartient au vecteur alors le vecteur (x, y) appartient aux vecteur 
     */
    public int calculY(int x){        
        return (int)Math.round((coefDirecteur*x)+ordonneAOrigine);

    }

    public int calculX(int y){
        return (coefDirecteur!=0 ? (int)Math.round((y-ordonneAOrigine)/coefDirecteur) : origine.getX());
    }

    @Override
    public String toString(){
        return origine + " -> " + arrive;
    }

    public Vecteur clone(){
        return new Vecteur(origine, arrive);
    }
}
