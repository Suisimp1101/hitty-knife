package src.view;
import java.awt.Dimension;

import javax.swing.JFrame;

public class Fenetre extends JFrame{
    public Fenetre(){
        this.setExtendedState(JFrame.MAXIMIZED_BOTH); 
        this.setUndecorated(true);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        Jeremie panel = new Jeremie();
        this.add(panel);
        this.setVisible(true);
    }
    

    public static void main(String[] args) {
        Fenetre frame = new Fenetre();
        frame.setVisible(true);
    }
}