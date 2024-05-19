package src.view;

import java.awt.Graphics;
import src.model.Coord;

/**
 * Represents a round particle in the game.
 */
public class RoundParticle implements Particle {
    private final int lifeTime; // The lifetime of the particle
    private int age; // The current age of the particle
    private Coord pos; // The position of the particle
    private int size; // The size of the particle
    private BetterColor color; // The color of the particle

    /**
     * Constructs a new round particle with the specified parameters.
     * 
     * @param life The lifetime of the particle.
     * @param p    The position of the particle.
     * @param c    The color of the particle.
     */
    public RoundParticle(int life, Coord p, BetterColor c) {
        lifeTime = life;
        age = life;
        pos = p;
        size = 15;
        color = c;
    }

    /**
     * Checks if the particle is dead.
     * 
     * @return true if the particle is dead, false otherwise.
     */
    @Override
    public boolean isDead() {
        return (age <= 0);
    }

    /**
     * Updates the particle's age and size.
     */
    @Override
    public void update() {
        age--;
        if (age % 5 == 0 && size > 0) {
            size--;
        }
    }

    /**
     * Creates a clone of the round particle with the specified position and color.
     * 
     * @param position The position for the cloned particle.
     * @param col      The color for the cloned particle.
     * @return A new RoundParticle instance with the specified position and color.
     */
    @Override
    public RoundParticle clone(Coord position, BetterColor col) {
        return new RoundParticle(lifeTime, position, col);
    }

    /**
     * Draws the round particle on the specified graphics context.
     * 
     * @param g The graphics context to draw on.
     */
    @Override
    public void draw(Graphics g) {
        g.setColor(color.getActualColor());
        g.fillOval(pos.getX() - size / 2, pos.getY() - (size + 5) / 2, size, size + 5);
        update();
    }
}
