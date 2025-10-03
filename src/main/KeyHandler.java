package main;

import java.awt.MouseInfo;
import java.awt.Point;
import java.awt.PointerInfo;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class KeyHandler implements KeyListener{
	
	public GamePanel gp;
	Player play;
	
	public Point currmouse() {
        Point GPP =gp.getJF().getLocationOnScreen();
        PointerInfo a = MouseInfo.getPointerInfo();
        Point p = a.getLocation();
        p.setLocation(p.x-GPP.x-gp.screenWidth/2, p.y-GPP.y-gp.screenHeight/2);
        int x = (int) p.getX();  //imprecise
        int y = (int) p.getY();      //imprecise
        return p;
    }
	
	
	public KeyHandler(GamePanel Gamer, Player p) {
		play = p;
		gp=Gamer;
	}
	
	@Override
	public void keyTyped(KeyEvent e) {
	}

	@Override
	public void keyPressed(KeyEvent e) {
		
		int code = e.getKeyCode();
		
		if (code == KeyEvent.VK_W) {
			play.upPressed = true;
		}
		if (code == KeyEvent.VK_S) {
			play.downPressed = true;
		}
		if (code == KeyEvent.VK_A) {
			play.leftPressed = true;
		}
		if (code == KeyEvent.VK_D) {
			play.rightPressed = true;
		}
		if (code == KeyEvent.VK_SPACE) {
			play.spacePressed = true;
		}
		if (code == KeyEvent.VK_R) {
			play.reloadPressed = true;
		}

	}

	@Override
	public void keyReleased(KeyEvent e) {
		
		int code = e.getKeyCode();
		
		if (code == KeyEvent.VK_W) {
			play.upPressed = false;
		}
		if (code == KeyEvent.VK_S) {
			play.downPressed = false;
		}
		if (code == KeyEvent.VK_A) {
			play.leftPressed = false;
		}
		if (code == KeyEvent.VK_D) {
			play.rightPressed = false;
		}
		if (code == KeyEvent.VK_SPACE) {
			play.spacePressed = false;
		}
		if (code == KeyEvent.VK_R) {
			play.reloadPressed = false;
		}
	}
	
}