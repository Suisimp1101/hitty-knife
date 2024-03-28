package src.view;

import java.awt.Graphics;
import java.util.ArrayList;

import src.model.Coord;

public class ListParticle {
    private ArrayList<Particle> streak;
    private final int lifeParticles;

    public ListParticle(int life){
        streak = new ArrayList<>();
        lifeParticles = life;
    }


    public void addParticle(Coord pos){
        pos = pos.clone();
        streak.add(new Particle(lifeParticles, pos.clone()));/* 
        pos.translate(-12, -1);
        for (int i=0; i<16; i++){
            
            pos.translate(1, 0);
        }*/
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
