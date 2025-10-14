package controller;

import javafx.scene.Parent;
import javafx.scene.image.ImageView;

import java.util.ArrayList;
import java.util.List;

/**
 * Abstract class representing an actor in the game.
 * This class provides basic functionalities for movement and collision detection.
 */
public abstract class Actor extends ImageView {

    /**
     * Provides a test hook for overriding getWorld().
     *
     * @return The world that contains this actor.
     */
    public World getWorld() {
        return (World) getParent();
    }

    /**
     * Moves the actor by the specified amounts in the x and y directions.
     *
     * @param dx The amount to move in the x direction.
     * @param dy The amount to move in the y direction.
     */
    public void move(double dx, double dy) {
        setX(getX() - dx);
        setY(getY() - dy);
    }

    /**
     * Returns the width of the actor.
     *
     * @return The width of the actor.
     */
    public double getWidth() {
        return this.getBoundsInLocal().getWidth();
    }

    /**
     * Returns the height of the actor.
     *
     * @return The height of the actor.
     */
    public double getHeight() {
        return this.getBoundsInLocal().getHeight();
    }

    /**
     * Returns a list of intersecting objects of the specified type.
     *
     * @param cls The class type of the actors to retrieve.
     * @param <A> The type of the actor.
     * @return A list of intersecting actors of the specified type.
     */
    public <A extends Actor> List<A> getIntersectingObjects(Class<A> cls) {
        List<A> intersectingActors = new ArrayList<>();
        for (A actor : getWorld().getObjects(cls)) {
            if (actor != this && actor.intersects(this.getBoundsInLocal())) {
                intersectingActors.add(actor);
            }
        }
        return intersectingActors;
    }

    /**
     * Abstract method to be implemented by subclasses for game logic.
     *
     * @param now The current time in nanoseconds.
     */
    public abstract void act(long now);
}

