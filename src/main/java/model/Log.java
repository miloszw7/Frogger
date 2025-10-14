package model;

import controller.Actor;
import javafx.scene.image.Image;

/**
 * Represents a log in the game that moves across the screen.
 * This class handles the log's movement and visual representation.
 */
public class Log extends Actor {


	/**
	 * Constructs a Log object with the specified parameters.
	 *
	 * @param imageLink The link to the image representing the log.
	 * @param size      The size of the log.
	 * @param xpos      The initial x-coordinate of the log.
	 * @param ypos      The initial y-coordinate of the log.
	 * @param speed     The speed of the log.
	 */

	private double speed;
	private int size;
	private String imageLink;
	private int xpos;
	private int ypos;
	/**
	 * Updates the log's position based on its speed.
	 *
	 *
	 */
	@Override
	public void act(long now) {
		move(speed, 0);

		// Reset position if the log moves off the right side of the screen
		if (getX() > 950) {
			setX(-getWidth()); // Use the width of the log to position it off-screen
		}
		// Reset position if the log moves off the left side of the screen
		if (getX() < -getWidth()) {
			setX(600); // Position it at the right side of the screen
		}
	}

	public Log(String imageLink, int size, int xpos, int ypos, double s) {
		setImage(new Image(imageLink, size,size, true, true));
		setX(xpos);
		setY(ypos);
		speed = s;

		this.imageLink = imageLink;
		this.size = size;
		this.xpos = xpos;
		this.ypos = ypos;


	}
	/**
	 * Return the log values
	 */
	public String getImageLink() {
		return imageLink;
	}

	public int getSize() {
		return size;
	}

	public int getXpos() {
		return xpos;
	}

	public int getYpos() {
		return ypos;
	}

	public double getSpeed() {
		return speed;
	}
	public boolean getLeft() {
		return speed < 0;
	}
}
