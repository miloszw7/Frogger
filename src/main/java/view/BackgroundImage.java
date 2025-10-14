package view;

import controller.Actor;
import javafx.scene.image.Image;

/**
 * Represents a background image in the game.
 * This class handles the visual representation of the background.
 */
public class BackgroundImage extends Actor {

	private final Image image; // The background image

	/**
	 * Constructs a BackgroundImage object with the specified image link.
	 *
	 * @param imageLink The link to the image representing the background.
	 */
	public BackgroundImage(String imageLink) {
		// Create an Image object from the provided image link
		this.image = new Image(imageLink, 600, 800, true, true);
		setImage(this.image); // Set the image for the actor
	}

	/**
	 * This method is not used for background images and can be removed.
	 * If needed in the future, it can be overridden in subclasses.
	 *
	 * @param now The current time in nanoseconds.
	 */
	@Override
	public void act(long now) {
		// No action needed for static background images
	}
}
