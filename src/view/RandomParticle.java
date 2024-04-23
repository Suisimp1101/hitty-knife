package src.view;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.geom.Arc2D;
import java.awt.geom.QuadCurve2D;

import src.model.Coord;
import src.model.GameMode;

public class RandomParticle implements Particle {
    private final int lifeTime;
    private int age;
    private Coord pos;
    private int size;
    private BetterColor color;
    private int colored;

    public RandomParticle(int life, Coord p, BetterColor c){
        lifeTime=life;
        age = life;
        pos=p;
        size = 15;
        color = c;
        colored=0;
    }

    @Override
    public boolean isDead(){
        return (age<=0);
    }

    @Override
    public void update(){
        age--;
        if (age%5 == 0){
            size--;
            pos.translate((int)Math.round(Math.random()*10) - 5, (int)Math.round(Math.random()*10) - 5);
        }
    }

    @Override 
    public void draw(Graphics g) {
        g.setColor(color.getActualColor());
        g.fillOval(pos.getX()-size/2, pos.getY()-(size+5)/2, size, size+5);        
        update();
    }
    
}
