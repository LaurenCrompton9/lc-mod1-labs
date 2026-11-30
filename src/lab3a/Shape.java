package lab3a;

public class Shape {
	public int x, y, w, h;
	private int dirX, dirY;
	private ShapeType shapeType;
	public Shape (int x, int y, int width, int height, int dirX, int dirY, ShapeType shapeType) {
		this.x = x;
		this.y = y;
		this.w = width;
		this.h = height;
		this.dirX = dirX;
		this.dirY = dirY;
		this.shapeType = shapeType;
	}
	static int worldW;
	static int worldH;
	public static void setWorld(int w, int h) {
		worldW = w;
		worldH = h;
	}
	public Shape(int x, int y, int width, int height, ShapeType shape) {
		this(x, y, width, height, 0,0, shape);
	} 
	// When Java sees this('parameters here') as the first line inside a constructor, it means:
	//"Call another constructor in this same class whose parameters match these values."
	//this second constructor is setting default values for dirX and dirY, so if I don't want
	// to set any values for those myself, I don't need to. Otherwise, we must set values to dirX and dirY every time
	
	public void Move() {
	    x += dirX;
	    y += dirY;

	    // Left wall
	    if (x < 0) {
	        x = 0;
	        dirX = -dirX;
	    }

	    // Top wall
	    if (y < 0) {
	        y = 0;
	        dirY = -dirY;
	    }											// keep the balls within the red tile

	    // Right wall
	    if (x > worldW - w) {
	        x = worldW - w;
	        dirX = -dirX;
	    }

	    // Bottom wall
	    if (y > worldH - h) {
	        y = worldH - h;
	        dirY = -dirY;
	    }
	}
	public ShapeType getShapeType() {
		// TODO Auto-generated method stub
		return shapeType;
	}


}



