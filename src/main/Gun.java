package main;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionAdapter;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.ArrayList;

import javax.imageio.ImageIO;

public class Gun extends Entity {

	int gunType;
	public int magSize, currentMag, speed, cooldwn;
	private Character actor; // directly attatched to a character, the character determines its x/y and shit.
	double orbitAngle;			
	double orbitingImageX, orbitingImageY;
	private boolean attached;
	

	public Gun(int x, int y, int gunType, boolean isAttached, Character act, GamePanel g) { // change this if/when the
																							// "extend" is changed
		super(g);
		worldX = x;
		worldY = y;
		attached = isAttached;
		actor = act;
		this.gunType = gunType;
			
		// TODO Auto-generated constructor stub
		
		try {
			sprites.add(ImageIO.read(getClass().getResourceAsStream("/models/PrototypeSNIPER.png")));
			sprites.add(ImageIO.read(getClass().getResourceAsStream("/models/Shotgun.png")));
			sprites.add(ImageIO.read(getClass().getResourceAsStream("/models/AR.png")));
			sprites.add(ImageIO.read(getClass().getResourceAsStream("/models/Pistol.png")));
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		if (this.gunType == 0) {
			magSize = 4;
			currentMag = magSize;
		}
		else if (this.gunType == 1) {
			magSize = 8;
			currentMag = magSize;
		}
		else if (this.gunType == 2) {
			magSize = 20;
			currentMag = magSize;
		}
		else if (this.gunType == 3) {
			magSize = 12;
			currentMag = magSize;
		}
	}

	public void updateOrbit(int mouseX, int mouseY) {
		
	        // Calculate the angle based on the cursor position relative to the square center
	        int squareCenterX = actor.hitbox[0].x + actor.hitbox[0].width / 2;
	        int squareCenterY = actor.hitbox[0].y + actor.hitbox[0].height / 2;
	        double dx = mouseX - squareCenterX;
	        double dy = mouseY - squareCenterY;
	        orbitAngle = Math.atan2(dy, dx);
	        update();
	    }
	
	public boolean update() {
		if (this.gunType == 0) {
			magSize = 4;
		}
		else if (this.gunType == 1) {
			magSize = 8;
		}
		else if (this.gunType == 2) {
			magSize = 20;
		}
		else if (this.gunType == 3) {
			magSize = 12;
		}
		if (currentMag > magSize) currentMag = magSize;
		
		curImg = sprites.get(gunType);
		return false;
	}

		public void draw(Graphics g) {
			if(this.actor.curHealth<=0)
				return;
			Graphics2D gCopy = (Graphics2D) g;
			int centerX = this.actor.worldX - gp.player.worldX + gp.player.screenX;
			int centerY = this.actor.worldY - gp.player.worldY + gp.player.screenY;
			centerY+=80;  //figure this out why need??
			
			
			gCopy.translate(centerX, centerY);
			gCopy.rotate(orbitAngle);
			gCopy.translate(-centerX, -centerY);
			
			
	        if (Math.abs(orbitAngle)<Math.PI/2) {
	        	gCopy.drawImage(curImg, (int) centerX-20, centerY-30, curImg.getWidth(), curImg.getHeight(), gp);
	        } else if ((gp.keyH.currmouse().y > -5 || gp.keyH.currmouse().y < 5)){
	        	gCopy.drawImage(curImg, (int) centerX-20, centerY+20, curImg.getWidth(), -curImg.getHeight(), gp);
	        }
	        gCopy.translate(centerX, centerY);
	        gCopy.rotate(-orbitAngle);
	        gCopy.translate(-centerX, -centerY);
		}

}