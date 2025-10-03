package main;

import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.ArrayList;

import javax.imageio.ImageIO;

public class Item extends Entity{
	private int whoami;             //what the item actually is (specific gun or chest or whatever)
	//public Player player;
	public boolean used;
	
	public Item(int x, int y, int whoiam, GamePanel g) {
		super(g);
		worldX = x;
		worldY = y;
		whoami=whoiam;
		//player = p;
		used = false;
		isCollision = true;
		if (whoami==0)
		for (int i = 0; i<8; i++) {
			try {
				sprites.add(ImageIO.read(getClass().getResourceAsStream("/models/potion (" + (i+1) + ").png")));
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		else if (whoami == 1)
			for (int i = 0; i<8; i++) {
				try {
					sprites.add(ImageIO.read(getClass().getResourceAsStream("/models/bigpotion (" + (i+1) + ").png")));
				} catch (IOException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
	}

	public boolean update() {
		curImg = sprites.get(Entity.spriteCounter%8);
		
		hitbox[0].x = worldX - gp.player.worldX + gp.player.screenX-(gp.tileSize);
		hitbox[0].y = worldY - gp.player.worldY + gp.player.screenY;
		hitbox[0].width = curImg.getWidth()*4;
		hitbox[0].height = curImg.getHeight()*4;
		
		if (colE(gp.player)) {
			if (whoami==0) {
				gp.player.addHealth(10);
				gp.soundEffect(4);
			}
			
			else if (whoami==1) {
				gp.player.addHealth(30);
				gp.soundEffect(4);
			}
			return true;
		}
		
		return false;
	}
	public void draw(Graphics2D g2) {
		int screenX = worldX - gp.player.worldX + gp.player.screenX;
		int screenY = worldY - gp.player.worldY + gp.player.screenY;
		if (curImg!=null) {
			g2.drawImage(curImg, screenX-gp.tileSize, screenY, gp.tileSize, gp.tileSize, null);
		}
	}
}