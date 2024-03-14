package src.controller;

import src.model.Entite.Knife;
import src.model.GameState;

import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;

/*
* Le FollowModeController est le controller permettant de jouer dans le "FollowMode"
* il s'agit d'un mode controlé à la souris
* Pour le moment ne fonctionne pas
*/
public class FollowModeController implements MouseListener {
    GameState game;
    public FollowModeController(GameState g) {
        game = g;
    }
    @Override
    public void mouseClicked(MouseEvent mouseEvent) {
        Knife actualKnife = game.getPlayers()[0].getKnife();
        actualKnife.launchKnife();
    }

    @Override
    public void mousePressed(MouseEvent mouseEvent) {

    }

    @Override
    public void mouseReleased(MouseEvent mouseEvent) {

    }

    @Override
    public void mouseEntered(MouseEvent mouseEvent) {

    }

    @Override
    public void mouseExited(MouseEvent mouseEvent) {

    }
}
