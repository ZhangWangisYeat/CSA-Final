package main;

import java.awt.image.BufferedImage;
import java.util.ArrayList;

public class Character extends Entity{
	//true is right, false is left
	protected double[] vector; 
	protected String action;
	protected int curHealth;
	protected int maxHealth;
	protected Gun gun;
	protected boolean isAlive;
	
	public Character(GamePanel g) {
		super(g);
	}
	
	public Character(int x, int y, int h, Gun gu, TileManager t, GamePanel g) {
		super(g);
		vector = new double[] {1, 0};
		worldX = x;
		worldY = y;
		gun = gu;
		maxHealth = h;
		curHealth = h;
		isAlive = true;
		tm = t;
		isCollision = true;
		action = "run";
	}
	
	public double[] getVector() {
		return vector;
	}
	public void setVector(double[] vect) {
		this.vector = vect;
	}
	public String getAction() {
		return action;
	}
	public void setAction(String action) {
		this.action = action;
	}
	public int getCurHealth() {
		return curHealth;
	}
	public void setCurHealth(int curHealth) {
		this.curHealth = curHealth;
	}
	public int getMaxHealth() {
		return maxHealth;
	}
	public void setMaxHealth(int maxHealth) {
		this.maxHealth = maxHealth;
	}
	public Gun getGun() {
		return gun;
	}
	public void setGun(Gun gun) {
		this.gun = gun;
	}
	public boolean isAlive() {
		return isAlive;
	}
	public void setAlive(boolean isAlive) {
		this.isAlive = isAlive;
	}
	
	public void addHealth(int h) {
		curHealth += h;
		if (curHealth>maxHealth) curHealth = maxHealth;
	}
	
}