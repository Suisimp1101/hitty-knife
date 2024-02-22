package src.controller;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import src.model.GameState;

public class ControllerCouteau implements KeyListener{
    GameState game;

    public ControllerCouteau(GameState g){
        game = g;
    }

    @Override
    public void keyTyped(KeyEvent e) {}

    @Override
    public void keyPressed(KeyEvent e) {
        if(e.getKeyCode() == KeyEvent.VK_SPACE){ //&& game.getCouteauActif().get(0).isRotating()){
            if (game.getCouteauActif().size()>0){
                game.getCouteauActif().get(0).launchKnife();
            }

        }
    }

    @Override
    public void keyReleased(KeyEvent e) {}
}