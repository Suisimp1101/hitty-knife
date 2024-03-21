package src.controller;

import src.model.Entite.Knife;
import src.model.Coord;
import src.model.GameState;
import src.model.Straight;

import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.event.MouseMotionListener;

/*
* Le FollowModeController est le controller permettant de jouer dans le "FollowMode"
* il s'agit d'un mode controlé à la souris
* Pour le moment ne fonctionne pas
*/
public class FollowModeController implements MouseListener,MouseMotionListener {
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
        Knife actualKnife = game.getPlayers()[0].getKnife();
        actualKnife.launchKnife();
    }

    @Override
    public void mouseEntered(MouseEvent mouseEvent) { }

    @Override
    public void mouseExited(MouseEvent mouseEvent) { }

    @Override
    public void mouseDragged(MouseEvent mouseEvent) {
        if (!game.getPlayers()[0].getKnife().isMoving()) {
            Straight fromKnifeToMouse = new Straight(game.getPlayers()[0].getKnife().getActualPos().clone(), Coord.fromPoint(mouseEvent.getPoint()));
            int angle = fromKnifeToMouse.angleBetweenTwoStraight(new Straight(new Coord(0, 0), new Coord(1000, 0)));
            game.getPlayers()[0].getKnife().setAngle(angle);
        }
    }

    @Override
    public void mouseMoved(MouseEvent mouseEvent) {
        if (!game.getPlayers()[0].getKnife().isMoving()) {
            Straight fromKnifeToMouse = new Straight(game.getPlayers()[0].getKnife().getActualPos().clone(), Coord.fromPoint(mouseEvent.getPoint()));
            int angle = fromKnifeToMouse.angleBetweenTwoStraight(new Straight(new Coord(0, 0), new Coord(1000, 0)));
            game.getPlayers()[0].getKnife().setAngle(angle);
        }
    }
}
