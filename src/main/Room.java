package main;

import java.awt.Rectangle;

public class Room extends Entity{
	public int rnum;
	public int width, height;
	
	public Room(int num, GamePanel gp) {
		super(gp);
		rnum = num;
		
		hitbox = new Rectangle[1];
		hitbox[0] = new Rectangle(0, 0, 1, 1);
		
		if (rnum==0) {
			worldX = gp.tileSize*4;
			worldY = gp.tileSize*2;
			width = 14;
			height = 14;
		}
		else if (rnum==1) {
			worldX = gp.tileSize*4;
			worldY = gp.tileSize*26;
			width = 14;
			height = 21;
		}
		else if (rnum==2) {
			worldX = gp.tileSize*6;
			worldY = gp.tileSize*58;
			width = 10;
			height = 24;
		}
		else if (rnum==3) {
			worldX = gp.tileSize*2;
			worldY = gp.tileSize*88;
			width = 18;
			height = 14;
		}
		else if (rnum==4) {
			worldX = gp.tileSize*31;
			worldY = gp.tileSize*27;
			width = 14;
			height = 16;
		}
		else if (rnum==5) {
			worldX = gp.tileSize*31;
			worldY = gp.tileSize*49;
			width = 14;
			height = 21;
		}
		else if (rnum==6) {
			worldX = gp.tileSize*31;
			worldY = gp.tileSize*78;
			width = 14;
			height = 21;
		}
		else if (rnum==7) {
			worldX = gp.tileSize*19;
			worldY = gp.tileSize*54;
			width = 10;
			height = 13;
		}
		else if (rnum==8) {
			worldX = gp.tileSize*19;
			worldY = gp.tileSize*80;
			width = 10;
			height = 13;
		}
		else if (rnum==9) {
			worldX = gp.tileSize*4;
			worldY = gp.tileSize*103;
			width = 39;
			height = 47;
		}
	}
	
	public boolean update() {
		hitbox[0].x = worldX - gp.player.worldX + gp.player.screenX;
		hitbox[0].y = worldY - gp.player.worldY + gp.player.screenY;
		hitbox[0].width = gp.tileSize*width;
		hitbox[0].height = gp.tileSize*height;
		
		for (Entity e: gp.AllThings) {
			if (e instanceof Enemy && ((Enemy) e).room==rnum) {
				return false;
			}
		}
		
		if (rnum<9) {
			gp.soundEffect(6);
			gp.tm.blockedTiles.remove(0);
			gp.tm.blockedTiles.remove(0);
		}
		else if (rnum==9) gp.cleared = true;
		
		return true;
	}
}