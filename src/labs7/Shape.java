package labs7;

import java.awt.Color;
import java.awt.Point;

public abstract class Shape {
	protected Color colour;
	protected Point position;
	
	public Shape(Color colour, Point position) {
		this.colour = colour;
		this.position = position;
	}
	protected Color getColour() {
		return colour;
	}
	protected void setColour(Color colour) {
		this.colour = colour;
	}
	
	protected Point getPosition() {
		return position;	
	}
	protected void setPosition(Point position) {
		this.position = position;
	}
	
	protected String getCharacteristics() {
		return "Colour: " + getColour() +
				" Position: " + getPosition();
	}
}
