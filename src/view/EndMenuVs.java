package src.view;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

import src.model.GameMode;
import src.model.GameState;

public class EndMenuVs extends JPanel{
    private final ImageIcon retryIcon = new ImageIcon(Window.BASE+Window.TEXTUREPACK+"Buttons/Retry.png");
    private final ImageIcon retrySelectedIcon = new ImageIcon(Window.BASE+Window.TEXTUREPACK+"Buttons/selectedRetry.png");
    private final ImageIcon menuIcon = new ImageIcon(Window.BASE+Window.TEXTUREPACK+"Buttons/Menu.png");
    private final ImageIcon menuSelectedIcon = new ImageIcon(Window.BASE+Window.TEXTUREPACK+"Buttons/selectedMenu.png");
    private final ImageIcon exitIcon = new ImageIcon(Window.BASE+Window.TEXTUREPACK+"Buttons/exit.png");
    private final ImageIcon exitSelectedIcon = new ImageIcon(Window.BASE+Window.TEXTUREPACK+"Buttons/selectedExit.png");

    private final JLabel retry = new JLabel(retryIcon);
    private final JLabel menu = new JLabel(menuIcon);
    private final JLabel exit = new JLabel(exitIcon);

    private JLabel score1Text, score2Text, HighscoreText, winnerText;
    private Font font;
    private String winnerS;
    private int numWinner;

    public EndMenuVs(int width, int height, GameState game, int winner){
        setLayout(null);
        setPreferredSize(new Dimension(width, height));
        setVisible(true);

        numWinner = winner;

        if(winner==(-1)){
            winnerS = "Tie";
        }else{
            winnerS = "Player " + Integer.toString(winner) + " wins ! ";
        }

        EndMenuVs endVs = this;
        try{
            font= Font.createFont(Font.TRUETYPE_FONT, Thread.currentThread().getContextClassLoader().getResourceAsStream(Window.BASE+Window.TEXTUREPACK+"Fonts/upheavtt.ttf"));
            font = font.deriveFont(80.0f);
        } catch(Exception e){
            System.out.println(e.getMessage());
        }

        retry.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                Sounds.playSelectedSound();
                Sounds.playTwoPlayersSound();
                initializeGame(GameMode.VERSUS);
            }

            @Override
            public void mouseEntered(MouseEvent e) {
                retry.setIcon(retrySelectedIcon);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                retry.setIcon(retryIcon);
            }



        });

        menu.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                endVs.setVisible(false);
                Window frame = (Window) SwingUtilities.getWindowAncestor(endVs);
                frame.getContentPane().remove(endVs);
                frame.add(new StartMenu(width, height));
            }

            @Override
            public void mouseEntered(MouseEvent e) {
                menu.setIcon(menuSelectedIcon);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                menu.setIcon(menuIcon);
            }
        });

        exit.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                System.exit(0);
            }

            @Override
            public void mouseEntered(MouseEvent e) {
                exit.setIcon(exitSelectedIcon);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                exit.setIcon(exitIcon);
            }
        });  


        retry.setBounds(width/2-100, height/2 + 100, 91, 23);
        retry.setVisible(true);
        add(retry);

        menu.setBounds(width/2-100, height/2 + 140, 74, 23);
        menu.setVisible(true);
        add(menu);

        exit.setBounds(width/2-100, height/2 + 180, 74, 23);
        exit.setVisible(true);
        add(exit);



        winnerText = new JLabel(winnerS);
        if(winner == 1){
            winnerText.setForeground(Color.RED);
        }else if(winner == 2){
            winnerText.setForeground(Color.BLUE);
        }else{
            winnerText.setForeground(Color.BLACK);
        }
        if(winner == -1){
            winnerText.setBounds(800, 100, 2000, 50);
        }else{
            winnerText.setBounds(600, 100, 2000, 50);
        }
        winnerText.setFont(font);
        add(winnerText);

        score1Text = new JLabel("Player 1 score : " + Integer.toString(game.getPlayers()[0].getScore()));
        score1Text.setForeground(Color.BLACK);
        score1Text.setBounds(100, 200, 2000, 50);
        score1Text.setFont(font);
        add(score1Text);

        score2Text = new JLabel("Player 2 score : " + Integer.toString(game.getPlayers()[1].getScore()));
        score2Text.setForeground(Color.BLACK);
        score2Text.setBounds(100, 300, 2000, 50);
        score2Text.setFont(font);
        add(score2Text);

        HighscoreText = new JLabel("Highscore : " + Integer.toString(game.getMaxScore()));
        HighscoreText.setForeground(Color.BLACK);
        HighscoreText.setBounds(600, 400, 2000, 50);
        HighscoreText.setFont(font);
        add(HighscoreText);

    }

    public void initializeGame(GameMode mode) {
        setVisible(false);
        Window frame = (Window) SwingUtilities.getWindowAncestor(this);
        frame.getContentPane().remove(this);
        Board board = new Board(mode);
        frame.add(board);
        board.requestFocusInWindow();
    }

    @Override
    public void paintComponent(Graphics g){
        super.paintComponent(g);
        if(numWinner == 1){
            g.drawImage(LoadImage.endMenuVs1.getSprite(), 0, 0, null);
        }else if(numWinner == 2){
            g.drawImage(LoadImage.endMenuVs2.getSprite(), 0, 0, null);
        }else{
            g.drawImage(LoadImage.endMenuCoop.getSprite(), 0, 0, null);
        }
    }
}
