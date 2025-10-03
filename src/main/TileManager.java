package main;

import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.ArrayList;

import javax.imageio.ImageIO;

public class TileManager {

	GamePanel gp;
	BufferedImage[] tileimgs;
	Tile[][] tiles;
	Map map;
	static int[] colTiles = {21, 22, 23, 38, 39, 40, 41, 42, 46, 47, 55, 56, 57, 58, 59, 64, 71, 72, 73, 74, 75, 78, 79, 80, 88, 89, 92, 93, 95,
			96, 100, 101, 105, 106, 112, 113, 116, 117, 118, 120, 121, 127, 128, 135, 136, 153, 154, 155, 156, 157, 158, 174, 
			175, 176, 177};
	static ArrayList<Tile> blockedTiles = new ArrayList<Tile>();

	public TileManager(GamePanel gp, Map m) {
		this.gp = gp;
		this.map = m;

		tileimgs = new BufferedImage[189];
		tiles = new Tile[1][1];
	}

	public void draw(Graphics2D g2) {

		for (int r = 0; r < map.getBaseMap().length; r++) {
			for (int c = 0; c < map.getBaseMap()[0].length; c++) {
				int tileNum = map.getBaseMap()[r][c];
				tiles[r][c].collision = false;
				tiles[r][c].blocked = false;
				
				//UPDATE FOR ALL COLLISION TILES
				for (int i= 0; i<colTiles.length; i++) {
					if (colTiles[i]==tileNum) tiles[r][c].collision = true;
				}
				for (int i = 0; i<blockedTiles.size(); i++) {
					if (tiles[r][c]==blockedTiles.get(i)) tiles[r][c].blocked = true;
				}
				
				if (tileNum == 0) tiles[r][c].img = tileimgs[5];
				else tiles[r][c].img = tileimgs[tileNum-1];
				tiles[r][c].worldX = c * gp.tileSize;
				tiles[r][c].worldY = r * gp.tileSize;
				tiles[r][c].screenX = tiles[r][c].worldX - gp.player.worldX + gp.player.screenX;
				tiles[r][c].screenY = tiles[r][c].worldY - gp.player.worldY + gp.player.screenY;
				tiles[r][c].hitbox.x = tiles[r][c].screenX;
				tiles[r][c].hitbox.y = tiles[r][c].screenY;
				tiles[r][c].hitbox.width = tiles[r][c].img.getWidth()*4;
				tiles[r][c].hitbox.height = tiles[r][c].img.getHeight()*4;
				if (tiles[r][c].blocked) {
					tiles[r][c].img = tileimgs[46];
					tiles[r][c].collision = true;
				}
				if (tiles[r][c].worldX + gp.tileSize > gp.player.worldX - gp.player.screenX
						&& tiles[r][c].worldX - gp.tileSize < gp.player.worldX + gp.player.screenX
						&& tiles[r][c].worldY + gp.tileSize > gp.player.worldY - gp.player.screenY
						&& tiles[r][c].worldY - gp.tileSize < gp.player.worldY + gp.player.screenY)
				if (tileNum != 0)
					g2.drawImage(tiles[r][c].img, tiles[r][c].screenX, tiles[r][c].screenY, gp.tileSize, gp.tileSize, null);
			}
		}
	}
	
	public void update() {
		for (int r = 0; r < map.getBaseMap().length; r++) {
			for (int c = 0; c < map.getBaseMap()[0].length; c++) {
				int tileNum = map.getBaseMap()[r][c];
				
				//UPDATE FOR ALL COLLISION TILES
				if (tileNum==159) tiles[r][c].collision = true;
				
				tiles[r][c].img = tileimgs[tileNum];
				tiles[r][c].worldX = c * gp.tileSize;
				tiles[r][c].worldY = r * gp.tileSize;
				tiles[r][c].screenX = tiles[r][c].worldX - gp.player.worldX + gp.player.screenX;
				tiles[r][c].screenY = tiles[r][c].worldY - gp.player.worldY + gp.player.screenY;
				tiles[r][c].hitbox.x = tiles[r][c].screenX;
				tiles[r][c].hitbox.y = tiles[r][c].screenY;
				tiles[r][c].hitbox.width = tiles[r][c].img.getWidth()*4;
				tiles[r][c].hitbox.height = tiles[r][c].img.getHeight()*4;
			}
		}
	}
	
	public void constructCall(Map m2){
		map = m2;
		tiles = new Tile[map.getBaseMap().length][map.getBaseMap()[0].length];
		for (int i = 0 ;i<tiles.length; i++) {
			for (int j = 0; j<tiles[0].length; j++) {
				tiles[i][j] = new Tile();
			}
		}
		
		try {

			for (int i = 0; i < 189; i++) {
				tileimgs[i] = ImageIO.read(getClass().getResourceAsStream("/tiles/tile (" + (i + 1) + ").png"));
			}
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		addOrigB(685);
		addOrigB(686);
		addOrigB(2080);
		addOrigB(2081);
		addOrigB(3655);
		addOrigB(3656);
		addOrigB(1502);
		addOrigB(1547);
		addOrigB(1837);
		addOrigB(1838);
		addOrigB(3142);
		addOrigB(3143);	
		addOrigB(1643);
		addOrigB(1644);		
		addOrigB(2993);
		addOrigB(2994);
		addOrigB(4478);
		addOrigB(4479);
	}
	
	private boolean isBlocked(int r, int c) {
		if (r==685 && c == 686 ||
			r==1270 && c==1271 ||
			r==1502 && c==1547 ||
			r==2080 && c==2081 ||
			r==2440 && c==2441 ||
			r==3655 && c==3656 ||
			r==3970 && c==3971)
			return true;
		return false;
			
	}
	
	private void addOrigB(int num) {
		int r; int c;
		r = num/45;
		c = num%45;
		blockedTiles.add(tiles[r][c]);
	}
}