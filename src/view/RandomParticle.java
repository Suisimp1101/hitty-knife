package src.view;

import java.awt.Graphics;
import src.model.Coord;

public class RandomParticle implements Particle {
    private final int lifeTime;
    private int age;
    private Coord pos;
    private int size;
    private BetterColor color;

    public RandomParticle(int life, Coord p, BetterColor c){
        lifeTime=life;
        age = life;
        pos=p;
        size = 15;
        color = c;
    }

    @Override
    public boolean isDead(){
        return (age<=0);
    }

    @Override
    public void update(){
        age--;
        if (age%5 == 0 && size>0){
            size--;
            pos.translate((int)Math.round(Math.random()*10) - 5, (int)Math.round(Math.random()*10) - 5);
        }
    }

    @Override
    public RandomParticle clone(Coord position, BetterColor col){
        return new RandomParticle(lifeTime, position, col);
    }

    @Override 
    public void draw(Graphics g) {
        g.setColor(color.getActualColor());
        g.fillOval(pos.getX()-size/2, pos.getY()-(size+5)/2, size, size+5);        
        update();
    }
    
}
