import java.awt.Color;
import java.awt.Graphics2D;

// REQUIRED: Child class of FallingObject; also implements Movable.
public class Sun extends FallingObject implements Movable {
    public Sun(int x, int y, int speed) {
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
        g2.setColor(new Color(255, 210, 40));
        g2.fillOval(x, y, size, size);

        g2.setColor(Color.WHITE);
        g2.fillOval(x + size / 3, y + size / 4, size / 5, size / 5);
    }
}
