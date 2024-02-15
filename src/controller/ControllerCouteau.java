package src.controller;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class ControllerCouteau implements KeyListener{

    @Override
    public void keyTyped(KeyEvent e) {}

    @Override
    public void keyPressed(KeyEvent e) {
        if(e.getKeyCode() == KeyEvent.VK_SPACE){
            System.out.println("TEST");
        }
    }

    @Override
    public void keyReleased(KeyEvent e) {}
}