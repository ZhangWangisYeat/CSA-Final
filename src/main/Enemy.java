package main;

import java.awt.Graphics2D;

import java.io.IOException;
import javax.imageio.ImageIO;

public class Enemy extends Character {
	private int enemyType;
	private Gun[] enemyguns; // only the player has mult guns so this should prob be in player only
	private boolean alive;
	private int trackcool; // cooldown on tracking/pathfinding.
	private ThePaths TP = new ThePaths(gp.player);
	protected int cooled = -1;
	public int room;
	private int timeAtStart;

	public int getEnemyType() {
		return enemyType;
	}

	public void setEnemyType(int enemyType) {
		this.enemyType = enemyType;
	}

	public Gun[] getEnemyguns() {
		return enemyguns;
	}

	public void setEnemyguns(Gun[] enemyguns) {
		this.enemyguns = enemyguns;
	}

	public boolean isAlive() {
		return alive;
	}

	public void setAlive(boolean alive) {
		this.alive = alive;
	}

	public Enemy(int tp, int x, int y, int h, GamePanel g, TileManager tm, int r) {
		super(x, y, h, null, tm, g); // NULL SHOULD BECOME ACTUAL SPRITES
		room = r;
		alive = true;
		enemyType = tp; // tp should correspond for gun/enemy type
		curHealth = 50;
		isCollision = true;
		gun = new Gun(worldX, worldY, tp, false, this, gp);
		gp.AllThings.add(gun);
		for (int i = 0; i < 6; i++) {
			try {
				sprites.add(ImageIO.read(getClass().getResourceAsStream("/models/rogueRun (" + (i + 1) + ").png")));
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		for (int i = 0; i < 4; i++) {
			try {
				sprites.add(ImageIO.read(getClass().getResourceAsStream("/models/rogueIdle (" + (i + 1) + ").png")));
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		// timeAtStart = (int) (Math.random() * 100);
	}

	public boolean update() {
		if ((Math.abs(this.worldX - this.gp.player.worldX) > gp.screenWidth) || Math.abs(this.worldX - this.gp.player.worldX) > gp.screenHeight)
			return false;
		// if (timeAtStart >= 0)
		// cooled = 1;
		if (curHealth < 0) {
			int rand = (int) (Math.random() * 10);
			if (rand < 3)
				gp.AllThings.add(new Item(worldX, worldY, 0, gp));
			else if (rand < 6)
				gp.AllThings.add(new Item(worldX, worldY, 1, gp));
			return true;
		}
		action = "run";

		if (cooled < -20) {
			double[] gunalign = Bullet.vectscale(new double[] { Math.cos(gun.orbitAngle), Math.sin(gun.orbitAngle) },
					80);
			cooled = 70;
			if (Math.abs(gun.orbitAngle) < Math.PI / 2) {
				gp.AllThings.add(new Bullet(this.worldX + (int) gunalign[0], this.worldY + 48 + (int) gunalign[1], null,
						10, 10, new double[] { Math.cos(gun.orbitAngle), Math.sin(gun.orbitAngle) }, tm, gp, false,
						-1));
			} else
				gp.AllThings.add(new Bullet(this.worldX - 16 + (int) gunalign[0], this.worldY + 48 + (int) gunalign[1],
						null, 10, 10, new double[] { Math.cos(gun.orbitAngle), Math.sin(gun.orbitAngle) }, tm, gp,
						false, -1));

		}
		cooled--;
		int dist = (int) Math
				.floor(Math.sqrt((gp.player.screenX - this.hitbox[0].x) * (gp.player.screenX - this.hitbox[0].x)
						+ (gp.player.screenY - this.hitbox[0].y) * (gp.player.screenY - this.hitbox[0].y)))
				/ 3; // in general, divided by speed?
		gun.updateOrbit(gp.player.screenX + gp.player.moved[0] * dist,
				gp.player.screenY + gp.player.hitbox[0].height / 2 + 20 + gp.player.moved[1] * dist);
		if (trackcool <= 0) {
			trackcool = 32;
			TP.beginsrch(worldY / 64, worldX / 64, new int[] { gp.player.worldY / 64, gp.player.worldX / 64 }); // could

			action = "run"; // this "run" signifies that this enemy should be moving now, not still.
							// but when would it ever be still?s
		}
		int curX = worldX;
		int curY = worldY;

		if (TP.moves.size() > 0) {
			worldX += 2 * TP.moves.get(0)[1];
			worldY += 2 * TP.moves.get(0)[0];
		}
		trackcool--;

		tm.update();
		if (curTileCol()) {
			worldX = curX;
			worldY = curY;
		}
		tm.update();

		switch (action) {
		case "run":
			curImg = sprites.get(Entity.spriteCounter % 6);
			break;
		case "idle":
			curImg = sprites.get(Entity.spriteCounter % 4 + 6);
			break;
		}

		hitbox[0].x = worldX - gp.player.worldX + gp.player.screenX - (gp.tileSize / 2) - 5;
		hitbox[0].y = worldY - gp.player.worldY + gp.player.screenY + (gp.tileSize / 2);
		hitbox[0].width = curImg.getWidth();
		hitbox[0].height = curImg.getHeight();
		if (action.equals("idle")) {
			hitbox[0].width *= 2;
			hitbox[0].height *= 2;
		}
		hitbox[0].width *= 1.2;
		hitbox[0].height *= 1.5;

		// if(timeAtStart>=0) timeAtStart--;
		// System.out.println(timeAtStart);
		return false;
	}

	public void draw(Graphics2D g2) {
		if ((Math.abs(this.worldX - this.gp.player.worldX) > gp.screenWidth/1.5) || Math.abs(this.worldX - this.gp.player.worldX) > gp.screenHeight/1.5)
			return;
		int screenX = worldX - gp.player.worldX + gp.player.screenX;
		int screenY = worldY - gp.player.worldY + gp.player.screenY;
		if (curImg != null) {
			if (gp.player.worldX > this.worldX) {
				if (action.equals("idle"))
					g2.drawImage(curImg, screenX - gp.tileSize, screenY, gp.tileSize * 2, gp.tileSize * 2, null);
				else if (action.equals("run"))
					g2.drawImage(curImg, screenX - gp.tileSize * 2, screenY - gp.tileSize * 2, gp.tileSize * 4,
							gp.tileSize * 4, null);
			} else {
				if (action.equals("idle"))
					g2.drawImage(curImg, screenX + gp.tileSize, screenY, -gp.tileSize * 2, gp.tileSize * 2, null);
				else
					g2.drawImage(curImg, screenX + gp.tileSize * 2, screenY - gp.tileSize * 2, -gp.tileSize * 4,
							gp.tileSize * 4, null);
			}
		}
	}

	public void move(double[] dir) {
		this.vector = dir;
		this.worldX += Math.floor(5 * dir[0]);
		this.worldY += Math.floor(5 * dir[1]); // somehow need to know there is movement for proper animation, could
												// make boolean
	}
}