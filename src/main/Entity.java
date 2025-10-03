package main;

import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;

import javax.imageio.ImageIO;
import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;

public class Entity {
	GamePanel gp;
	protected boolean isCollision;
	public int worldX, worldY;
	protected ArrayList<BufferedImage> sprites;
	protected ArrayList<Tile> touchedTiles;
	protected BufferedImage curImg;
	protected Rectangle[] hitbox;
	protected TileManager tm;
	public static int spriteCounter = 0;

	public Entity(GamePanel gpp) {
		gp = gpp;
		isCollision = false;
		worldX = 0;
		worldY = 0;
		sprites = new ArrayList<BufferedImage>();
		touchedTiles = new ArrayList<Tile>();
		try {
			curImg = ImageIO.read(getClass().getResourceAsStream("/tiles/tile (1).png"));
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		hitbox = new Rectangle[1];
		hitbox[0] = new Rectangle(worldX, worldY, curImg.getHeight(), curImg.getWidth());
	}

	public boolean isCollision() {
		return isCollision;
	}

	public void setCollision(boolean isCollision) {
		this.isCollision = isCollision;
	}

	public int getWorldX() {
		return worldX;
	}

	public void setWorldX(int worldX) {
		this.worldX = worldX;
	}

	public int getWorldY() {
		return worldY;
	}

	public void setWorldY(int worldY) {
		this.worldY = worldY;
	}

	public ArrayList<BufferedImage> getSprites() {
		return sprites;
	}

	public void setSprites(ArrayList<BufferedImage> sprites) {
		this.sprites = sprites;
	}

	public BufferedImage getCurImg() {
		return curImg;
	}

	public void setCurImg(BufferedImage curImg) {
		this.curImg = curImg;
	}

	public Rectangle[] getHitbox() {
		return hitbox;
	}

	public void setHitbox(Rectangle[] hitbox) {
		this.hitbox = hitbox;
	}

	public boolean colE(Entity e) {
		Rectangle[] rects = e.getHitbox();
		for (Rectangle dat : rects)
			for (Rectangle dis : hitbox)
				if (dis.x+dis.width >= dat.x && dis.x <= dat.x+dat.width && dis.y+dis.height>=dat.y && dis.y <= dat.y+dat.height)
		if (this.isCollision && e.isCollision()) {
			return true;
		}
		return false;
	}
	
	public boolean curTileCol() {
		checkTileList();
		for (int i = 0; i < touchedTiles.size(); i++) {
			if (touchedTiles.get(i).collision)
				return true;
		}
		return false;
	}
	
	public boolean update() {
		return false;
	}
	public void draw(Graphics2D g2) {
		
	}

	public void checkTileList() {
		touchedTiles.clear();
		int x1 = hitbox[0].x;
		int y1 = hitbox[0].y;
		int x2 = hitbox[0].x + (hitbox[0].width / 2);
		int y2 = hitbox[0].y + (hitbox[0].height / 2);
		int x3 = hitbox[0].x + hitbox[0].width;
		int y3 = hitbox[0].y + hitbox[0].height;
		touchedTilesAdder(x1, y1);
		touchedTilesAdder(x2, y1);
		touchedTilesAdder(x3, y1);
		touchedTilesAdder(x1, y2);
		touchedTilesAdder(x3, y2);
		touchedTilesAdder(x1, y3);
		touchedTilesAdder(x2, y3);
		touchedTilesAdder(x3, y3);
	}

	public Tile findCoordTile(int x, int y) {
		for (Tile[] tarr : tm.tiles) {
			for (Tile t : tarr) {
				if (x >= t.hitbox.x && x <= t.hitbox.x + t.hitbox.width && y >= t.hitbox.y
						&& y <= t.hitbox.y + t.hitbox.height)
					return t;
			}
		}
		return null;
	}

	public void touchedTilesAdder(int x, int y) {
		Tile t = findCoordTile(x, y);
		boolean real1 = true;
		for (Tile ti : touchedTiles) {
			if (t == ti)
				real1 = false;
		}
		if (real1 && t != null)
			touchedTiles.add(t);
	}

}