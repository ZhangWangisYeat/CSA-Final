package main;

import java.util.Arrays;

import javax.swing.JButton;
import javax.swing.JFrame;

public class Driver {
	public static void main(String[] args) {
		JFrame window = new JFrame();
		window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		window.setResizable(false);
		window.setTitle("The Forsaken Gunman");
		JButton button = new JButton();
		GamePanel gamePanel = new GamePanel();
        gamePanel.setJF(window);
        window.add(gamePanel);      
		window.pack();
		window.setLocationRelativeTo(null);
		window.setVisible(true);
		
		gamePanel.startGameThread();
	}
}