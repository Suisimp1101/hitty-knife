package src.controller;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import src.model.GameState;
import src.view.Sounds;

/*
 * Controller for Coop and Versus mode, allows you to throw knives with a press of 'a' or 'p'
*/
public class TwoPlayerController implements KeyListener{
    GameState game;

    public TwoPlayerController(GameState g){
        game = g;
    }

    @Override
    public void keyTyped(KeyEvent e) {}

    @Override
    public void keyPressed(KeyEvent e) {
        if(e.getKeyCode() == KeyEvent.VK_A && game.getPlayers()[0].getKnife().isRotating()){
            if (game.getPlayers().length>0){
                Sounds.playKnifeThrowSound();
                game.getPlayers()[0].getKnife().launchKnife();
            }

        } else if(e.getKeyCode() == KeyEvent.VK_P && game.getPlayers()[1].getKnife().isRotating()){
            if (game.getPlayers().length>1){
                Sounds.playKnifeThrowTwoSound();
                game.getPlayers()[1].getKnife().launchKnife();
            }

        }
    }

    @Override
    public void keyReleased(KeyEvent e) {}
}