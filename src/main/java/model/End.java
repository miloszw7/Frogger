package model;

import controller.Actor;
import javafx.scene.image.Image;

/**
 * Represents an end point in the game where the player can reach to win.
 * This class handles the activation state and visual representation of the end point.
 */
public class End extends Actor {
	private boolean activated = false;

	/**
	 * Constructs an End object at the specified coordinates.
	 *
	 * @param x The x-coordinate of the end point.
	 * @param y The y-coordinate of the end point.
	 */
	public End(int x, int y) {
		setX(x);
		setY(y);
		setImage(new Image("file:src/main/resources/End.png", 60, 60, true, true));
	}

	/**
	 * Activates the end point and changes its visual representation.
	 */
	public void setEnd() {
		setImage(new Image("file:src/main/resources/FrogEnd.png", 70, 70, true, true));
		activated = true;
	}

	/**
	 * Checks if the end point has been activated.
	 *
	 * @return true if activated, false otherwise.
	 */
	public boolean isActivated() {
		return activated;
	}

	/**
	 * Updates the state of the end point. Currently does nothing but can be overridden.
	 *
	 * @param now The current time in nanoseconds.
	 */
	@Override
	public void act(long now) {

	}
}
