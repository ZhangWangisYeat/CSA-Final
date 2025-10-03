package main;

import java.io.IOException;
import java.net.URL;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.LineUnavailableException;
import javax.sound.sampled.UnsupportedAudioFileException;

public class Sound {
	private Clip clip;
	private URL soundURL[] = new URL[20];
	
	public Sound() {
		soundURL[0] = getClass().getResource("/audio/heat-vision.wav");
		soundURL[1] = getClass().getResource("/audio/Creo - Exosphere.wav");
		soundURL[2] = getClass().getResource("/audio/Creo - Rock Thing.wav");
		soundURL[3] = getClass().getResource("/audio/Creo - Nautilus.wav");
		soundURL[4] = getClass().getResource("/audio/healthUp.wav");
		soundURL[5] = getClass().getResource("/audio/losegame.wav");
		soundURL[6] = getClass().getResource("/audio/OpenGate.wav");
		soundURL[7] = getClass().getResource("/audio/ARReload.wav");
		soundURL[8] = getClass().getResource("/audio/ARShoot.wav");
		soundURL[9] = getClass().getResource("/audio/ShotgunReload.wav");
		soundURL[10] = getClass().getResource("/audio/ShotgunShoot.wav");
		soundURL[11] = getClass().getResource("/audio/SniperReload.wav");
		soundURL[12] = getClass().getResource("/audio/PistolShoot.wav");
	}
	
	public void createClip(int i) {
		try {
			AudioInputStream ais = AudioSystem.getAudioInputStream(soundURL[i]);
			clip = AudioSystem.getClip();
			clip.open(ais);
		} catch (UnsupportedAudioFileException | IOException | LineUnavailableException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}
	
	public void play() {
		clip.start();
	}
	
	public void loop() {
		clip.loop(Clip.LOOP_CONTINUOUSLY);
	}
	
	public void stop() {
		clip.stop();
	}
	
	
}