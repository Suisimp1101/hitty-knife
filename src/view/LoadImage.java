package src.view;

import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.geom.AffineTransform;
import java.awt.image.AffineTransformOp;
import java.awt.image.BufferedImage;
import java.io.File;
import java.util.ArrayList;

import javax.imageio.ImageIO;

public class LoadImage {
    private String file;
    private BufferedImage sprite;
    private int imageHeight,imageWidth;
    private static final double screenWidth = Board.tailleEcran.getWidth();
    private static final double screenHeight = Board.tailleEcran.getHeight();
    private static ArrayList<LoadImage> list = new ArrayList<>();

    public LoadImage(String file, int width, int height) {
        BufferedImage temp;
        try {
            temp=ImageIO.read(new File(Window.BASE+Window.TEXTUREPACK+file));
        } catch (Exception e) {
            if(file.equals("Image/erreur.png")){
                System.exit(0);
            }
            System.out.println(e.getMessage());
            System.out.println("erreur, le chemin "+Window.BASE+Window.TEXTUREPACK+file+" est invalide, impossible de charger l'image, elle sera remplacée par une image erreur");
            temp = erreur.getSprite();
        }
        temp = resize(temp, width, height);
        sprite=temp;

        imageHeight = height;
        imageWidth = width;
        this.file = file;
        list.add(this);
    }

    public BufferedImage getSprite(){
        return sprite;
    }

    public static BufferedImage rotate(BufferedImage img, int degre){
        AffineTransform transform = new AffineTransform();
        transform.rotate(Math.toRadians(degre), img.getWidth()/2, img.getHeight()/2);
        AffineTransformOp op = new AffineTransformOp(transform, AffineTransformOp.TYPE_BILINEAR);
        img = op.filter(img, null);
        return img;
    }

    public static BufferedImage resize(BufferedImage img, int screenWidth, int screenHeight){
        if (img == null){
            try {img= ImageIO.read(new File(Window.BASE+Window.TEXTUREPACK+"Image/erreur.png"));} catch (Exception e) {System.out.println(e.getMessage());}
        }
        if (screenWidth == -1){screenWidth = img.getWidth();} 
        if (screenHeight == -1){screenHeight = img.getHeight();}

        Image tmp = img.getScaledInstance(screenWidth, screenHeight, Image.SCALE_SMOOTH);
        BufferedImage dimg = new BufferedImage(screenWidth, screenHeight, BufferedImage.TYPE_INT_ARGB);
        Graphics2D g2d = dimg.createGraphics();
        g2d.drawImage(tmp, 0, 0, null);
        g2d.dispose();

        return dimg;
    }
    
    /**
     * reloads an image
     */
    public void reloadImage() {
        try {
            sprite = ImageIO.read(new File(Window.BASE+Window.TEXTUREPACK+file));
        } catch (Exception e) {
            if(file.equals("Image/erreur.png")){
                System.out.println("il manque une ou plusieurs images, dont l'image d'erreur");
                System.exit(0);
            }
            System.out.println(e.getMessage());
            System.out.println("erreur, le chemin "+Window.BASE+Window.TEXTUREPACK+file+" est invalide, impossible de charger l'image, elle sera remplacée par une image erreur");
            sprite = erreur.getSprite();
        }
        sprite = resize(sprite, imageWidth, imageHeight);
    }

    /**
     * reloads all the images
     */
    public static void reloadAll() {
        for(int i = 0; i < list.size(); i++) {
            list.get(i).reloadImage();
        }
    }

    public static LoadImage erreur = new LoadImage("Image/erreur.png", (int)(screenWidth/6.4), (int)(screenHeight/3.6));
    public static LoadImage couteau = new LoadImage("Image/DefaultKnife.png", (int)(screenWidth/15), (int)(screenHeight/8.44));
    public static LoadImage redKnife = new LoadImage("Image/RedKnife.png", (int)(screenWidth/15),(int)(screenHeight/8.44));
    public static LoadImage blueKnife = new LoadImage("Image/BlueKnife.png", (int)(screenWidth/15),(int)(screenHeight/8.44));
    public static LoadImage lifeKnife = new LoadImage("Image/LifeKnife.png", -1, -1);
    public static LoadImage cible = new LoadImage("Image/Target.png", (int)(screenWidth/15.36), (int)(screenHeight/8.64));
    public static LoadImage blueTarget = new LoadImage("Image/BlueTarget.png", (int)(screenWidth/15.36), (int)(screenHeight/8.64));
    public static LoadImage goldenTarget = new LoadImage("Image/GoldenTarget.png", (int)(screenWidth/15.36), (int)(screenHeight/8.64));

    // Menu backgrounds
    public static LoadImage defaultBackground = new LoadImage("Image/DefaultBackground.png", (int)screenWidth, (int)screenHeight);
    public static LoadImage menuPrincipal = new LoadImage("Image/menu_principal.png", (int)(screenWidth), (int)(screenHeight));
    public static LoadImage menuSelection = new LoadImage("Image/MenuSelection.png", (int)(screenWidth), (int)(screenHeight));

    // in-game backgrounds
    public static LoadImage background1 = new LoadImage("Image/background2.png", (int)(screenWidth), (int)(screenHeight));

