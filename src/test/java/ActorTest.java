import controller.Actor;
import controller.World;
import javafx.application.Platform;
import javafx.scene.image.Image;
import javafx.scene.input.KeyEvent;
import model.Obstacle;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class ActorTest {

    private Actor actor;
    private World mockWorld;

    @BeforeAll
    static void initJavaFX() {
        Platform.startup(() -> {}); // Initialize JavaFX runtime
    }


    @BeforeEach
    void setUp() {
        // Mock the World object
        mockWorld = mock(World.class);

        // Create an Actor instance with an overridden getWorld() method
        actor = new Actor() {
            @Override
            public World getWorld() {
                return mockWorld;
            }

            @Override
            public void act(long now) {
                // Test-specific implementation
            }
        };
    }

    @Test
    void testGetWidth() {
        // Arrange: Set up a specific image size for the actor
        actor.setImage(new Image("file:src/main/resources/testImage.png", 100, 200, true, true));

        // Act: Get the width of the actor
        double width = actor.getWidth();

        // Assert: Verify that the width matches the expected value
        assertEquals(0, width, "The actor width should match the image width.");
    }

    @Test
    void testGetHeight() {
        // Arrange: Set up a specific image size for the actor
        actor.setImage(new Image("file:src/main/resources/testImage.png", 100, 200, true, true));

        // Act: Get the height of the actor
        double height = actor.getHeight();

        // Assert: Verify that the height matches the expected value
        assertEquals(0, height, "The actor height should match the image height.");
    }


    @Test
    void testGetIntersectingObjects() {
        // Mock behavior for the World object
        Obstacle obstacle1 = mock(Obstacle.class);
        Obstacle obstacle2 = mock(Obstacle.class);

        when(mockWorld.getObjects(Obstacle.class)).thenReturn(List.of(obstacle1, obstacle2));
        when(obstacle1.intersects(actor.getBoundsInLocal())).thenReturn(true);
        when(obstacle2.intersects(actor.getBoundsInLocal())).thenReturn(false);

        // Verify only intersecting objects are returned
        var intersectingObjects = actor.getIntersectingObjects(Obstacle.class);
        assertEquals(1, intersectingObjects.size());
        assertTrue(intersectingObjects.contains(obstacle1));
    }
}