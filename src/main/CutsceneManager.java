package main;

import java.awt.AlphaComposite;
import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.event.ActionEvent;

import javax.swing.Timer;

public class CutsceneManager {
	
	GamePanel gp;
	Graphics2D g2;
	Timer timer;
	private float alpha = 255;
	
	public CutsceneManager(GamePanel g) {
		gp = g;
	}
	
	public void draw() {
		g2.setColor(new Color(255, 255, 255, alpha));
		g2.fillRect(0, 0, gp.screenWidth, gp.screenHeight);
	}
	
	public void actionPerformed(ActionEvent e) {
        alpha -= 255 * 20 / 2000; // Decrease alpha based on elapsed time
        
        if (alpha <= 0) {
            alpha = 0;
            timer.stop();
        }
        gp.stopSong();
    }
}

