package src.view;

import java.awt.Color;
import java.awt.Graphics;
import src.model.Coord;

public class Particle {
    private final int lifeTime;
    private int age;
    private Coord pos;
    private int size;

    public Particle(int life, Coord p){
        lifeTime=life;
        age = life;
        pos=p;
        size = 15;
    }

    public boolean isDead(){
        return (age<=0);
    }

    public void update(){
        age--;
        if (age%5 == 0){
            size--;
        }

    }

    public void draw(Graphics g) {
        g.setColor(new Color(255, 255, 255, 40));
        g.fillOval(pos.getX()-size/2, pos.getY()-(size+5)/2, size, size+5);
        update();
    }
}
