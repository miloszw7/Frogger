import javafx.application.Platform;
import javafx.scene.image.Image;
import model.GameObjectFactory;
import model.Log;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class GameObjectFactoryTest {

    @Test
    void testCreateLog() {
        Platform.startup(() -> {}); // Ensures JavaFX runtime is initialized

        // Arrange
        String imageLink = "log.png"; // Provide a valid or mock image path
        int size = 50;
        int xpos = 100;
        int ypos = 200;
        double speed = 1.5;

        // Act
        Platform.runLater(() -> {
            Log log = GameObjectFactory.createLog(imageLink, size, xpos, ypos, speed);

            // Assert
            assertNotNull(log);
            assertEquals(imageLink, log.getImageLink());
            assertEquals(size, log.getSize());
            assertEquals(xpos, log.getXpos());
            assertEquals(ypos, log.getYpos());
            assertEquals(speed, log.getSpeed());
        });
    }
}

