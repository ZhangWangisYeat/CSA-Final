package main;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.util.ArrayList;

public class UI {
	public Gun playerGun;
	public double percHealth;
	public Player player;
	private ArrayList<BufferedImage> sprites;
	public boolean gunSelect = false;
	public int x, y;
	public GamePanel gp;

	public UI(Player p, GamePanel g) {
		gp = g;
		player = p;
		playerGun = p.gun;
		percHealth = getPercHealth();
	}

	public void update() {
		playerGun = player.gun;
		percHealth = getPercHealth();
	}
	
	public void drawGunSelect(Graphics2D g2, int x, int y) {
		BufferedImage img = playerGun.curImg;
		g2.setColor(Color.gray);
		g2.drawImage(playerGun.sprites.get(0), gp.screenWidth/4-img.getWidth()*2, gp.screenHeight/4-img.getHeight()*2, img.getWidth()*4, img.getHeight()*4, null);
		g2.drawImage(playerGun.sprites.get(1), gp.screenWidth/4-img.getWidth()*2, gp.screenHeight/4*3-img.getHeight()*2, img.getWidth()*4, img.getHeight()*4, null);
		g2.drawImage(playerGun.sprites.get(2), gp.screenWidth/4*3-img.getWidth()*2, gp.screenHeight/4-img.getHeight()*2, img.getWidth()*4, img.getHeight()*4, null);
		g2.drawImage(playerGun.sprites.get(3), gp.screenWidth/4*3-img.getWidth()*2, gp.screenHeight/4*3-img.getHeight()*2, img.getWidth()*4, img.getHeight()*4, null);
		if (x<gp.screenWidth/2 && y<gp.screenHeight/2) {
			playerGun.gunType = 0;
		}
		else if (x<gp.screenWidth/2 && y>gp.screenHeight/2) {
			playerGun.gunType = 1;
		}
		else if (x>gp.screenWidth/2 && y<gp.screenHeight/2) {
			playerGun.gunType = 2;
		}
		else if (x>gp.screenWidth/2 && y>gp.screenHeight/2) {
			playerGun.gunType = 3;
		}
	}

	public void draw(Graphics2D g2) {
		g2.setColor(Color.gray);
		g2.fillRect(20, 20, 150, 50);
		g2.drawImage(playerGun.curImg, 25, 25, playerGun.curImg.getWidth()+20, playerGun.curImg.getHeight(), null);
		g2.setColor(Color.black);
		g2.fillRect(362, 700, 300, 50);
		g2.fillRect(950, 200, 50, 300);
		g2.setColor(Color.MAGENTA);
		g2.fillRect(372, 710, (int)(percHealth*280), 30);
		g2.setColor(Color.cyan);
		g2.fillRect(960, 210, 30, (int)(playerGun.currentMag*1.0/playerGun.magSize*280));
		g2.setColor(new Color(184, 115, 51));
		if (player.reloadCool>0) {
			g2.fillRect(player.screenX-30, player.screenY, 10, 20);
		}
		if (player.reloadCool>20) {
			g2.fillRect(player.screenX-15, player.screenY, 10, 20);
		}
		if (player.reloadCool>40) {
			g2.fillRect(player.screenX, player.screenY, 10, 20);
		}
		if (player.reloadCool>60) {
			g2.fillRect(player.screenX+15, player.screenY, 10, 20);
		}
		if (player.reloadCool>80) {
			g2.fillRect(player.screenX+30, player.screenY, 10, 20);
		}
		if (gunSelect) {
			drawGunSelect(g2, x, y);
		}
	}

	public double getPercHealth() {
		return (double)player.curHealth*1.0/player.maxHealth;
	}
}

//credit for art - https://karwisch.itch.io/pxui-basic