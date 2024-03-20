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

public class EndMenuSolo extends JPanel{
    private final ImageIcon retryIcon = new ImageIcon(Window.BASE+"Buttons/Retry.png");
    private final ImageIcon retrySelectedIcon = new ImageIcon(Window.BASE+"Buttons/selectedRetry.png");
    private final ImageIcon menuIcon = new ImageIcon(Window.BASE+"Buttons/Menu.png");
    private final ImageIcon menuSelectedIcon = new ImageIcon(Window.BASE+"Buttons/selectedMenu.png");
    private final ImageIcon exitIcon = new ImageIcon(Window.BASE+"Buttons/exit.png");
    private final ImageIcon exitSelectedIcon = new ImageIcon(Window.BASE+"Buttons/selectedExit.png");

    private final JLabel retry = new JLabel(retryIcon);
    private final JLabel menu = new JLabel(menuIcon);
    private final JLabel exit = new JLabel(exitIcon);

    private JLabel defeatText;
    private Font font;

    public EndMenuSolo(int width, int height, GameState game){
        setLayout(null);
        setPreferredSize(new Dimension(width, height));
        setVisible(true);

        EndMenuSolo end = this;
        try{
            font= Font.createFont(Font.TRUETYPE_FONT, Thread.currentThread().getContextClassLoader().getResourceAsStream(Window.BASE+"Fonts/upheavtt.ttf"));
            font = font.deriveFont(80.0f);
        } catch(Exception e){
            System.out.println(e.getMessage());
        }

        retry.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                Sounds.playSelectedSound();
                initializeGame(game.getGameMode());
                switch(game.getGameMode()){
                    case SOLO:
                        Sounds.playLevelOneSound();;
                        break;
        
                    case COOP:
                        Sounds.playTwoPlayersSound();
                        break;
                    
                    case VERSUS:
                        Sounds.playTwoPlayersSound();
                        break;
                    
                    case FOLLOWMODE:
                        Sounds.playLevelOneSound();
                        break;
                }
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
                end.setVisible(false);
                Window frame = (Window) SwingUtilities.getWindowAncestor(end);
                frame.getContentPane().remove(end);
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

        defeatText = new JLabel("Défaite");
        defeatText.setForeground(Color.BLACK);
        defeatText.setBounds(750, 100, 2000, 40);
        defeatText.setFont(font);
        add(defeatText);

    }

    public void initializeGame(GameMode mode) {
        setVisible(false);
        Window frame = (Window) SwingUtilities.getWindowAncestor(this);
        frame.getContentPane().remove(this);
        Board board = new Board(mode); // Create an instance of Board
        frame.add(board);
        board.requestFocusInWindow(); // Request focus for the Board component
    }

    @Override
    public void paintComponent(Graphics g){
        super.paintComponent(g);
        g.drawImage(LoadImage.endMenuSolo.getSprite(), 0, 0, null);
    }

}
