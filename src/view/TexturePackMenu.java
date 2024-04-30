package src.view;

import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.IOException;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;

import javax.swing.*;

public class TexturePackMenu extends JPanel {

    private ArrayList<Path> dirList = new ArrayList<>();
    private final JLabel retour = new JLabel("Retour");
    private Font font;


    public TexturePackMenu () {
        setVisible(true);
        setBackground(new Color(22, 34, 201));
        setLayout(null);
        setPreferredSize(new Dimension(Board.tailleEcran.width, Board.tailleEcran.height));
        dirUpdate();
        printDirectories();

        int width = Board.tailleEcran.width;
        int height = Board.tailleEcran.height;

        try{
            font = Font.createFont(Font.TRUETYPE_FONT, Thread.currentThread().getContextClassLoader().getResourceAsStream(Window.BASE+Window.TEXTUREPACK+"Fonts/upheavtt.ttf"));
            font = font.deriveFont(80.0f);
        } catch (Exception e){
            System.out.println(e.getMessage());
        }

        TexturePackMenu menu = this;

        retour.setFont(font.deriveFont(30.0f));
        retour.setVisible(true);
        retour.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                Sounds.stopModeSound();
                menu.setVisible(false);
                Window frame = (Window) SwingUtilities.getWindowAncestor(menu);
                frame.getContentPane().remove(menu);
                frame.add(new StartMenu(width, height));
            }

            public void mouseEntered(MouseEvent e) {
                retour.setForeground(Color.GRAY);
            }

            public void mouseExited(MouseEvent e) {
                retour.setForeground(Color.BLACK);
            }
        });

        retour.setBounds((int)(width/38.4), (int)(height/1.16), width/14, (int)(height/10.8));
        add(retour);
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
    }

    public void dirUpdate() {
        dirList = new ArrayList<>();

        Path dir = Paths.get(Window.BASE+"TexturePacks");setVisible(true);

        try (DirectoryStream<Path> stream = Files.newDirectoryStream(dir)) {
            for (Path file : stream) {
                dirList.add(file);
            }
        } catch (IOException e) {
            System.out.println("Problème à la lecture des dossiers de packs de texture (dans TexturePackMenu)");
            System.out.println(e);
        }
    }

    public void printDirectories() {
        for(Path dir : dirList) {
            System.out.println(dir.getFileName());
        }
    }

    public void setTexturePack(Path dir) {
        Window.TEXTUREPACK = "TexturePacks/" + dir.toString() + "/";
        //LoadImage.reload(); à définir pour recharger toutes les textures
    }
}
