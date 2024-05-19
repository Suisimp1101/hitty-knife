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

public class EndMenuCoop extends JPanel{
    private final ImageIcon retryIcon = new ImageIcon(LoadImage.retryButton.getSprite());               //add images for the buttons
    private final ImageIcon retrySelectedIcon = new ImageIcon(LoadImage.selectedRetryButton.getSprite());
    private final ImageIcon menuIcon = new ImageIcon(LoadImage.menuButton.getSprite());
    private final ImageIcon menuSelectedIcon = new ImageIcon(LoadImage.selectedMenuButton.getSprite());
    private final ImageIcon exitIcon = new ImageIcon(LoadImage.exitButton.getSprite());
    private final ImageIcon exitSelectedIcon = new ImageIcon(LoadImage.selectedExitButton.getSprite());

    private final JLabel retry = new JLabel(retryIcon);                                                 //creation of buttons
    private final JLabel menu = new JLabel(menuIcon);
    private final JLabel exit = new JLabel(exitIcon);

    private JLabel scoreText, HighscoreText;                                                            //creation of texts
    private Font font;

    public EndMenuCoop(int width, int height, GameState game){
        setLayout(null);
        setPreferredSize(new Dimension(width, height));
        setVisible(true);

        EndMenuCoop endCoop = this;
        try{
            font= Font.createFont(Font.TRUETYPE_FONT, Thread.currentThread().getContextClassLoader().getResourceAsStream(Window.BASE+Window.TEXTUREPACK+"Fonts/upheavtt.ttf"));
            font = font.deriveFont(80.0f);
        } catch(Exception e){
            System.out.println(e.getMessage());
        }

        retry.addMouseListener(new MouseAdapter() {                                                     //detect any mouse action
            @Override
            public void mouseClicked(MouseEvent e) {                                                    //launch the Coop game mode when clicked
                Sounds.playSelectedSound();                                                             //play the "selected" sound
                Sounds.playTwoPlayersSound();                                                           //play the Coop mode music
                initializeGame(GameMode.COOP);
            }

            @Override
            public void mouseEntered(MouseEvent e) {                                                    //when the cursor is on the button, change the button's image to its "selected" version
                retry.setIcon(retrySelectedIcon);
            }

            @Override
            public void mouseExited(MouseEvent e) {                                                     //when the cursor leaves the button, change the button's image to its normal version
                retry.setIcon(retryIcon);
            }



        });

        menu.addMouseListener(new MouseAdapter() {                                                      //detect any mouse action
            @Override
            public void mouseClicked(MouseEvent e) {                                                    //close the actual menu and create a main menu when clicked
                endCoop.setVisible(false);
                Window frame = (Window) SwingUtilities.getWindowAncestor(endCoop);
                frame.getContentPane().remove(endCoop);
                frame.add(new StartMenu(width, height));                                                //add the the main menu to the frame
            }

            @Override
            public void mouseEntered(MouseEvent e) {                                                    //when the cursor is on the button, change the button's image to its "selected" version
                menu.setIcon(menuSelectedIcon);
            }

            @Override
            public void mouseExited(MouseEvent e) {                                                     //when the cursor leaves the button, change the button's image to its normal version
                menu.setIcon(menuIcon);
            }
        });

        exit.addMouseListener(new MouseAdapter() {                                                      //detect any mouse action
            @Override
            public void mouseClicked(MouseEvent e) {                                                    //exit the game when clicked
                System.exit(0);
            }

            @Override
            public void mouseEntered(MouseEvent e) {                                                    //when the cursor is on the button, change the button's image to its "selected" version
                exit.setIcon(exitSelectedIcon);
            }

            @Override
            public void mouseExited(MouseEvent e) {                                                     //when the cursor leaves the button, change the button's image to its normal version
                exit.setIcon(exitIcon);
            }
        });  


        retry.setBounds(width/2-100, height/2 + 100, 91, 23);                              //set the button's size and add it to the Panel
        retry.setVisible(true);
        add(retry);                                                                                     

        menu.setBounds(width/2-100, height/2 + 140, 74, 23);
        menu.setVisible(true);
        add(menu);                                                                                      

        exit.setBounds(width/2-100, height/2 + 180, 74, 23);
        exit.setVisible(true);
        add(exit);                                                                                      

        scoreText = new JLabel("Votre score : " + Integer.toString(game.getTotalScore()));
        scoreText.setForeground(Color.BLACK);
        scoreText.setBounds(600, 200, 2000, 50);
        scoreText.setFont(font);
        add(scoreText);                                                                                 //add the score to the Panel

        HighscoreText = new JLabel("Highscore : " + Integer.toString(game.getMaxScore()));
        HighscoreText.setForeground(Color.BLACK);
        HighscoreText.setBounds(600, 300, 2000, 50);
        HighscoreText.setFont(font);
        add(HighscoreText);                                                                             //add the highscore to the Panel

    }

    public void initializeGame(GameMode mode) {                                                         //initialize a new game when the Retry button is clicked
        setVisible(false);
        Window frame = (Window) SwingUtilities.getWindowAncestor(this);
        frame.getContentPane().remove(this);
        Board board = new Board(mode);                                                                  //create an instance of Board
        frame.add(board);                                                                               //add the Board to the frame
        board.requestFocusInWindow();                                                                   //request focus on the Board's component
    }

    @Override
    public void paintComponent(Graphics g){                                                             //paint the background for the menu
        super.paintComponent(g);
        g.drawImage(LoadImage.endMenuCoop.getSprite(), 0, 0, null);
    }
}
