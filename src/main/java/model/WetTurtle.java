package model;

import controller.Actor;
import javafx.scene.image.Image;

/**
 * Represents a wet turtle in the game that moves across the screen and animates.
 * This class handles the turtle's movement, animation, and sinking state.
 */
public class WetTurtle extends Actor {
	private Image[] turtleImages; // Array to hold turtle images for animation
	private int speed; // Speed of the turtle
	private boolean sunk; // Indicates if the turtle is sunk

	/**
	 * Constructs a WetTurtle object with the specified parameters.
	 *
	 * @param xpos The initial x-coordinate of the turtle.
	 * @param ypos The initial y-coordinate of the turtle.
	 * @param speed The speed of the turtle.
	 * @param width The width of the turtle image.
	 * @param height The height of the turtle image.
	 */
	public WetTurtle(int xpos, int ypos, int speed, int width, int height) {
		this.turtleImages = new Image[]{
				new Image("file:src/main/resources/TurtleAnimation1.png", width, height, true, true),
				new Image("file:src/main/resources/TurtleAnimation2Wet.png", width, height, true, true),
				new Image("file:src/main/resources/TurtleAnimation3Wet.png", width, height, true, true),
				new Image("file:src/main/resources/TurtleAnimation4Wet.png", width, height, true, true)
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
		int animationIndex = (int) (now / 900000000) % turtleImages.length; // Cycle through images
		setImage(turtleImages[animationIndex]); // Set the current image
		sunk = (animationIndex == 3); // Set sunk state if the last image is displayed
	}

	/**
	 * Checks if the turtle is sunk.
	 *
	 * @return true if the turtle is sunk, false otherwise.
	 */
	public boolean isSunk() {
		return sunk;
	}
}
