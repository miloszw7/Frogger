package controller;

import javafx.application.Application;
import javafx.stage.Stage;
import model.Animal;
import view.GameView;

/**
 * The Main class serves as the entry point for the Frogger game.
 * It initializes the game controller and starts the game.
 */
public class Main extends Application {

	@Override
	public void start(Stage primaryStage) throws Exception {
		GameView gameView = new GameView(600, 800);
		Animal animal = new Animal("file:src/main/resources/froggerUp.png");

		GameController gameController = new GameController(gameView, animal);
		gameController.start(primaryStage);
	}

	public static void main(String[] args) {
		launch(args);
	}
}

