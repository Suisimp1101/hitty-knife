package src.view;

import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.event.ActionEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.IOException;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;

import javax.swing.ImageIcon;
import javax.swing.JComboBox;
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
    private final ImageIcon soundSelectedIcon = new ImageIcon(Window.BASE+Window.TEXTUREPACK+"Buttons/selectedVolume.png");

    private final JLabel start = new JLabel(startIcon);

    private final JLabel shop = new JLabel(startIcon);

    private final JLabel exit = new JLabel(exitIcon);

    private final JLabel soundButton = new JLabel(soundIcon);

    private final SoundsMenu soundsMenu = new SoundsMenu();

    private JComboBox<Path> texturePackComboBox = new JComboBox<>();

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

        exit.setBounds((int)(width/2.23), (int)(height/1.59), (int)(width/14.59), (int)(height/37));
        exit.setVisible(true);
        add(exit);

        soundButton.setBounds((int) (width / 2.35), (int) (height / 1.49), 200, 25);
        soundButton.setVisible(true);
        add(soundButton);

        soundsMenu.setBounds((int)(width/2.35), (int)(height/1.39), 200, 80);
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

        dirUpdate();

        texturePackComboBox.addActionListener(
            (ActionEvent e) ->
            {
                setTexturePack((Path)texturePackComboBox.getSelectedItem());
            }
        );

        texturePackComboBox.setBounds((width / 2) - 175, (int) (height - 150), 350, 30);
        add(texturePackComboBox);
    }

    /**
     * updates the JComboBox with all the texture packs directories
     */
    public void dirUpdate() {
        texturePackComboBox.removeAllItems(); //on vide les éléments contenus dans le comboBox pour rajouter tous les éléments
        Path dir = Paths.get(Window.BASE+"TexturePacks"); //On garde le chemin relatif du dossier contenant les packs de textures

        ArrayList<Path> dirList = new ArrayList<>(); //on crée une liste qui conserve tous les dossiers sauf le dossier du pack actuellement utilisé

        try (DirectoryStream<Path> stream = Files.newDirectoryStream(dir)) {
            for(Path file : stream) {
                if (file.toString().contains(getTexturePack(Window.TEXTUREPACK))) {
                    texturePackComboBox.addItem(file); //on ajoute comme premier élément le texture pack actuellement utilisé
                } else {
                    dirList.add(file);
                }
            }
        } catch (IOException e) {
            System.out.println("Problème à la lecture des dossiers de packs de texture (dans TexturePackMenu)");
            System.out.println(e);
        }

        for (Path file : dirList) {
            //on rajoute ensuite tous les autres dossiers détectés sauvegardés dans la liste
            texturePackComboBox.addItem(file);
        }
    }

    /**
     * texturePackComboBoxs the current texture path and reloads all the images
     * @param dir the path to the new texture path
     */
    public void setTexturePack(Path dir) {
        Window.TEXTUREPACK = "TexturePacks/" + getTexturePack(dir) + "/";
        LoadImage.reloadAll();
    }

    /**
     * 
     * @param path path of a texture pack with a String
     * @return the name of the texture pack
     */
    public String getTexturePack(String path) {
        String texturePack = "";
        for(int i = path.length()-2; i > -1; i--) {
            if(path.charAt(i) == '/' || path.charAt(i) == '\\') {
                break;
            }
            texturePack = path.charAt(i) + texturePack;
        }
        return texturePack;
    }

    /**
     * 
     * @param p path of a texture pack with a Path object
     * @return the name of the texture pack
     */
    public String getTexturePack(Path p) {
        String texturePack = "";
        String path = p.toString();
        for(int i = path.length()-1; i > -1; i--) {
            if(path.charAt(i) == '/' || path.charAt(i) == '\\') {
                break;
            }
            texturePack = path.charAt(i) + texturePack;
        }
        return texturePack;
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        g.drawImage(LoadImage.menuPrincipal.getSprite(), 0, 0, null);
    }
}