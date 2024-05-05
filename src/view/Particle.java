package src.view;

import java.awt.Graphics;

import src.model.Coord;

public interface Particle {
    boolean isDead();
    void update();
    void draw(Graphics g);
    Particle clone(Coord pos, BetterColor color);
}
