package src.view;

import java.awt.Color;
import java.awt.Graphics;
import java.util.ArrayList;
import src.model.Coord;

public class ListParticle {
    public static int red = 255;
    public static int green = 0;
    public static int blue = 0;
    private ArrayList<Particle> streak;
    private final int lifeParticles;

    public ListParticle(int life){
        streak = new ArrayList<>();
        lifeParticles = life;
    }


    public void addParticle(Coord pos){
        pos = pos.clone();
        streak.add(new TrigonometricParticle(lifeParticles, pos.clone(), new Color(red, green, blue, 40)));
    }

    public void update(){
        ArrayList<Particle> toRemove = new ArrayList<>();
        for (Particle p : streak){
            p.update();
            if (p.isDead()){
                toRemove.add(p);
            }
        }
        for (Particle p : toRemove){
            streak.remove(p);
        }
    }

    public void draw(Graphics g){
        ArrayList<Particle> toRemove = new ArrayList<>();
        for (Particle p:streak){
            p.draw(g);
            p.update();
            if (p.isDead()){
                toRemove.add(p);
            }
        }

        for (Particle p : toRemove){
            streak.remove(p);
        }
    }

}
