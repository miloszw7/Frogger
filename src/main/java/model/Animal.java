package model;

import controller.Actor;
import javafx.scene.image.Image;
import javafx.scene.input.KeyCode;

import java.util.ArrayList;

/**
 * Represents an animal in the game that can move and interact with obstacles.
 * The animal can be controlled using keyboard inputs and has various states
 * related to movement, scoring, and interactions with other game elements.
 */
public class Animal extends Actor {
	private static final double MOVEMENT = 13.3333333 * 2; // Movement speed for vertical movement
	private static final double MOVEMENT_X = 10.666666 * 2; // Movement speed for horizontal movement
	private static final int IMG_SIZE = 40; // Size of the animal image
	private static final double INITIAL_Y_POSITION = 679.8 + MOVEMENT; // Initial Y position of the animal

	private Image[] images; // Array to hold different images for the animal
	private int points = 0; // Points scored by the animal
	private int end = 0; // Counter for end interactions
	private boolean second = false; // Toggle for animation frames
	private boolean noMove = false; // Flag to prevent movement
	private boolean carDeath = false; // Flag for car collision
	private boolean waterDeath = false; // Flag for water death
	private boolean stop = false; // Flag to indicate if the game should stop
	public boolean changeScore = false; // Flag to indicate if the score has changed
	private int carD = 0; // Counter for car death animation frames
	private double w = 800; // Variable to track the Y position for scoring
	private ArrayList<End> inter = new ArrayList<>(); // List to hold End objects for interactions

	/**
	 * Constructs an Animal object with the specified image link.
	 * Initializes the animal's position and loads its images.
	 *
	 * @param imageLink The link to the image representing the animal.
	 */
	public Animal(String imageLink) {
		setImage(new Image(imageLink, IMG_SIZE, IMG_SIZE, true, true));
		setX(300);
		setY(INITIAL_Y_POSITION);
		loadImages();
		setupKeyHandlers();
	}

	/**
	 * Loads the images for the animal's different states (moving and jumping).
	 */
	private void loadImages() {
		images = new Image[8];
		images[0] = new Image("file:src/main/resources/froggerUp.png", IMG_SIZE, IMG_SIZE, true, true);
		images[1] = new Image("file:src/main/resources/froggerLeft.png", IMG_SIZE, IMG_SIZE, true, true);
		images[2] = new Image("file:src/main/resources/froggerDown.png", IMG_SIZE, IMG_SIZE, true, true);
		images[3] = new Image("file:src/main/resources/froggerRight.png", IMG_SIZE, IMG_SIZE, true, true);
		images[4] = new Image("file:src/main/resources/froggerUpJump.png", IMG_SIZE, IMG_SIZE, true, true);
		images[5] = new Image("file:src/main/resources/froggerLeftJump.png", IMG_SIZE, IMG_SIZE, true, true);
		images[6] = new Image("file:src/main/resources/froggerDownJump.png", IMG_SIZE, IMG_SIZE, true, true);
		images[7] = new Image("file:src/main/resources/froggerRightJump.png", IMG_SIZE, IMG_SIZE, true, true);
	}

	/**
	 * Sets up key event handlers for the animal's movement.
	 * Handles both key press and key release events.
	 */
	private void setupKeyHandlers() {
		setOnKeyPressed(event -> {
			if (!noMove) {
				handleKeyPress(event.getCode());
			}
		});
		setOnKeyReleased(event -> {
			if (!noMove) {
				handleKeyRelease(event.getCode());
			}
		});
	}
	/**
	 * Handles key press events to move the animal and change its image.

	 * @param code The key code of the pressed key.
	 */
	private void handleKeyPress(KeyCode code) {
		switch (code) {
			case W:
				move(0, MOVEMENT);
				setImage(second ? images[0] : images[4]);
				break;
			case A:
				move(MOVEMENT_X, 0);
				setImage(second ? images[1] : images[5]);
				break;
			case S:
				move(0, -MOVEMENT);
				setImage(second ? images[2] : images[6]);
				break;
			case D:
				move(-MOVEMENT_X, 0);
				setImage(second ? images[3] : images[7]);
				break;
		}
		second = !second; // Toggle the animation frame
	}

	/**
	 * Handles key release events to update the animal's state and score.
	 *
	 * @param code The key code of the released key.
	 */
	private void handleKeyRelease(KeyCode code) {
		if (code == KeyCode.W && getY() < w) {
			changeScore = true; // Mark that the score has changed
			w = getY(); // Update the Y position for scoring
			points += 10; // Increment points
		}
		moveBasedOnKeyRelease(code); // Move the animal based on the released key
	}

	/**
	 * Moves the animal based on the released key.
	 *
	 * @param code The key code of the released key.
	 */
	private void moveBasedOnKeyRelease(KeyCode code) {
		switch (code) {
			case W:
				move(0, MOVEMENT);
				setImage(images[0]);
				break;
			case A:
				move(MOVEMENT_X, 0);
				setImage(images[1]);
				break;
			case S:
				move(0, -MOVEMENT);
				setImage(images[2]);
				break;
			case D:
				move(-MOVEMENT_X, 0);
				setImage(images[3]);
				break;
		}
	}

	/**
	 * Updates the animal's state and checks for interactions with obstacles.
	 *
	 * @param now The current time in nanoseconds.
	 */
	@Override
	public void act(long now) {
		checkBounds(); // Check if the animal is within the game bounds
		handleCarDeath(now); // Check for car collision
		handleWaterDeath(now); // Check for water death
		handleMovement(); // Handle movement based on interactions
	}

