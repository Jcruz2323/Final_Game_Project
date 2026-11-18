import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.Rectangle;

public class Player {
    private int x;
    private final int y;
    private final int width = 70;
    private final int height = 22;
    private final int speed = 8;

    public Player(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public void moveLeft() {
        x -= speed;
    }

    public void moveRight() {
        x += speed;
    }

    public void keepInside(int panelWidth) {
        x = Math.max(0, Math.min(x, panelWidth - width));
    }

    public Rectangle getBounds() {
        return new Rectangle(x, y, width, height);
    }

    public void draw(Graphics2D g2) {
        g2.setColor(new Color(70, 170, 255));
        g2.fillRoundRect(x, y, width, height, 12, 12);

        g2.setColor(Color.WHITE);
        g2.drawRoundRect(x, y, width, height, 12, 12);
    }
}