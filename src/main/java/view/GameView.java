package view;

import javafx.scene.Scene;
import javafx.scene.control.Alert;
import model.*;

/**
 * The GameView class is responsible for rendering the game elements on the screen.
 */
public class GameView {
    private MyStage background;
    private Scene scene;
    private static final String LOG_IMAGE_PATH = "file:src/main/resources/log3.png";
    private static final String TRUCK1_IMAGE_PATH = "file:src/main/resources/truck1Left.png";
    private static final String CAR_IMAGE_PATH = "file:src/main/resources/car1Right.png";
    private static final String TRUCK2_IMAGE_PATH = "file:src/main/resources/truck2Left.png";
    private static final String LOG2_IMAGE_PATH = "file:src/main/resources/logs.png";
    /**
     * Constructor for GameView.
     */
    public GameView(int width, int height) {
        this.background = new MyStage();
        this.scene = new Scene(background, width, height);
    }
    /**
     * Returns the scene for the game.
     */
    public Scene getScene() {
        return scene;
    }
    /**
     * Initializes the game objects and adds them to the background.
     * @param animal The player's character.
     */
    public void initializeGameObjects(Animal animal) {
        addBackgroundImage();
        addLogs();
        addTurtles();
        addObstacles();
        addEndZones();
        background.add(animal);
        background.start();
    }

    /**
     * Adds the background image to the game.
     */
    private void addBackgroundImage() {
        background.add(new BackgroundImage("file:src/main/resources/iKogsKW.png"));
    }

    /**
     * Adds logs to the game background.
     */
    private void addLogs() {

        background.add(GameObjectFactory.createLog(LOG_IMAGE_PATH, 150, 220, 166, 0.75));
        background.add(GameObjectFactory.createLog(LOG_IMAGE_PATH, 150, 440, 166, 0.75));
        background.add(GameObjectFactory.createLog(LOG_IMAGE_PATH, 150, 0, 166, 0.75));
        background.add(GameObjectFactory.createLog(LOG2_IMAGE_PATH, 300, 0, 276, -2));
        background.add(GameObjectFactory.createLog(LOG2_IMAGE_PATH, 300, 400, 276, -2));
        background.add(GameObjectFactory.createLog(LOG2_IMAGE_PATH, 300, 800, 276, -2));
        background.add(GameObjectFactory.createLog(LOG_IMAGE_PATH, 150, 50, 329, 0.75));
        background.add(GameObjectFactory.createLog(LOG_IMAGE_PATH, 150, 270, 329, 0.75));
        background.add(GameObjectFactory.createLog(LOG_IMAGE_PATH, 150, 490, 329, 0.75));


    }


    /**
     * Adds turtles and wet turtles to the game background.
     */
    private void addTurtles() {
        background.add(new Turtle(500, 376, -1, 130, 130));
        background.add(new Turtle(300, 376, -1, 130, 130));

        background.add(new WetTurtle(0, 376, -1, 130, 130));
        background.add(new WetTurtle(600, 217, -1, 130, 130));
        background.add(new WetTurtle(400, 217, -1, 130, 130));
        background.add(new WetTurtle(200, 217, -1, 130, 130));
        background.add(new Croc());
    }

    /**
     * Adds obstacles like trucks and cars to the game background.
     */
    private void addObstacles() {
        background.add(GameObjectFactory.createObstacle(TRUCK1_IMAGE_PATH, 0, 649, 1, 120, 120));
        background.add(GameObjectFactory.createObstacle(TRUCK1_IMAGE_PATH, 300, 649, 1, 120, 120));
        background.add(GameObjectFactory.createObstacle(TRUCK1_IMAGE_PATH, 600, 649, 1, 120, 120));
        background.add(GameObjectFactory.createObstacle(TRUCK1_IMAGE_PATH, 720, 649, 1, 120, 120));
        background.add(GameObjectFactory.createObstacle(CAR_IMAGE_PATH, 100, 597, -1, 50, 50));
        background.add(GameObjectFactory.createObstacle(CAR_IMAGE_PATH, 250, 597, -1, 50, 50));
        background.add(GameObjectFactory.createObstacle(CAR_IMAGE_PATH, 400, 597, -1, 50, 50));
        background.add(GameObjectFactory.createObstacle(CAR_IMAGE_PATH, 550, 597, -1, 50, 50));
        background.add(GameObjectFactory.createObstacle(TRUCK2_IMAGE_PATH, 0, 540, 1, 200, 200));
        background.add(GameObjectFactory.createObstacle(TRUCK2_IMAGE_PATH, 500, 540, 1, 200, 200));
        background.add(GameObjectFactory.createObstacle(CAR_IMAGE_PATH, 500, 490, -5, 50, 50));
        background.add(GameObjectFactory.createObstacle(CAR_IMAGE_PATH, 250, 490, -5, 50, 50));
    }

    /**
     * Adds end zones to the game background.
     */
    private void addEndZones() {
        background.add(new End(13, 96));
        background.add(new End(141 - 15, 96));
        background.add(new End(141 + 141 - 30, 96));
        background.add(new End(141 + 141 - 13 + 141 - 40, 96));
        background.add(new End(141 + 141 - 13 + 141 - 13 + 100, 96));
    }

    /**
     * Starts the background music.
     */
    public void playMusic() {

        background.playMusic();
    }

    /**
     * Stops the background music.
     */
    public void stopMusic() {

        background.stopMusic();
    }

    /**
     * Displays an alert when the player wins the game.
     *
     * @param points The player's score.
     */
    public void showWinAlert(int points) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("You Have Won The Game!");
        alert.setHeaderText("Your High Score: " + points + "!");
        alert.setContentText("Highest Possible Score: 800");
        alert.show();
    }
}