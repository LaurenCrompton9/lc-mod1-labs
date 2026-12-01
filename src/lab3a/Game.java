package lab3a;


import java.awt.Canvas;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.ArrayList;
import java.util.Timer;
import java.util.TimerTask;

import javax.swing.JFrame;


public class Game extends Canvas {
public static void main(String[] args) {
new Game();
}

ArrayList<Shape> shapes = new ArrayList<Shape>(); //create an array of 3 new balls 

int x = 0;

Game() {
    shapes.add(new Shape(80, 20, 30, 50, 10, 10, ShapeType.Rectangle));
    shapes.add(new Shape(10, 20, 30, 50, 15, 15, ShapeType.Arc));
    shapes.add(new Shape(10, 20, 30, 50, 5, 5, ShapeType.Oval)); // index to each ball in the array and create a new ball and set values
    shapes.add(new Shape(150, 60, 60, 90, 1, 1, ShapeType.RoundRectangle));

    JFrame frame = new JFrame();
    this.setSize(400, 400);
    frame.add(this);
    frame.pack();
    frame.setVisible(true);
    
    Shape.setWorld(300, 300);

    Timer t = new Timer();
    TimerTask tt = new TimerTask() {
        @Override
        public void run() {
            draw();
        }
    };

    t.schedule(tt, 0, 50);

    frame.addWindowListener(new WindowAdapter() {
        @Override
        public void windowClosing(WindowEvent e) {
            t.cancel();
            tt.cancel();
        }
    });
}

public void draw() {
    this.repaint();
}

public void paint(Graphics g) {
    g.setColor(Color.RED);
    g.fillRect(0, 0, Shape.worldW, Shape.worldH);
// move each ball and then draw
g.setColor(Color.blue);

for(int i = 0; i <shapes.size(); i++) {
	shapes.get(i).Move();
	if(shapes.get(i).getShapeType() == ShapeType.Oval) {
g.fillOval(shapes.get(i).x, shapes.get(i).y, shapes.get(i).w, shapes.get(i).h);
}
	if(shapes.get(i).getShapeType() == ShapeType.Rectangle) {
		g.fillRect(shapes.get(i).x, shapes.get(i).y, shapes.get(i).w, shapes.get(i).h);
}
	if(shapes.get(i).getShapeType() == ShapeType.Arc) {
		g.fillArc(shapes.get(i).x, shapes.get(i).y, shapes.get(i).w, shapes.get(i).h, 0, 180);
}
	if(shapes.get(i).getShapeType() == ShapeType.RoundRectangle) {
		g.fillRoundRect(shapes.get(i).x, shapes.get(i).y, shapes.get(i).w, shapes.get(i).h, 10, 10);
}
}
}
}
//for each ball in the balls array, move it and give it the corresponding values found in the array, assigned previously
