package model;

import controller.Actor;
import javafx.scene.image.Image;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.util.Duration;
import java.util.Random;

/**
 * Represents a Croc in the game that appears at random specified Y positions for a limited time
 * and at a random X position within a specified range, respawning after disappearing.
 */
public class Croc extends Actor {
    private static final int APPEAR_DURATION = 3000; // Duration in milliseconds
    private static final int RESPawn_DURATION = 3000; // Respawn duration in milliseconds
    private static final int[] Y_POSITIONS = {166, 217, 276, 329, 376}; // Specific Y positions
    private static final int MIN_X_POSITION = 10; // Minimum X position
    private static final int MAX_X_POSITION = 500; // Maximum X position
    private static final int OUT_OF_BOUNDS_X = -100; // X position to move out of bounds
    private static final Random RANDOM = new Random();

    private Timeline appearanceTimeline; // Timeline for managing the appearance duration
    private Timeline respawnTimeline; // Timeline for managing the respawn duration

    /**
     * Constructs a Croc object and sets its initial position and image.
     */
    public Croc() {
        setImage(new Image("file:src/main/resources/croc5.png", 80, 80, true, true)); // Set the croc image
        setRandomPosition(); // Set a random position for the croc
        startTimer(); // Start the timer to disappear after a duration
    }

    /**
     * Sets a random position for the Croc from the specified Y positions and a random X position.
     */
    private void setRandomPosition() {
        int randomYIndex = RANDOM.nextInt(Y_POSITIONS.length); // Get a random index for Y position
        int randomXPosition = RANDOM.nextInt(MAX_X_POSITION - MIN_X_POSITION + 1) + MIN_X_POSITION; // Get a random X position
        setX(randomXPosition); // Set the random X position
        setY(Y_POSITIONS[randomYIndex]); // Set the Y position from the predefined array
    }

    /**
     * Starts a timer that will make the Croc disappear after a specified duration.
     */
    private void startTimer() {
        appearanceTimeline = new Timeline(new KeyFrame(Duration.millis(APPEAR_DURATION), event -> disappear()));
        appearanceTimeline.setCycleCount(1); // Only run once
        appearanceTimeline.play(); // Start the timer
    }

    /**
     * Moves the Croc out of the visible area and starts the respawn timer.
     */
    private void disappear() {
        setX(OUT_OF_BOUNDS_X); // Move the croc out of the visible area
        appearanceTimeline.stop(); // Stop the appearance timer
        startRespawnTimer(); // Start the respawn timer
    }

    /**
     * Starts a timer that will respawn the Croc after a specified duration.
     */
    private void startRespawnTimer() {
        respawnTimeline = new Timeline(new KeyFrame(Duration.millis(RESPawn_DURATION), event -> respawn()));
        respawnTimeline.setCycleCount(1); // Only run once
        respawnTimeline.play(); // Start the respawn timer
    }

    /**
     * Respawns the Croc by setting a new random position and moving it back into the visible area.
     */
    private void respawn() {
        setRandomPosition(); // Set a new random position for the croc

        startTimer(); // Start the timer again for the next disappearance
    }


    @Override
    public void act(long now) {

    }
}