    // Buttons
    public static LoadImage playButton = new LoadImage("Buttons/play.png", (int)(screenWidth/26), (int)(screenHeight/47));
    public static LoadImage selectedPlayButton = new LoadImage("Buttons/selectedPlay.png", (int)(screenWidth/26), (int)(screenHeight/47));
    public static LoadImage shopButton = new LoadImage("Buttons/Shop.png", (int)(screenWidth/26), (int)(screenHeight/47));
    public static LoadImage selectedShopButton = new LoadImage("Buttons/selectedShop.png", (int)(screenWidth/26), (int)(screenHeight/47));
    public static LoadImage exitButton = new LoadImage("Buttons/exit.png", (int)(screenWidth/26), (int)(screenHeight/47));
    public static LoadImage selectedExitButton = new LoadImage("Buttons/selectedExit.png", (int)(screenWidth/26), (int)(screenHeight/47));
    public static LoadImage volumeButton = new LoadImage("Buttons/Volume.png", (int)(screenWidth/26), (int)(screenHeight/47));
    public static LoadImage selectedVolumeButton = new LoadImage("Buttons/SelectedVolume.png", (int)(screenWidth/26), (int)(screenHeight/47));
    public static LoadImage resumeButton = new LoadImage("Buttons/Resume.png", (int)(screenWidth/26), (int)(screenHeight/47));
    public static LoadImage selectedResumeButton = new LoadImage("Buttons/selectedResume.png", (int)(screenWidth/26), (int)(screenHeight/47));
    public static LoadImage retryButton = new LoadImage("Buttons/Retry.png", (int)(screenWidth/26), (int)(screenHeight/47));
    public static LoadImage selectedRetryButton = new LoadImage("Buttons/selectedRetry.png", (int)(screenWidth/26), (int)(screenHeight/47));
    public static LoadImage menuButton = new LoadImage("Buttons/Menu.png", (int)(screenWidth/26), (int)(screenHeight/47));
    public static LoadImage selectedMenuButton = new LoadImage("Buttons/selectedMenu.png", (int)(screenWidth/26), (int)(screenHeight/47));
    

    public static LoadImage soloButton = new LoadImage("Buttons/SoloButton.png", (int)(screenWidth/5.49), (int)(screenHeight/4.32));
    public static LoadImage coopButton = new LoadImage("Buttons/CoopButton.png", (int)(screenWidth/5.49), (int)(screenHeight/4.32));
    public static LoadImage versusButton = new LoadImage("Buttons/VSButton.png", (int)(screenWidth/5.49), (int)(screenHeight/4.32));
    public static LoadImage followButton = new LoadImage("Buttons/FollowButton.png", (int)(screenWidth/5.49), (int)(screenHeight/4.32));

    public static LoadImage imgBOSS1 = new LoadImage("Image/boss1.png", (int)(screenWidth/9.6),  (int)(screenHeight/5.4));
    public static LoadImage imgHeart = new LoadImage("Image/coeur.png", -1, -1);

    // end menu images
    public static LoadImage endMenuSolo = new LoadImage("Image/endscreenSolo.png", (int)(screenWidth),  (int)(screenHeight));               //image de fond de l'écran de fin du mode Solo
    public static LoadImage endMenuCoop = new LoadImage("Image/endscreenCoop.png", (int)(screenWidth),  (int)(screenHeight));               //image de fond de l'écran de fin du mode Coop
    public static LoadImage endMenuVs1 = new LoadImage("Image/endscreenVS1.png", (int)(screenWidth),  (int)(screenHeight));                   //image de fond de l'écran de fin du mode Versus
    public static LoadImage endMenuVs2 = new LoadImage("Image/endscreenVS2.png", (int)(screenWidth),  (int)(screenHeight)); 
    public static LoadImage endMenuFollow = new LoadImage("Image/endscreenFollow.png", (int)(screenWidth),  (int)(screenHeight));           //image de fond de l'écran de fin du mode Follow

    // images for the shop
    public static LoadImage shopBackground = new LoadImage("Image/shop.png", (int)(screenWidth), (int)(screenHeight));            //image de fond de la boutique
    public static LoadImage previous = new LoadImage("Buttons/previous.png", (int)(screenWidth), (int)(screenHeight));                  //image pour le bouton "prev" utilisé dans la boutique
    public static LoadImage next = new LoadImage("Buttons/next.png", (int)(screenWidth), (int)(screenHeight));                          //image pour le bouton "next" utilisé dans la boutique
    public static LoadImage randomColor = new LoadImage("Image/randomColor.png", (int)(screenWidth), (int)(screenHeight));              //images pour indiquer les couleurs des particules dans la boutique
    public static LoadImage blue = new LoadImage("Image/blue.png", (int)(screenWidth), (int)(screenHeight));
    public static LoadImage red = new LoadImage("Image/red.png", (int)(screenWidth), (int)(screenHeight));
    public static LoadImage green = new LoadImage("Image/green.png", (int)(screenWidth), (int)(screenHeight));
    public static LoadImage trigoParticle = new LoadImage("Image/trigo.png", (int)(screenWidth), (int)(screenHeight));                  //images pour indiquer les particules dans la boutique
    public static LoadImage roundParticle = new LoadImage("Image/round.png", (int)(screenWidth), (int)(screenHeight));
    public static LoadImage randomParticle = new LoadImage("Image/random.png", (int)(screenWidth), (int)(screenHeight));

}
