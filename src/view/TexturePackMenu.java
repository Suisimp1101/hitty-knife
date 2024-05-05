package src.view;

import java.awt.*;
import java.awt.event.ActionEvent;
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
    private final JLabel retour = new JLabel("Retour");
    private JComboBox<Path> change = new JComboBox<>();
    private Font font;

    public TexturePackMenu () {
        setVisible(true);
        setBackground(new Color(22, 34, 201));
        setLayout(null);
        setPreferredSize(new Dimension(Board.tailleEcran.width, Board.tailleEcran.height));
        dirUpdate();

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

        change.addActionListener(
            (ActionEvent e) ->
            {
                setTexturePack((Path)change.getSelectedItem());
            }
        );  
 
        retour.setBounds((int)(width/38.4), (int)(height/1.16), width/14, (int)(height/10.8));
        add(retour);

        change.setBounds(width / 2, height / 2, 500, 30);
        add(change);
    }

    @Override
    public void paintComponent(Graphics g) {
        super.paintComponent(g);
    }

    /**
     * updates the JComboBox with all the texture packs directories
     */
    public void dirUpdate() {
        change.removeAllItems(); //on vide les éléments contenus dans le comboBox pour rajouter tous les éléments
        Path dir = Paths.get(Window.BASE+"TexturePacks"); //On garde le chemin relatif du dossier contenant les packs de textures

        ArrayList<Path> dirList = new ArrayList<>(); //on crée une liste qui conserve tous les dossiers sauf le dossier du pack actuellement utilisé

        try (DirectoryStream<Path> stream = Files.newDirectoryStream(dir)) {
            for(Path file : stream) {
                if (file.toString().contains(getTexturePack(Window.TEXTUREPACK))) {
                    change.addItem(file); //on ajoute comme premier élément le texture pack actuellement utilisé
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
            change.addItem(file);
        }
    }

    /**
     * changes the current texture path
     * @param dir the path to the new texture path
     */
    public void setTexturePack(Path dir) {
        Window.TEXTUREPACK = "TexturePacks/" + getTexturePack(dir) + "/";
        //LoadImage.reload(); à définir pour recharger toutes les textures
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
