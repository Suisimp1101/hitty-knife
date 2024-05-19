package src.view;

import javax.swing.JFrame;

/**
 * The Window class represents the main application window.
 */
public class Window extends JFrame {
    public static String BASE = "src/ressources/"; // Base path for resources
    public static String TEXTUREPACK = "TexturePacks/PackOriginal/"; // Path for the current texture pack

    /**
     * Constructs a new Window.
     * Sets up the frame to be fullscreen, undecorated, and adds the StartMenu.
     */
    public Window() {
        this.setExtendedState(JFrame.MAXIMIZED_BOTH); // Set the window to be fullscreen
        this.setUndecorated(true); // Remove window decorations (title bar, etc.)
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Exit the application when the window is closed
        this.add(new StartMenu((int) Board.tailleEcran.getWidth(), (int) Board.tailleEcran.getHeight())); // Add the StartMenu to the window
        this.setVisible(true); // Make the window visible
    }

    /**
     * The main method to launch the application.
     * 
     * @param args Command-line arguments (not used).
     */
    public static void main(String[] args) {
        Window frame = new Window(); // Create a new instance of the Window
        frame.setVisible(true); // Make the frame visible
    }
}