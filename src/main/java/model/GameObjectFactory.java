package model;

/**
 * Factory class for creating game objects such as logs and obstacles.
 * This class provides static methods to create instances of game objects.
 */
public class GameObjectFactory {

    /**
     * Creates a Log object with the specified parameters.
     *
     * @param imageLink The link to the image representing the log.
     * @param size      The size of the log.
     * @param xpos      The x-coordinate of the log.
     * @param ypos      The y-coordinate of the log.
     * @param speed     The speed of the log.
     * @return A new Log object.
     */
    public static Log createLog(String imageLink, int size, int xpos, int ypos, double speed) {
        return new Log(imageLink, size, xpos, ypos, speed);
    }
    /**
     * Creates an Obstacle object with the specified parameters.
     *
     * @param imageLink The link to the image representing the obstacle.
     * @param xpos      The x-coordinate of the obstacle.
     * @param ypos      The y-coordinate of the obstacle.
     * @param s         The size of the obstacle.
     * @param w         The width of the obstacle.
     * @param h         The height of the obstacle.
     * @return A new Obstacle object.
     */
    public static Obstacle createObstacle(String imageLink, int xpos, int ypos, int s, int w, int h) {
        return new Obstacle(imageLink, xpos, ypos, s, w, h);
    }
}