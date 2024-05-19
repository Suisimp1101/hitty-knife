package src.view;

import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Polygon;
import src.model.Coord;

/**
 * TrigonometricParticle represents a particle with a triangular shape that changes size over time.
 * It implements the Particle interface.
 */
public class TrigonometricParticle implements Particle {

    // Fields
    private final int lifeTime; // Maximum lifetime of the particle
    private int age; // Current age of the particle
    private Coord pos; // Position of the particle
    private Polygon shape; // Polygon representing the shape of the particle
    private int size; // Size of the particle
    private BetterColor color; // Color of the particle
    private int randint; // Random integer used in shape generation

    /**
     * Constructs a TrigonometricParticle with the specified parameters.
     * 
     * @param life Maximum lifetime of the particle.
     * @param p    Initial position of the particle.
     * @param c    Color of the particle.
     */
    public TrigonometricParticle(int life, Coord p, BetterColor c) {
        lifeTime = life;
        age = life;
        pos = p;
        size = 15;
        color = c;
        shape = new Polygon();
        randint = (int) (Math.random() * 10);
        // Generate the shape of the particle
        for (int i = 0; i < randint; i++) {
            shape.addPoint(pos.getX() + (int) Math.round(Math.cos(i * (2 * Math.PI / randint)) * size),
                    pos.getY() + (int) Math.round(Math.sin(i * (2 * Math.PI / randint)) * size));
        }
    }

    /**
     * Checks if the particle is dead.
     * 
     * @return true if the particle's age is less than or equal to 0, false otherwise.
     */
    @Override
    public boolean isDead() {
        return (age <= 0);
    }

    /**
     * Updates the particle's age and size, and regenerates its shape.
     */
    @Override
    public void update() {
        age--;
        // Decrease size of the particle every 5 ticks
        if (age % 5 == 0 && size > 0) {
            size--;
        }
        shape.reset(); // Reset the shape of the particle
        // Regenerate the shape of the particle
        for (int i = 0; i < randint; i++) {
            shape.addPoint(pos.getX() + (int) Math.round(Math.cos(i * (2 * Math.PI / randint))) * size,
                    pos.getY() + (int) Math.round(Math.sin(i * (2 * Math.PI / randint)) * size));
        }
    }

    /**
     * Creates a clone of the particle with the specified position and color.
     * 
     * @param position New position of the particle.
     * @param col      New color of the particle.
     * @return A new TrigonometricParticle instance with the specified position and color.
     */
    @Override
    public TrigonometricParticle clone(Coord position, BetterColor col) {
        return new TrigonometricParticle(lifeTime, position, col);
    }

    /**
     * Draws the particle on the specified graphics context.
     * 
     * @param g Graphics context on which to draw the particle.
     */
    @Override
    public void draw(Graphics g) {
        g.setColor(color.getActualColor());
        ((Graphics2D) g).fill(shape);
        update();
    }
}