	/**
	 * Checks if the animal is within the game bounds and resets its position if out of bounds.
	 */
	private void checkBounds() {
		if (getY() < 0 || getY() > 734) {
			resetPosition(); // Reset position if out of vertical bounds
		}
		if (getX() < 0) {
			move(MOVEMENT * 2, 0); // Move back into bounds if out of left bounds
		}
		if (getX() > 600) {
			move(-MOVEMENT * 2, 0); // Move back into bounds if out of right bounds
		}
	}

	/**
	 * Resets the animal's position to the initial starting point.
	 */
	private void resetPosition() {
		setX(300);
		setY(INITIAL_Y_POSITION);
	}

	/**
	 * Handles the death state of the animal when it collides with a car.
	 *
	 * @param now The current time in nanoseconds.
	 */
	private void handleCarDeath(long now) {
		if (carDeath) {
			noMove = true; // Prevent movement during death animation
			if ((now) % 11 == 0) {
				carD++; // Increment death animation frame
			}
			if (carD < 4) {
				setImage(new Image("file:src/main/resources/cardeath" + (carD + 1) + ".png", IMG_SIZE, IMG_SIZE, true, true));
			} else {
				resetAfterDeath(); // Reset after death animation completes
			}
		}
	}

	/**
	 * Resets the animal's state after a car death event.
	 */
	private void resetAfterDeath() {
		resetPosition(); // Reset position
		carDeath = false; // Reset car death flag
		carD = 0; // Reset death animation frame
		setImage(images[0]); // Reset image to default
		noMove = false; // Allow movement again
		if (points > 50) {
			points -= 50; // Deduct points if above threshold
			changeScore = true; // Mark that the score has changed
		}
	}

	/**
	 * Handles the death state of the animal when it falls into water.
	 *
	 * @param now The current time in nanoseconds.
	 */
	private void handleWaterDeath(long now) {
		if (waterDeath) {
			noMove = true; // Prevent movement during death animation
			if ((now) % 11 == 0) {
				carD++; // Increment death animation frame
			}
			if (carD < 4) {
				setImage(new Image("file:src/main/resources/waterdeath" + (carD + 1) + ".png", IMG_SIZE, IMG_SIZE, true, true));
			} else {
				resetWaterDeath(); // Reset after death animation completes
			}
		}
	}

	/**
	 * Resets the animal's state after a water death event.
	 */
	private void resetWaterDeath() {
		resetPosition(); // Reset position
		waterDeath = false; // Reset water death flag
		carD = 0; // Reset death animation frame
		setImage(images[0]); // Reset image to default
		noMove = false; // Allow movement again
		if (points > 50) {
			points -= 50; // Deduct points if above threshold
			changeScore = true; // Mark that the score has changed
		}
	}

	/**
	 * Handles the animal's movement based on interactions with other game elements.
	 * Checks for collisions with obstacles and adjusts movement accordingly.
	 */
	private void handleMovement() {
			// Check if the animal is on a barrel
			boolean onCroc = getIntersectingObjects(Croc.class).size() >= 1;

			if (getIntersectingObjects(Obstacle.class).size() >= 1) {
				carDeath = true; // Trigger car death if colliding with an obstacle
			} else if (onCroc) {
				// If on a Croc, do not move
				noMove = true; // Prevent movement
				waterDeath = true; // Ensure water death is not triggered
			} else if (getIntersectingObjects(Log.class).size() >= 1 && !noMove) {
				move(getIntersectingObjects(Log.class).get(0).getLeft() ? -2 : 0.75, 0); // Move with the log
			} else if (getIntersectingObjects(Turtle.class).size() >= 1 && !noMove) {
				move(-1, 0); // Move with the turtle
			} else if (getIntersectingObjects(WetTurtle.class).size() >= 1) {
				if (getIntersectingObjects(WetTurtle.class).get(0).isSunk()) {
					waterDeath = true; // Trigger water death if the turtle is sunk
				} else {
					move(-1, 0); // Move with the wet turtle
				}
			} else if (getIntersectingObjects(End.class).size() >= 1) {
				handleEndInteraction(); // Handle interaction with end objects
			} else if (getY() < 413) {
				waterDeath = true; // Trigger water death if the animal goes out of bounds
			}
		}

	/**
	 * Handles interactions with end objects, updating points and resetting the animal's position.
	 */
	private void handleEndInteraction() {
		inter = (ArrayList<End>) getIntersectingObjects(End.class);
		if (inter.get(0).isActivated()) {
			end--; // Decrement end counter if activated
			points -= 50; // Deduct points if activated
		}
		points += 50; // Increment points for reaching the end
		changeScore = true; // Mark that the score has changed
		w = 800; // Reset Y position for scoring
		inter.get(0).setEnd(); // Set the end object state
		end++; // Increment end counter
		resetPosition(); // Reset position after interaction
	}

	/**
	 * Checks if the game should stop based on the end counter.
	 *
	 * @return true if the game should stop, false otherwise.
	 */
	public boolean getStop() {
		return end == 5; // Game stops if end counter reaches 5
	}

	/**
	 * Returns the current points scored by the animal.
	 *
	 * @return The current points.
	 */
	public int getPoints() {
		return points; // Return the current points
	}

	/**
	 * Checks if the score has changed and resets the changeScore flag.
	 *
	 * @return true if the score has changed, false otherwise.
	 */
	public boolean changeScore() {
		if (changeScore) {
			changeScore = false; // Reset the flag
			return true; // Indicate that the score has changed
		}
		return false; // No score change
	}
}
