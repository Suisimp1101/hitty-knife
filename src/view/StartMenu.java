package src.view;

import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingUtilities;

public class StartMenu extends JPanel{
    private final ImageIcon startIcon = new ImageIcon("src/ressources/Buttons/play.png");
    private final ImageIcon startSelectedIcon = new ImageIcon("src/ressources/Buttons/selectedPlay.png");
    private final ImageIcon exitIcon = new ImageIcon("src/ressources/Buttons/exit.png");
    private final ImageIcon exitSelectedIcon = new ImageIcon("src/ressources/Buttons/selectedExit.png");

    private final JLabel start = new JLabel(startIcon);
    private final JLabel exit = new JLabel(exitIcon);

    public StartMenu(int width, int height) {
        setLayout(null);
        setPreferredSize(new Dimension(width, height));
        setVisible(true);

        start.setBounds(width/2-100, height/2 + 100, 74, 23);
        start.setVisible(true);
        Sounds.playStartSound();
        add(start);

        exit.setBounds(width/2-100, height/2 + 140, 69, 25);
        exit.setVisible(true);
        add(exit);

        StartMenu s = this;

        start.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                s.setVisible(false);
                Window frame = (Window) SwingUtilities.getWindowAncestor(s);
                frame.getContentPane().remove(s);
                /*Board board = new Board(); // Create an instance of Board
                frame.add(board);
                board.requestFocusInWindow(); // Request focus for the Board component*/
                frame.add(new SelectionMenu(width, height));
                Sounds.stopStartSound();
                Sounds.playSelectSound();
            }

            @Override
            public void mouseEntered(MouseEvent e) {
                start.setIcon(startSelectedIcon);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                start.setIcon(startIcon);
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
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.drawImage(LoadImage.menuPrincipal.getSprite(), 0, 0, null);
    }
}

