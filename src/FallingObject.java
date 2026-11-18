import java.awt.Graphics2D;
import java.awt.Rectangle;

// REQUIRED: Parent class extended by the Son and Bomb child classes.
public abstract class FallingObject {
    protected int x;
    protected int y;
    protected int size;
    protected int speed;

    // REQUIRED: Overloaded constructor; this version uses the default object size.
    public FallingObject(int x, int y, int speed) {
        this(x, y, 26, speed);
    }

    public FallingObject(int x, int y, int size, int speed) {
        this.x = x;
        this.y = y;
        this.size = size;
        this.speed = speed;
    }

    public Rectangle getBounds() {
        return new Rectangle(x, y, size, size);
    }

    public int getY() {
        return y;
    }

    public abstract void draw(Graphics2D g2);
}
