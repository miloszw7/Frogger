package model;

import controller.Actor;
import javafx.scene.image.Image;

/**
 * Represents a turtle in the game that moves across the screen and animates.
 * This class handles the turtle's movement and visual representation.
 */
public class Turtle extends Actor {
	private Image[] turtleImages; // Array to hold turtle images for animation
	private int speed; // Speed of the turtle
	private int animationIndex; // Current index for animation frames

	/**
	 * Constructs a Turtle object with the specified parameters.
	 *
	 * @param xpos The initial x-coordinate of the turtle.
	 * @param ypos The initial y-coordinate of the turtle.
	 * @param speed The speed of the turtle.
	 * @param width The width of the turtle image.
	 * @param height The height of the turtle image.
	 */
	public Turtle(int xpos, int ypos, int speed, int width, int height) {
		this.turtleImages = new Image[]{
				new Image("file:src/main/resources/TurtleAnimation1.png", width, height, true, true),
				new Image("file:src/main/resources/TurtleAnimation2.png", width, height, true, true),
				new Image("file:src/main/resources/TurtleAnimation3.png", width, height, true, true)
		};
		setX(xpos);
		setY(ypos);
		this.speed = speed;
		setImage(turtleImages[1]); // Set initial image
	}

	/**
	 * Updates the turtle's position and handles animation.
	 *
	 * @param now The current time in nanoseconds.
	 */
	@Override
	public void act(long now) {
		updateAnimation(now);
		move(speed, 0); // Move the turtle horizontally

		// Reset position if the turtle moves off the right side of the screen
		if (getX() > 550) {
			setX(-getWidth()); // Position it off-screen to the left
		}
		// Reset position if the turtle moves off the left side of the screen
		if (getX() < -getWidth()) {
			setX(700); // Position it at the right side of the screen
		}
	}

	/**
	 * Updates the turtle's animation based on the current time.
	 *
	 * @param now The current time in nanoseconds.
	 */
	private void updateAnimation(long now) {
		animationIndex = (int) (now / 900000000) % turtleImages.length; // Cycle through images
		setImage(turtleImages[animationIndex]); // Set the current image
	}
}
