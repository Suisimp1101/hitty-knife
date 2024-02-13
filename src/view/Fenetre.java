package src.view;

import javax.swing.JFrame;

public class Fenetre extends JFrame{
    public Fenetre(){
        this.setExtendedState(JFrame.MAXIMIZED_BOTH); 
        this.setUndecorated(true);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        //Board panel = new Board();
        //this.add(panel);
        this.add(new StartMenu(1920, 1080));
        this.setVisible(true);
    }
    

    public static void main(String[] args) {
        Fenetre frame = new Fenetre();
        frame.setVisible(true);
    }
}