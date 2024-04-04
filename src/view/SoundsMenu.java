package src.view;

import javax.swing.*;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;
import java.awt.*;

public class SoundsMenu extends JPanel {
    private JSlider sfxSlider;
    private JSlider musicSlider;

    public SoundsMenu() {
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setOpaque(false);
        setBackground(new Color(0, 0, 0, 0));
    

        sfxSlider = createSlider("SFX Volume", 0, 200, 100);
        musicSlider = createSlider("Music Volume", 0, 200, 100);
    
        add(sfxSlider);
        add(musicSlider);
    
        setPreferredSize(new Dimension(300, 150));
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        g.setColor(new Color(0, 0, 0, 0));
        g.fillRect(0, 0, getWidth(), getHeight());
    }

    private JSlider createSlider(String label, int min, int max, int initial) {
        JSlider slider = new JSlider(JSlider.HORIZONTAL, min, max, initial);
        slider.setMajorTickSpacing(10);
        slider.setMinorTickSpacing(5);
        slider.setPaintTicks(false);
        slider.setPaintLabels(false); 
    
        setSliderTransparentBackground(slider);
    

        Font font = new Font("Arial", Font.BOLD, 16);
        JLabel sliderLabel = new JLabel(label, JLabel.CENTER);
        sliderLabel.setFont(font);
        sliderLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        add(sliderLabel);
        
        slider.setPreferredSize(new Dimension(300, 60));
        slider.setAlignmentX(Component.CENTER_ALIGNMENT);
        add(slider);
    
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
    
    private void setSliderTransparentBackground(JSlider slider) {
        slider.setOpaque(false);
        slider.setBackground(new Color(0, 0, 0, 0));
    }

    private void adjustSFXVolume() {
        int volume = sfxSlider.getValue();
        Sounds.adjustVolumeForAllSfx((float) volume / 100);
    }

    private void adjustMusicVolume() {
        int volume = musicSlider.getValue();
        Sounds.adjustVolumeForAllMusic((float) volume / 100);
    }
}