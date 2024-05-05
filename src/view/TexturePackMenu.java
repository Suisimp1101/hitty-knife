package src.view;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.io.IOException;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;

import javax.swing.JPanel;

public class TexturePackMenu extends JPanel {

    ArrayList<Path> dirList = new ArrayList<>();

    public TexturePackMenu () {
        setVisible(true);
        setBackground(new Color(22, 34, 201));
        dirUpdate();
        printDirectories();
        addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                System.exit(0);
            }
        });
    }

    @Override
    public void paintComponent(Graphics g) { }

    public void dirUpdate() {
        dirList = new ArrayList<>();

        Path dir = Paths.get(Window.BASE);

        try (DirectoryStream<Path> stream = Files.newDirectoryStream(dir)) {
            for (Path file : stream) {
                dirList.add(file);
                System.out.println(file);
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

    /**
     * changes the current texture path and reloads all the images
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
}
