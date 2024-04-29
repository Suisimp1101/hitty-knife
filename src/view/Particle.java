package src.view;

import java.awt.Graphics;

public interface Particle {
    boolean isDead();
    void update();
    void draw(Graphics g);
}
