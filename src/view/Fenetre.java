package src.view;
import javax.swing.JFrame;

public class Fenetre extends JFrame{
    public Fenetre(){
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        Jeremie panel = new Jeremie();
        this.add(panel);
        this.pack();
    }
    

    public static void main(String[] args) {
        Fenetre frame = new Fenetre();
        frame.setVisible(true);
    }
}