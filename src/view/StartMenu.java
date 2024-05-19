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

/**
 * class extending JPanel which shows the main menu of the game
 */
public class StartMenu extends JPanel{
    private ImageIcon startIcon;
    private ImageIcon startSelectedIcon;

    private ImageIcon shopIcon;
    private ImageIcon shopSelectedIcon;

    private ImageIcon exitIcon;
    private ImageIcon exitSelectedIcon;

    private ImageIcon soundIcon;
    private ImageIcon soundSelectedIcon;

    //creation of JLabel objects 
    private final JLabel start = new JLabel();

    private final JLabel shop = new JLabel();

    private final JLabel exit = new JLabel();

    private final JLabel soundButton = new JLabel();

    private final SoundsMenu soundsMenu = new SoundsMenu();

    private JComboBox<Path> texturePackComboBox = new JComboBox<>();

    public StartMenu(int width, int height) {
        reloadStartMenuButtons();
        setLayout(null);
        setPreferredSize(new Dimension(width, height));
        setVisible(true);

        //adds the JPanel objects created earlier
        start.setBounds((int)(width/2.23), (int)(height/1.80), (int)(width/14.59), (int)(height/37));
        start.setVisible(true);     

        Sounds.playStartSound();
        add(start);

        shop.setBounds((int)(width/2.23), (int)(height/1.69), (int)(width/14.59), (int)(height/37));
        shop.setVisible(true);
        Sounds.playStartSound();
        add(shop);

        exit.setBounds((int)(width/2.23), (int)(height/1.59), (int)(width/14.59), (int)(height/37));
        exit.setVisible(true);
        add(exit);

        soundButton.setBounds((int) (width / 2.23), (int) (height / 1.49), 200, 25);
        soundButton.setVisible(true);
        add(soundButton);

        soundsMenu.setBounds((int)(width/2.35), (int)(height/1.39), 200, 80);
        soundsMenu.setVisible(false);
        add(soundsMenu);

        StartMenu s = this;

        /**
         * adds a mouse listener for every JLabel objects
         */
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
        texturePackComboBox.removeAllItems(); //removes the elements in the comboBox and adds new ones
        Path dir = Paths.get(Window.BASE+"TexturePacks"); //keeps the texture packs folder's relative path

        ArrayList<Path> dirList = new ArrayList<>(); //creates a new list in whick all the texture packs folders are stocked except the current one 

        try (DirectoryStream<Path> stream = Files.newDirectoryStream(dir)) {
            for(Path file : stream) {
                if (file.toString().contains(getTexturePack(Window.TEXTUREPACK))) {
                    texturePackComboBox.addItem(file); //adds the current texture pack as the first element to the comboBox
                } else {
                    dirList.add(file);
                }
            }
        } catch (IOException e) {
            System.out.println("Problème à la lecture des dossiers de packs de texture (dans TexturePackMenu)");
            System.out.println(e);
        }

        for (Path file : dirList) {
            //adds all the remaining detected folders in the list to the comboBox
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
        reloadStartMenuButtons();
        repaint();
    }

    /**
     * loads or reloads the buttons' sprites
     */
    public void reloadStartMenuButtons() {
        startIcon = new ImageIcon(LoadImage.playButton.getSprite());
        startSelectedIcon = new ImageIcon(LoadImage.selectedPlayButton.getSprite());

        shopIcon = new ImageIcon(LoadImage.shopButton.getSprite());
        shopSelectedIcon = new ImageIcon(LoadImage.selectedShopButton.getSprite());

        exitIcon = new ImageIcon(LoadImage.exitButton.getSprite());
        exitSelectedIcon = new ImageIcon(LoadImage.selectedExitButton.getSprite());

        soundIcon = new ImageIcon(LoadImage.volumeButton.getSprite());
        soundSelectedIcon = new ImageIcon(LoadImage.selectedVolumeButton.getSprite());

        start.setIcon(startIcon);
        shop.setIcon(shopIcon);
        exit.setIcon(exitIcon);
        soundButton.setIcon(soundIcon);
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