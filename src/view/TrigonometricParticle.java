package src.view;

import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Polygon;
import src.model.Coord;

public class TrigonometricParticle implements Particle {
    private final int lifeTime;
    private int age;
    private Coord pos;
    private Polygon shape;
    private int size;
    private BetterColor color;
    private int randint;

    public TrigonometricParticle(int life, Coord p, BetterColor c){
        lifeTime=life;
        age = life;
        pos=p;
        size = 15;
        color = c;
        shape = new Polygon();
        randint = (int)(Math.random()*10);
        for (int i=0; i<randint; i++){
            shape.addPoint(pos.getX() + (int) Math.round(Math.cos(i*(2* Math.PI / randint))*size), pos.getY() + (int) Math.round(Math.sin(i*(2* Math.PI / randint))*size));
        }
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
        }
        shape.reset();
        for (int i=0; i<randint; i++){
            shape.addPoint(pos.getX() + (int) Math.round(Math.cos(i*(2* Math.PI / randint)))*size, pos.getY() + (int) Math.round(Math.sin(i*(2* Math.PI / randint))*size));
        }
        //pos.translate((int)Math.round(Math.random()*6) - 3, (int)Math.round(Math.random()*6) - 3);
    }

    @Override
    public TrigonometricParticle clone(Coord position, BetterColor col){
        return new TrigonometricParticle(lifeTime, position, col);
    }

    @Override 
    public void draw(Graphics g) {
        g.setColor(color.getActualColor());
        ((Graphics2D)g).fill(shape);
        //g.fillOval(pos.getX()-size/2, pos.getY()-(size+5)/2, size, size+5);        
        update();
    }
}
