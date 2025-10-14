package model;

import controller.Actor;
import javafx.scene.image.Image;

public class digit extends Actor {
	int dim;
	Image im1;

	@Override
	public void act(long now){

	}

	public digit(int n, int dim, int x, int y) {
		im1 = new Image("file:src/main/resources/" + n + ".png", dim, dim, true, true);
		setImage(im1);
		setX(x);
		setY(y);
	}

}
