package main;

import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Rectangle;
import java.io.IOException;

import javax.imageio.ImageIO;

public class Player extends Character{
	public int[] moved=new int[] {0,0};//use this so the enemy can predictively fire at you
	public final int screenX;
	public final int screenY;
	protected int cooled=-1; 
	public int reloadCool = -1;
	public int proom;
	public boolean upPressed, downPressed, leftPressed, rightPressed, spacePressed, reloadPressed;

	public Player(GamePanel gp, TileManager tmp) {
		super(gp);
		this.gp = gp;
		tm = tmp;
		screenX = gp.screenWidth/2 - gp.tileSize/2;
		screenY = gp.screenHeight/2 - gp.tileSize/2;
		defaultValues();
		gun = (new Gun(worldX, worldY, 3, false, this, gp));
		
		for (int i = 0; i<6; i++) {
			try {
				sprites.add(ImageIO.read(getClass().getResourceAsStream("/models/playerRun (" + (i+1) + ").png")));
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		for (int i = 0; i<4; i++) {
			try {
				sprites.add(ImageIO.read(getClass().getResourceAsStream("/models/playerIdle (" + (i+1) + ").png")));
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
	}
	public void defaultValues() {
		worldX = gp.tileSize*14;
		worldY = gp.tileSize*5;
		vector = new double[] {1, 0};
		action = "run";
		maxHealth = 250;
		curHealth = maxHealth;
		isAlive = true;
		isCollision = true;
	}

	public boolean update() {
		for (Room r: gp.rooms) {
			if (colE(r)) {
				proom = r.rnum;
				break;
			}
			proom = -1;
		}
		if (reloadCool==0) {
			gun.currentMag = gun.magSize;
		}
		if (curHealth < 0) return true;
		int curX = worldX;
		int curY = worldY;
		action = "run";
		if (reloadPressed)
			
		if (reloadPressed && gun.currentMag!=gun.magSize && reloadCool<0) {
			if (gun.gunType==0) gp.soundEffect(11);
			else if (gun.gunType==1) gp.soundEffect(9);
			else if (gun.gunType==2) gp.soundEffect(7);
			else if (gun.gunType==3) gp.soundEffect(7);
			reloadCool = 100;
		}
		if (upPressed && leftPressed) {
			worldX -= (5 / Math.sqrt(2));
			worldY -= (5 / Math.sqrt(2));
			moved[0]=-1;
			moved[1]=-1;
		}
		else if (upPressed && rightPressed) {
			worldX += (5 / Math.sqrt(2));
			worldY -= (5 / Math.sqrt(2));
			moved[0]=1;
			moved[1]=-1;
		}
		else if (downPressed && leftPressed) {
			worldX -= (5 / Math.sqrt(2));
			worldY += (5 / Math.sqrt(2));
			moved[0]=-1;
			moved[1]=1;
		}
		else if (downPressed && rightPressed) {
			worldX += (5 / Math.sqrt(2));
			worldY += (5 / Math.sqrt(2));
			moved[0]=1;
			moved[1]=1;
		}	
		else if (upPressed) {
			worldY-=5;
			moved[0]=0;
			moved[1]=-1;
		}
		else if (downPressed) {
			worldY+=5;
			moved[0]=0;
			moved[1]=1;
		}
		else if (leftPressed) {
			worldX-=5;
			moved[0]=-1;
			moved[1]=0;
		}
		else if (rightPressed) {
			worldX +=5;	
			moved[0]=1;
			moved[1]=0;
		}
		tm.update();
		if (curTileCol()) {
			worldX = curX;
			worldY = curY;
		}
		tm.update();
		
		if (!(upPressed || downPressed || leftPressed || rightPressed)) {
			action = "idle";
			moved[0]=0;
			moved[1]=0;
		}
		
		switch(action) {
		case "run":
			curImg = sprites.get(Entity.spriteCounter%6);
			break;
		case "idle":
			curImg = sprites.get(Entity.spriteCounter%4+6);
			break;
		}
		
		hitbox[0].x = screenX-(gp.tileSize/2)-5;
		hitbox[0].y = screenY+(gp.tileSize/2);
		hitbox[0].width = curImg.getWidth();
		hitbox[0].height = curImg.getHeight();
		if (action.equals("idle")) {
			hitbox[0].width *= 2;  
			hitbox[0].height *= 2;
		}
		hitbox[0].width *= 1.2;
		hitbox[0].height *= 1.5;
		if(spacePressed && cooled<0 && gun.currentMag > 0 && reloadCool<0) {
			double[] gunalign= Bullet.vectscale(new double[] {gp.keyH.currmouse().x, gp.keyH.currmouse().y}, 80);
		    if (gun.gunType==0) cooled = 40;
		    else if (gun.gunType==1) cooled = 30;
		    else if (gun.gunType==2) cooled = 10;
		    else if (gun.gunType==3) cooled = 20;
		    this.gun.currentMag--;
		    			//should vary based on equipped gun, but fine for now. Higher value=longer cooldown on guns like shotguns	    
		    if (gp.keyH.currmouse().x<0) {
		    	gp.AllThings.add(new Bullet(this.worldX+(int)gunalign[0], this.worldY+48+(int)gunalign[1], null, 10, 10, new double[] {Math.cos(gun.orbitAngle), Math.sin(gun.orbitAngle)}, tm, gp, true, gun.gunType));  
		    }
		    else
		    	gp.AllThings.add(new Bullet(this.worldX-16+(int)gunalign[0], this.worldY+48+(int)gunalign[1], null, 10, 10, new double[] {Math.cos(gun.orbitAngle), Math.sin(gun.orbitAngle)}, tm, gp, true, gun.gunType));
		}
		
		
		cooled--;
		reloadCool--;
		return false;
	}
	
	public void draw(Graphics2D g2) {
		if(this.curHealth>0) {
		if (curImg!=null) {
			if (gp.keyH.currmouse().x>0) {
				if (action.equals("idle")) 
					g2.drawImage(curImg, screenX-gp.tileSize, screenY, gp.tileSize*2, gp.tileSize*2, null);
				else if(action.equals("run")) 
					g2.drawImage(curImg, screenX-gp.tileSize*2, screenY-gp.tileSize*2, gp.tileSize*4, gp.tileSize*4, null); 
			}
				
			else {
				if (action.equals("idle")) 
					g2.drawImage(curImg, screenX+gp.tileSize, screenY, -gp.tileSize*2, gp.tileSize*2, null);
				else 
					g2.drawImage(curImg, screenX+gp.tileSize*2, screenY-gp.tileSize*2, -gp.tileSize*4, gp.tileSize*4, null);
			}
		}
		}
	}
	
	public boolean testNewCol(double x, double y) {
		worldX = (int)x;
		worldY = (int)y;
		if (curTileCol()) return false;
		return true;
	}
}