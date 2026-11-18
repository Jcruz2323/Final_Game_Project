import java.awt.Color;
import java.awt.Graphics2D;

// REQUIRED: Child class of FallingObject; also implements Movable.
public class Bomb extends FallingObject implements Movable {
    public Bomb(int x, int y, int speed) {
        super(x, y, speed);
    }

    // REQUIRED: Overridden method from the Movable interface.
    @Override
    public void move() {
        y += speed;
    }

    // REQUIRED: Overridden method from the FallingObject parent class.
    @Override
    public void draw(Graphics2D g2) {
        g2.setColor(Color.DARK_GRAY);
        g2.fillOval(x, y, size, size);

        g2.setColor(Color.ORANGE);
        g2.drawLine(x + size / 2, y, x + size - 2, y - 5);
    }
}