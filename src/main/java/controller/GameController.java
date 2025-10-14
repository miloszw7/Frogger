package controller;

import javafx.animation.AnimationTimer;
import javafx.stage.Stage;
import model.Animal;
import view.GameView;

/**
 * The GameController class manages the logic and interactions of the Frogger game.
 * It coordinates the model and view to ensure smooth gameplay.
 */
public class GameController {
    private GameView gameView;
    private Animal animal;
    private AnimationTimer timer;


    /**
     * Constructs a GameController with the specified GameView and Animal.
     *
     * @param gameView The view of the game.
     * @param animal   The animal model in the game.
     */
    public GameController(GameView gameView, Animal animal) {
        this.gameView = gameView;
        this.animal = animal;

    }

    /**
     * Starts the game by initializing game objects and displaying the primary stage.
     *
     * @param primaryStage The primary stage for the game.
     * @throws Exception If an error occurs during initialization.
     */
    public void start(Stage primaryStage) throws Exception {
        gameView.initializeGameObjects(animal);
        primaryStage.setScene(gameView.getScene());
        primaryStage.show();
        startGame();
    }

    /**
     * Starts the game loop and plays background music.
     */
    public void startGame() {
        gameView.playMusic();
        createTimer();
        timer.start();
    }

    /**
     * Creates the game timer that updates the game state.
     */
    private void createTimer() {
        timer = new AnimationTimer() {
            @Override
            public void handle(long now) {
                updateGameState();
            }
        };
    }

    /**
     * Updates the game state, including score and win conditions.
     */
    private void updateGameState() {
        if (animal.getStop()) {
            showWinAlert();
        }
    }

    /**
     * Displays a win alert and stops the game timer and music.
     */
    private void showWinAlert() {
        gameView.showWinAlert(animal.getPoints());
        timer.stop();
        gameView.stopMusic();
    }
}



