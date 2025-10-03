package main;

import java.awt.Rectangle;
import java.awt.image.BufferedImage;

public class Tile {
	public BufferedImage img;
	public boolean collision = false;
	public int worldX, worldY, screenX, screenY;
	public Rectangle hitbox;
	public boolean blocked = false;
	
	public Tile() {
		super();
		hitbox = new Rectangle(0, 0, 0, 0);
	}
}