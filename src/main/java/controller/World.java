package controller;

import javafx.animation.AnimationTimer;
import javafx.beans.value.ChangeListener;
import javafx.beans.value.ObservableValue;
import javafx.event.EventHandler;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.Pane;

import java.util.ArrayList;
import java.util.List;

/**
 * Abstract class representing the game world.
 * This class manages the game loop and input handling for actors.
 */
public abstract class World extends Pane {
	private AnimationTimer timer;
	private InputHandler inputHandler;
	/**
	 * Constructs a World instance and sets up input handling.
	 */
	public World() {
		inputHandler = new InputHandler(this);
		sceneProperty().addListener(new SceneChangeListener());
	}
	/**
	 * Creates a timer for the game loop.
	 */
	public void createTimer() {
		timer = new AnimationTimer() {
			@Override
			public void handle(long now) {
				act(now);
				List<Actor> actors = getObjects(Actor.class);
				for (Actor actor : actors) {
					actor.act(now);
				}
			}
		};
	}
	/**
	 * Starts the game loop.
	 */
	public void start() {
		createTimer();
		timer.start();
	}
	/**
	 * Adds an actor to the world.
	 *
	 * @param actor The actor to be added.
	 */
	public void add(Actor actor) {
		getChildren().add(actor);
	}
	/**
	 * Retrieves a list of actors of a specific type.
	 *
	 * @param cls The class type of the actors to retrieve.
	 * @param <A> The type of the actor.
	 * @return A list of actors of the specified type.
	 */
	public <A extends Actor> List<A> getObjects(Class<A> cls) {
		List<A> actors = new ArrayList<>();
		for (Node node : getChildren()) {
			if (cls.isInstance(node)) {
				actors.add(cls.cast(node));
			}
		}
		return actors;
	}

	/**
	 * Abstract method to be implemented by subclasses for game logic.
	 *
	 * @param now The current time in nanoseconds.
	 */
	public abstract void act(long now);

	/**
	 * Inner class to handle scene change events and input handling.
	 */
	private class SceneChangeListener implements ChangeListener<Scene> {
		@Override
		public void changed(ObservableValue<? extends Scene> observable, Scene oldValue, Scene newValue) {
			if (newValue != null) {
				inputHandler.setupInputHandlers(newValue);
			}
		}
	}
}

/**
 * Class responsible for handling input events for the game world.
 */
class InputHandler {
	private final World world;
	/**
	 * Constructs an InputHandler for the specified world.
	 * @param world The world to handle input for.
	 */
	public InputHandler(World world) {
		this.world = world;
	}
	/**
	 * Sets up key event handlers for the specified scene.
	 * @param scene The scene to set up input handlers for.
	 */
	public void setupInputHandlers(Scene scene) {
		scene.setOnKeyReleased(event -> handleKeyEvent(event, true));
		scene.setOnKeyPressed(event -> handleKeyEvent(event, false));
	}
	/**
	 * Handles key events for both pressed and released states.
	 * @param event The key event to handle.
	 * @param isReleased True if the event is a key release, false if it's a key press.
	 */
	private void handleKeyEvent(KeyEvent event, boolean isReleased) {
		if (isReleased) {
			if (world.getOnKeyReleased() != null) {
				world.getOnKeyReleased().handle(event);
			}
		} else {
			if (world.getOnKeyPressed() != null) {
				world.getOnKeyPressed().handle(event);
			}
		}

		List<Actor> actors = world.getObjects(Actor.class);
		for (Actor actor : actors) {
			if (isReleased && actor.getOnKeyReleased() != null) {
				actor.getOnKeyReleased().handle(event);
			} else if (!isReleased && actor.getOnKeyPressed() != null) {
				actor.getOnKeyPressed().handle(event);
			}
		}
	}
}
