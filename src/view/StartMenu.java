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
    private final ImageIcon startIcon = new ImageIcon(Window.BASE+Window.TEXTUREPACK+"Buttons/play.png");
    private final ImageIcon startSelectedIcon = new ImageIcon(Window.BASE+Window.TEXTUREPACK+"Buttons/selectedPlay.png");

    private final ImageIcon shopIcon = new ImageIcon(Window.BASE+Window.TEXTUREPACK+"Buttons/play.png");
    private final ImageIcon shopSelectedIcon = new ImageIcon(Window.BASE+Window.TEXTUREPACK+"Buttons/selectedPlay.png");
    private final ImageIcon exitIcon = new ImageIcon(Window.BASE+Window.TEXTUREPACK+"Buttons/exit.png");
    private final ImageIcon exitSelectedIcon = new ImageIcon(Window.BASE+Window.TEXTUREPACK+"Buttons/selectedExit.png");
    private final ImageIcon soundIcon = new ImageIcon(Window.BASE+Window.TEXTUREPACK+"Buttons/Volume.png");
    private final ImageIcon soundSelectedIcon = new ImageIcon(Window.BASE+Window.TEXTUREPACK+"Buttons/SelectedVolume.png");

    private final ImageIcon texturePackIcon = new ImageIcon(Window.BASE+Window.TEXTUREPACK+"Buttons/play.png");
    private final ImageIcon texturePackSelectedIcon = new ImageIcon(Window.BASE+Window.TEXTUREPACK+"Buttons/selectedPlay.png");

    private final JLabel start = new JLabel(startIcon);

    private final JLabel shop = new JLabel(startIcon);

    private final JLabel exit = new JLabel(exitIcon);

    private final JLabel texturePack = new JLabel(texturePackIcon);

    private final JLabel soundButton = new JLabel(soundIcon);

    private final SoundsMenu soundsMenu = new SoundsMenu();

    public StartMenu(int width, int height) {
        setLayout(null);
        setPreferredSize(new Dimension(width, height));
        setVisible(true);

        start.setBounds((int)(width/2.23), (int)(height/1.69), (int)(width/14.59), (int)(height/37));
        start.setVisible(true);
        
        start.setBounds((int)(width/2.23), (int)(height/1.69), (int)(width/14.59), (int)(height/37));
        start.setVisible(true);        

        Sounds.playStartSound();
        add(start);

        shop.setBounds((int)(width/2.23), (int)(height/1.80), (int)(width/14.59), (int)(height/37));
        shop.setVisible(true);
        Sounds.playStartSound();
        add(shop);

        texturePack.setBounds((int)(width/2.23), (int)(height/1.95), (int)(width/14.59), (int)(height/37));
        texturePack.setVisible(true);
        Sounds.playStartSound();
        add(texturePack);

        exit.setBounds((int)(width/2.23), (int)(height/1.59), (int)(width/14.59), (int)(height/37));
        exit.setVisible(true);
        add(exit);

        soundButton.setBounds((int) (width / 2.4), (int) (height / 1.49), 200, 25);
        soundButton.setVisible(true);
        add(soundButton);

        soundsMenu.setBounds((int)(width/2.4), (int)(height/1.39), 200, 80);
        soundsMenu.setVisible(false);
        add(soundsMenu);

        StartMenu s = this;

        start.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                s.setVisible(false);
                Window frame = (Window) SwingUtilities.getWindowAncestor(s);
                frame.getContentPane().remove(s);
                frame.add(new SelectionMenu(width, height));
                Sounds.stopStartSound();
                Sounds.playModeSound();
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

        shop.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                s.setVisible(false);
                Window frame = (Window) SwingUtilities.getWindowAncestor(s);
                frame.getContentPane().remove(s);
                /*Board board = new Board(); // Create an instance of Board
                frame.add(board);
                board.requestFocusInWindow(); // Request focus for the Board component*/
                frame.add(new ShopMenu(width, height));
                Sounds.stopStartSound();
                Sounds.playModeSound();
            }

            @Override
            public void mouseEntered(MouseEvent e) {
                shop.setIcon(shopSelectedIcon);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                shop.setIcon(shopIcon);
            }
        });

        texturePack.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                s.setVisible(false);
                Window frame = (Window) SwingUtilities.getWindowAncestor(s);
                frame.getContentPane().remove(s);
                frame.add(new TexturePackMenu());
                Sounds.stopStartSound();
                Sounds.playModeSound();
            }

            @Override
            public void mouseEntered(MouseEvent e) {
                texturePack.setIcon(texturePackSelectedIcon);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                texturePack.setIcon(texturePackIcon);
            }
        });
        
        soundButton.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                soundsMenu.setVisible(!soundsMenu.isVisible());
            }

            @Override
            public void mouseEntered(MouseEvent e) {
                soundButton.setIcon(soundSelectedIcon);
            }

            @Override
            public void mouseExited(MouseEvent e) {
                soundButton.setIcon(soundIcon);
            }
        });
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.drawImage(LoadImage.menuPrincipal.getSprite(), 0, 0, null);
    }
}