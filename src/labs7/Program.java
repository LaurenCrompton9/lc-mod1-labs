package labs7;

import java.awt.Color;
import java.awt.Point;

public class Program {

	public static void main(String[] args) {
		Program p = new Program();
			Circle circle = p.new Circle(Color.RED, new Point(10, 20), 5);
			System.out.println(circle.printCharacteristics());
	}
	
	class Circle extends Shape{
		protected Circles data = new Circles();
		public Circle (Color colour, Point position, double radius) {
			super(colour, position);
			this.data.radius = radius;
			
		}
		public double getArea() {
			return Math.PI * Math.pow(data.radius,2);
		}
		public double getDiameter() {
			 return 2 * data.radius;
		}
		public double getCircumference() {
			return 2 * Math.PI * data.radius;
		}
		public double getRadius() {
			return data.radius;
		}
		public void setRadius(double radius) {
			this.data.radius = radius;
		}
		public String printCharacteristics() {
			 return getCharacteristics() +
					" Circumference: " + getCircumference() +
					" Area: " + getArea() +
					" Radius: " + getRadius() +
					" Diameter: " + getDiameter();
		}

	}
	
	class Sphere extends Circle {
		public Sphere(Color colour, Point position, double radius) {
			super(colour, position, radius);
			this.data.radius = radius;
		}
		public double getVolume() {
			return (4.0 / 3.0) * Math.PI * Math.pow(data.radius,  3);
		}
		public String printCharacteristics() {
			 return getCharacteristics() +
					" Circumference: " + getCircumference() +
					" Area: " + getArea() +
					" Radius: " + data.radius +
					" Diameter: " + getDiameter() +
					" Volume: " + getVolume();
		}
	}
	
	class Rectangle extends Shape{
		int sideA;
		int sideB;
		public Rectangle(Color colour, Point position, int sideA, int sideB) {
			super(colour, position);
			this.sideA = sideA;
			this.sideB = sideB;
			// TODO Auto-generated constructor stub
		}
		
		public int getSideA() {
		    return sideA;
		}

		public void setSideA(int sideA) {
		    this.sideA = sideA;
		}

		public int getSideB() {
		    return sideB;
		}

		public void setSideB(int sideB) {
		    this.sideB = sideB;
		}
		
		public int getArea() {
			return sideA * sideB;
		}
		public int getPerimeter() {
			return 2 * (sideA + sideB);
		}
		public String printCharacteristics() {
			 return getCharacteristics() +
					" Perimeter: " + getPerimeter() +
					" Area: " + getArea();	
		}
	}

}
