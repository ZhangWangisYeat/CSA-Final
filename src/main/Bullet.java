package main;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.ArrayList;

import javax.imageio.ImageIO;

public class Bullet extends Entity{
	
	protected int damage;
	protected int speed; 
	protected double[] vector;      
	protected boolean good;  //player's shot or enemy. ensures enemies dont hit eachotheer+saves time checking collision
	protected int size;

	public Bullet(int x, int y, ArrayList<BufferedImage> sprts, int dam, int spd, double[] vec, TileManager t, GamePanel g, boolean go, int gunType) {
		super(g);
		worldX = x;
		worldY = y;
		sprites = sprts;
		tm = t;
		isCollision=true;
		// TODO Auto-generated constructor stub
		damage=dam;
		speed=spd;
		vector=vec;
		good = go;
		sprites = new ArrayList<BufferedImage>();
		
		if (gunType==-1) {
			size = 20;
		}
		else if (gunType==0) {
			size = 30;
			damage = 40;
		}
		else if (gunType==1) {
			size = 40;
			damage = 30;
		}
		else if (gunType==2) {
			size = 15;
			damage = 15;
		}
		else if (gunType==3) {
			size = 20;
			damage = 15;
		}
		
		for (int i = 0; i<4; i++) {
			try {
				sprites.add(ImageIO.read(getClass().getResourceAsStream("/models/bullet (" + (i+1) + ").png")));
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		
		if (gunType==0) gp.soundEffect(0);
		else if (gunType==1) gp.soundEffect(10);
		else if (gunType==2) gp.soundEffect(8);
		else if (gunType==3) gp.soundEffect(12);

		hitbox = new Rectangle[1];
		hitbox[0] = new Rectangle(5, 5, 5, 5);
		hitbox[0].x = worldX - gp.player.worldX + gp.player.screenX;
		hitbox[0].y = worldY - gp.player.worldY + gp.player.screenY;
		hitbox[0].width = size;
		hitbox[0].height = size;
	}
	
	public static double[] vectscale(double[] arr, int magntd) {
		double scdw=Math.sqrt(arr[0]*arr[0] + arr[1]*arr[1]); //scales vector down to lie on unit circle/have length of 1
		return new double[] {Math.floor(magntd*arr[0]/scdw), Math.floor(magntd*arr[1]/scdw)};
	}

	
	//https://bdragon1727.itch.io/fire-pixel-bullet-16x16 - BULLET SPRITES
	public void draw(Graphics2D gd) { 
		curImg = sprites.get(spriteCounter%4);
		gd.drawImage(curImg, worldX - tm.gp.player.worldX + tm.gp.player.screenX, worldY - tm.gp.player.worldY + tm.gp.player.screenY, size, size, null);
	}
	public boolean update() {   //boolean=true means bullet hit something(currently only checks against tiles not enemies,
		                        // also the "findCoorTile" method is dogshit, could be 100x quicker. we should  
								// try to be decently efficient all the time or atleast comment that soomething is inefficient
								// if its inefficient
		double scdw=Math.sqrt(vector[0]*vector[0] + vector[1]*vector[1]); //scales vector down to lie on unit circle/have length of 1
		this.worldX+=Math.floor(speed*vector[0]/scdw);
		this.worldY+=Math.floor(speed*vector[1]/scdw);
		
		hitbox[0].x = worldX - gp.player.worldX + gp.player.screenX;
		hitbox[0].y = worldY - gp.player.worldY + gp.player.screenY;
		
		for (Entity e: gp.AllThings) {
			if (e instanceof Character) {
				if (hitcheck((Character)e)) {
					if( (!good &&e.equals(gp.player))||(good &&!e.equals(gp.player)))
						return true;
				}
			}
		}
		if(findCoordTile(worldX-tm.gp.player.worldX+tm.gp.player.screenX, 
				worldY-tm.gp.player.worldY+tm.gp.player.screenY)!=null && findCoordTile(worldX-tm.gp.player.worldX+tm.gp.player.screenX, 
						worldY-tm.gp.player.worldY+tm.gp.player.screenY).collision) {   //very primitve method for like 100 reasons but ok for now
			return true;
		}
		return false;
	}
																												
	public boolean hitcheck(Character ch) {
		if(colE(ch)) {
			if (!(ch instanceof Enemy && this.good==false || ch instanceof Player && this.good==true))
			ch.addHealth(-this.damage);
			return true;
		}
		return false;
	}

}