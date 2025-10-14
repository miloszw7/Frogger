import javafx.application.Platform;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import model.Animal;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Test class for the Animal class.
 * This class contains unit tests to verify the behavior of the Animal class,
 * particularly its movement and score-changing functionality.
 */
class AnimalTest {

    private static Animal animal;

    /**
     * Initializes the JavaFX environment before any tests are run.
     * This method is called once for the entire test class.
     */
    @BeforeAll
    static void setUpOnce() {
        // Initialize JavaFX only once for the entire test class
        Platform.startup(() -> {});
    }

    /**
     * Initializes a new Animal object before each test.
     * This method is called before each test method to ensure a fresh instance.
     */
    @BeforeEach
    void setUp() {
        // Initialize the animal object before each test
        animal = new Animal("file:src/main/resources/froggerUp.png");
    }

    /**
     * Tests the upward movement of the animal when the W key is pressed.
     * Asserts that the Y coordinate of the animal decreases after the key press,
     * indicating upward movement.
     */
    @Test
    void testMoveUp() {
        // Arrange
        double initialY = animal.getY();

        // Act: Simulate the W key being pressed
        KeyEvent keyEvent = new KeyEvent(KeyEvent.KEY_PRESSED, "", "", KeyCode.W, false, false, false, false);
        animal.getOnKeyPressed().handle(keyEvent);  // Trigger the key press

        // Assert: Verify if Y coordinate has increased (since the movement is upwards)
        assertTrue(animal.getY() < initialY);
    }

    /**
     * Tests the downward movement of the animal when the S key is pressed.
     * Asserts that the Y coordinate of the animal increases after the key press,
     * indicating downward movement.
     */
    @Test
    void testMoveDown() {
        // Arrange
        double initialY = animal.getY();

        // Act: Simulate the S key being pressed
        KeyEvent keyEvent = new KeyEvent(KeyEvent.KEY_PRESSED, "", "", KeyCode.S, false, false, false, false);
        animal.getOnKeyPressed().handle(keyEvent);  // Trigger the key press

        // Assert: Verify if Y coordinate has decreased (since the movement is downwards)
        assertTrue(animal.getY() > initialY);
    }

    /**
     * Tests the leftward movement of the animal when the A key is pressed.
     * Asserts that the X coordinate of the animal decreases after the key press,
     * indicating leftward movement.
     */
    @Test
    void testMoveLeft() {
        // Arrange
        double initialX = animal.getX();

        // Act: Simulate the A key being pressed
        KeyEvent keyEvent = new KeyEvent(KeyEvent.KEY_PRESSED, "", "", KeyCode.A, false, false, false, false);
        animal.getOnKeyPressed().handle(keyEvent);  // Trigger the key press

        // Assert: Verify if X coordinate has decreased (since the movement is left)
        assertTrue(animal.getX() < initialX);
    }

    /**
     * Tests the rightward movement of the animal when the D key is pressed.
     * Asserts that the X coordinate of the animal increases after the key press,
     * indicating rightward movement.
     */
    @Test
    void testMoveRight() {
        // Arrange
        double initialX = animal.getX();

        // Act: Simulate the D key being pressed
        KeyEvent keyEvent = new KeyEvent(KeyEvent.KEY_PRESSED, "", "", KeyCode.D, false, false, false, false);
        animal.getOnKeyPressed().handle(keyEvent);  // Trigger the key press

        // Assert: Verify if X coordinate has increased (since the movement is right)
        assertTrue(animal.getX() > initialX);
    }

    /**
     * Tests the score-changing functionality of the animal.
     * Asserts that the changeScore method returns true when the score changes
     * and false after it has been called once.
     */
    @Test
    void testChangeScore() {
        // Arrange: Simulate a change in score
        animal.changeScore = true;

        // Act: Check if the score change method returns true
        boolean scoreChanged = animal.changeScore();

        // Assert: The changeScore method should return true when the score changes
        assertTrue(scoreChanged);
        assertFalse(animal.changeScore());  // After calling it once, changeScore should be false
    }
}

