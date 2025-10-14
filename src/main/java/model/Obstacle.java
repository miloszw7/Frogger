package model;

import controller.Actor;
import javafx.scene.image.Image;

/**
 * Represents an obstacle in the game that moves across the screen.
 * This class handles the obstacle's movement and visual representation.
 */
public class Obstacle extends Actor {
	private double speed; // Speed of the obstacle

	/**
	 * Constructs an Obstacle object with the specified parameters.
	 *
	 * @param imageLink The link to the image representing the obstacle.
	 * @param xpos      The initial x-coordinate of the obstacle.
	 * @param ypos      The initial y-coordinate of the obstacle.
	 * @param speed     The speed of the obstacle.
	 * @param width     The width of the obstacle.
	 * @param height    The height of the obstacle.
	 */
	public Obstacle(String imageLink, int xpos, int ypos, double speed, int width, int height) {
		setImage(new Image(imageLink, width, height, true, true));
		setX(xpos);
		setY(ypos);
		this.speed = speed;
	}

	/**
	 * Updates the obstacle's position based on its speed.
	 *
	 * @param now The current time in nanoseconds.
	 */
	@Override
	public void act(long now) {
		move(speed, 0); // Move the obstacle horizontally

		// Reset position if the obstacle moves off the right side of the screen
		if (getX() > 600) {
			setX(-getWidth()); // Position it off-screen to the left
		}
		// Reset position if the obstacle moves off the left side of the screen
		if (getX() < -getWidth()) {
			setX(600); // Position it at the right side of the screen
		}
	}

	/**
	 * Returns the speed of the obstacle.
	 *
	 * @return The speed of the obstacle.
	 */
	public double getSpeed() {
		return speed;
	}
}
