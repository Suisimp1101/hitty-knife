package src.view;

import javax.swing.*;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import java.awt.*;

/**
 * SoundsMenu class creates a JPanel containing sliders to adjust the volume of sound effects (SFX) and music.
 */
public class SoundsMenu extends JPanel {
    private JSlider sfxSlider; // Slider for sfx volume control
    private JSlider musicSlider; // Slider for music volume control

    /**
     * Constructs a SoundsMenu panel with SFX and Music volume sliders.
     */
    public SoundsMenu() {
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS)); // Sets the layout with vertical alignement

        // Makes the panel transparent
        setOpaque(false); 
        setBackground(new Color(0, 0, 0, 0));
    
        // Creates the slider with initial volume set to 100(default volume)
        sfxSlider = createSlider("SFX Volume", 0, 200, 100);
        musicSlider = createSlider("Music Volume", 0, 200, 100);
    
        // Adds the sliders to the panel
        add(sfxSlider);
        add(musicSlider);
    
        // Set the preferred size of the panel
        setPreferredSize(new Dimension(300, 150));
    }

   /**
     * Paints the background of the panel. Ensures the background is transparent.
     *
     * @param g the Graphics object used to paint the component.
     */
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        // Sets and fills the color of the panel to transparent
        g.setColor(new Color(0, 0, 0, 0));
        g.fillRect(0, 0, getWidth(), getHeight());
    }

    
    /**
     * Creates a JSlider with specified properties and adds a ChangeListener to adjust volume.
     *
     * @param label the text label for the slider.
     * @param min the minimum value of the slider.
     * @param max the maximum value of the slider.
     * @param initial the initial value of the slider.
     * @return the created JSlider.
     */
    private JSlider createSlider(String label, int min, int max, int initial) {
        JSlider slider = new JSlider(JSlider.HORIZONTAL, min, max, initial); // Creates a new JSlider with horizontal orientation and specified min, max, and initial values

        // Sets major and minor tick spacing
        slider.setMajorTickSpacing(10);
        slider.setMinorTickSpacing(5);

        // Disables painting of ticks and labels for the slider
        slider.setPaintTicks(false);
        slider.setPaintLabels(false); 


        // Sets the slider background to be transparent
        setSliderTransparentBackground(slider);
    
        // Creates and customize the label for the slider
        Font font = new Font("Arial", Font.BOLD, 16);
        JLabel sliderLabel = new JLabel(label, JLabel.CENTER);
        sliderLabel.setFont(font);
        sliderLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Adds the label to the panel
        add(sliderLabel);

        // Set the preferred size and alignment of the slider
        slider.setPreferredSize(new Dimension(300, 60));
        slider.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Adds the slider to the panel
        add(slider);
        
        // Add a ChangeListener to adjust the volume when the slider value changes
        slider.addChangeListener(new ChangeListener() {
            @Override
            public void stateChanged(ChangeEvent e) {
                if (slider == sfxSlider) {
                    adjustSFXVolume();
                } else if (slider == musicSlider) {
                    adjustMusicVolume();
                }
            }
        });
    
        return slider;
    }
    
    /**
     * Sets the background of a JSlider to be transparent.
     *
     * @param slider the JSlider to set the background for.
     */
    private void setSliderTransparentBackground(JSlider slider) {
        // Make the slider background transparent
        slider.setOpaque(false);
        slider.setBackground(new Color(0, 0, 0, 0));
    }

    /**
     * Adjusts the volume of all sound effects based on the SFX slider value.
     */
    private void adjustSFXVolume() {
        int volume = sfxSlider.getValue(); // Get the current value of the SFX slider
        Sounds.adjustVolumeForAllSfx((float) volume / 100); // Adjust the volume for all SFX clips
    }

    /**
     * Adjusts the volume of all sound effects based on the Music slider value.
     */    
    private void adjustMusicVolume() {
        int volume = musicSlider.getValue(); // Get the current value of the SFX slider
        Sounds.adjustVolumeForAllMusic((float) volume / 100); // Adjust the volume for all SFX clips
    }
}