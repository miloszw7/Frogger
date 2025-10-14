package view;

import controller.World;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;

import java.io.File;

/**
 * Represents the game stage that manages the game world.
 * This class is responsible for the game logic and interactions.
 */
public class MyStage extends World {
	private MusicPlayer musicPlayer; // Music player for background music

	/**
	 * Constructs a MyStage object and initializes the music player.
	 */
	public MyStage() {
		musicPlayer = new MusicPlayer("src/main/resources/Snake_Charmer.mp3");
	}

	/**
	 * Starts playing the background music.
	 */
	public void playMusic() {
		musicPlayer.play();
	}

	/**
	 * Stops the background music.
	 */
	public void stopMusic() {
		musicPlayer.stop();
	}

	/**
	 * This method is not used in this implementation and can be overridden in subclasses.
	 *
	 * @param now The current time in nanoseconds.
	 */
	@Override
	public void act(long now) {
		// No action needed for the stage in this implementation
	}
}

/**
 * Class responsible for playing background music.
 */
class MusicPlayer {
	private MediaPlayer mediaPlayer;

	/**
	 * Constructs a MusicPlayer with the specified music file.
	 *
	 * @param musicFile The path to the music file.
	 */
	public MusicPlayer(String musicFile) {
		Media sound = new Media(new File(musicFile).toURI().toString());
		mediaPlayer = new MediaPlayer(sound);
		mediaPlayer.setCycleCount(MediaPlayer.INDEFINITE); // Loop the music
	}

	/**
	 * Plays the music.
	 */
	public void play() {
		mediaPlayer.play();
	}

	/**
	 * Stops the music.
	 */
	public void stop() {
		mediaPlayer.stop();
	}
}
