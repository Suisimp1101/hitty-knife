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

/**
 * class extending Jpanel which shows the EndGame screen for the coop mode
 */
public class EndMenuCoop extends JPanel{
    //add images for the buttons
    private final ImageIcon retryIcon = new ImageIcon(LoadImage.retryButton.getSprite());               
    private final ImageIcon retrySelectedIcon = new ImageIcon(LoadImage.selectedRetryButton.getSprite());
    private final ImageIcon menuIcon = new ImageIcon(LoadImage.menuButton.getSprite());
    private final ImageIcon menuSelectedIcon = new ImageIcon(LoadImage.selectedMenuButton.getSprite());
    private final ImageIcon exitIcon = new ImageIcon(LoadImage.exitButton.getSprite());
    private final ImageIcon exitSelectedIcon = new ImageIcon(LoadImage.selectedExitButton.getSprite());

    //creation of JLabel buttons
    private final JLabel retry = new JLabel(retryIcon);                                                 
    private final JLabel menu = new JLabel(menuIcon);
    private final JLabel exit = new JLabel(exitIcon);

    //creation of JLabel texts
    private JLabel scoreText, HighscoreText;                                                            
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

        //adds a mouse listener for each buttons
        retry.addMouseListener(new MouseAdapter() {                                                     
            @Override
            public void mouseClicked(MouseEvent e) {                                                    
                Sounds.playSelectedSound();                                                             
                Sounds.playTwoPlayersSound();                                                           
                initializeGame(GameMode.COOP);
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
                endCoop.setVisible(false);
                Window frame = (Window) SwingUtilities.getWindowAncestor(endCoop);
                frame.getContentPane().remove(endCoop);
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

        //adds the buttons and texts to the panel
        retry.setBounds(width/2-100, height/2 + 100, 91, 23);                              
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
        add(scoreText);                                                                                 

        HighscoreText = new JLabel("Highscore : " + Integer.toString(game.getMaxScore()));
        HighscoreText.setForeground(Color.BLACK);
        HighscoreText.setBounds(600, 300, 2000, 50);
        HighscoreText.setFont(font);
        add(HighscoreText);                                                                             

    }

    /**
     * function which initialize a new game based on the same game mode as the previous game
     * @param mode : the selected game mode
     */
    public void initializeGame(GameMode mode) {                                                         
        setVisible(false);
        Window frame = (Window) SwingUtilities.getWindowAncestor(this);
        frame.getContentPane().remove(this);
        Board board = new Board(mode);                                                                  
        frame.add(board);                                                                               
        board.requestFocusInWindow();                                                                   
    }

    /**
     * draws the background image of the menu
     */
    @Override
    public void paintComponent(Graphics g){                                                             
        super.paintComponent(g);
        g.drawImage(LoadImage.endMenuCoop.getSprite(), 0, 0, null);
    }
}
