import javax.swing.AbstractAction;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.KeyStroke;
import javax.swing.Timer;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.event.ActionEvent;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Random;
import java.util.function.Consumer;

public class GamePanel extends JPanel {
    private static final int PANEL_WIDTH = 640;
    private static final int PANEL_HEIGHT = 440;

    private final JLabel scoreLabel;
    private final JLabel livesLabel;
    private final Consumer<String> gameOverCallback;
    private final ScoreStore scoreStore = new ScoreStore();
    private final Random random = new Random();

    // REQUIRED: LinkedList stores the game's falling objects.
    private final LinkedList<FallingObject> fallingObjects = new LinkedList<>();

    // REQUIRED: Swing Timer animates the game and updates it repeatedly.
    private final Timer timer;

    private Player player;
    private String playerName = "";
    private int score;
    private int lives;
    private int frameCount;
    private boolean gameRunning;

    public GamePanel(
            JLabel scoreLabel,
            JLabel livesLabel,
            Consumer<String> gameOverCallback
    ) {
        this.scoreLabel = scoreLabel;
        this.livesLabel = livesLabel;
        this.gameOverCallback = gameOverCallback;

        setPreferredSize(new Dimension(PANEL_WIDTH, PANEL_HEIGHT));
        setBackground(new Color(20, 28, 55));
        setFocusable(true);

        setupKeyBindings();

        timer = new Timer(16, event -> updateGame());
    }

    // REQUIRED: Throws the custom exception if the player's name is invalid.
    public void startGame(String name) throws InvalidPlayerNameException {
        String trimmedName = name == null ? "" : name.trim();

        if (trimmedName.length() < 2 || trimmedName.length() > 15) {
            throw new InvalidPlayerNameException(
                    "Enter a name between 2 and 15 characters long."
            );
        }

        playerName = trimmedName;
        score = 0;
        lives = 3;
        frameCount = 0;
        gameRunning = true;
        fallingObjects.clear();
        player = new Player(
                PANEL_WIDTH / 2 - 35,
                PANEL_HEIGHT - 45
        );

        updateLabels();
        timer.start();
        requestFocusInWindow();
        repaint();
    }

    private void setupKeyBindings() {
        getInputMap(WHEN_IN_FOCUSED_WINDOW).put(
                KeyStroke.getKeyStroke("LEFT"),
                "moveLeft"
        );

        getActionMap().put("moveLeft", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent event) {
                if (gameRunning && player != null) {
                    player.moveLeft();
                    player.keepInside(getWidth());
                    repaint();
                }
            }
        });

        getInputMap(WHEN_IN_FOCUSED_WINDOW).put(
                KeyStroke.getKeyStroke("RIGHT"),
                "moveRight"
        );

        getActionMap().put("moveRight", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent event) {
                if (gameRunning && player != null) {
                    player.moveRight();
                    player.keepInside(getWidth());
                    repaint();
                }
            }
        });
    }

    private void updateGame() {
        if (!gameRunning) {
            return;
        }

        frameCount++;

        if (frameCount % 45 == 0) {
            spawnObject();
        }

        Iterator<FallingObject> iterator = fallingObjects.iterator();

        while (iterator.hasNext()) {
            FallingObject object = iterator.next();

            // Both Sun and Bomb implement Movable.
            ((Movable) object).move();

            if (object.getBounds().intersects(player.getBounds())) {
                if (object instanceof Sun) {
                    score += 10;
                } else if (object instanceof Bomb) {
                    lives--;
                }

                iterator.remove();

                if (lives <= 0) {
                    finishGame();
                    return;
                }
            } else if (object.getY() > PANEL_HEIGHT) {
                iterator.remove();
            }
        }

        updateLabels();
        repaint();
    }

    private void spawnObject() {
        int size = 26;
        int x = random.nextInt(Math.max(1, getWidth() - size));
        int speed = 3 + Math.min(score / 100, 4);

        if (random.nextInt(4) == 0) {
            fallingObjects.add(new Bomb(x, -size, speed));
        } else {
            fallingObjects.add(new Sun(x, -size, speed));
        }
    }

    private void updateLabels() {
        scoreLabel.setText("Score: " + score);
        livesLabel.setText("Lives: " + lives);
    }

    private void finishGame() {
        gameRunning = false;
        timer.stop();

        String result = "Game over! " + playerName + " scored " + score + ".";

        try {
            scoreStore.saveIfBest(playerName, score);
        } catch (Exception exception) {
            // Handle file errors without crashing the game.
            result += " Your score could not be saved.";
        }

        gameOverCallback.accept(result);
        repaint();
    }

    @Override
    protected void paintComponent(Graphics graphics) {
        super.paintComponent(graphics);

        Graphics2D g2 = (Graphics2D) graphics.create();

        // Draw a subtle starry background.
        g2.setColor(new Color(110, 130, 180));
        for (int i = 0; i < 35; i++) {
            int x = (i * 97) % Math.max(1, getWidth());
            int y = (i * 53) % Math.max(1, getHeight());
            g2.fillOval(x, y, 2, 2);
        }

        for (FallingObject object : fallingObjects) {
            object.draw(g2);
        }

        if (player != null) {
            player.draw(g2);
        }

        if (!gameRunning) {
            g2.setColor(Color.WHITE);
            g2.setFont(new Font("SansSerif", Font.BOLD, 25));
            String message = "Enter your name and click Start";
            int textWidth = g2.getFontMetrics().stringWidth(message);
            g2.drawString(
                    message,
                    (getWidth() - textWidth) / 2,
                    getHeight() / 2
            );
        }

        g2.dispose();
    }
}
