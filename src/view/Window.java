package src.view;

import javax.swing.JFrame;

public class Window extends JFrame{
    public static String BASE = "src/ressources/";
    public static String TEXTUREPACK = "TexturePacks/PackOriginal/";
    public Window(){
        this.setExtendedState(JFrame.MAXIMIZED_BOTH); 
        this.setUndecorated(true);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.add(new StartMenu((int)Board.tailleEcran.getWidth(), (int)Board.tailleEcran.getHeight()));
        this.setVisible(true);
    }

    public static void main(String[] args) {
        Window frame = new Window();
        frame.setVisible(true);
    }
}