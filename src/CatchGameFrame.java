import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.io.IOException;

public class CatchGameFrame extends JFrame {
    private final JLabel scoreLabel = new JLabel("Score: 0");
    private final JLabel livesLabel = new JLabel("Lives: 3");
    private final JLabel highScoreLabel = new JLabel("High score: Loading...");
    private final JTextField nameField = new JTextField(12);
    private final ScoreStore scoreStore = new ScoreStore();
    private final GamePanel gamePanel;

    public CatchGameFrame() {
        super("Sun Clasher");

        // REQUIRED: JFrame uses the BorderLayout layout manager.
        setLayout(new BorderLayout(8, 8));

        // REQUIRED: GamePanel receives game-over messages for display.
        gamePanel = new GamePanel(
                scoreLabel,
                livesLabel,
                this::showGameOver
        );

        buildInterface();
        refreshHighScore();

        add(gamePanel, BorderLayout.CENTER);

        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        pack();
        setLocationRelativeTo(null);
    }

    private void buildInterface() {
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));

        // REQUIRED: JTextField lets the player enter a name.
        topPanel.add(new JLabel("Player:"));
        topPanel.add(nameField);

        // REQUIRED: JButton starts or restarts the game.
        JButton startButton = new JButton("Start / Restart");
        startButton.setToolTipText("Start a new game");
        startButton.addActionListener(event -> startGame());
        topPanel.add(startButton);

        // REQUIRED: JLabels display the score and remaining lives.
        topPanel.add(scoreLabel);
        topPanel.add(livesLabel);

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        bottomPanel.add(new JLabel("Use the LEFT and RIGHT arrow keys to move."));
        bottomPanel.add(highScoreLabel);

        // Add panels to the JFrame.
        add(topPanel, BorderLayout.NORTH);
        add(bottomPanel, BorderLayout.SOUTH);
    }

    private void startGame() {

        try {
            gamePanel.startGame(nameField.getText());

        } catch (InvalidPlayerNameException exception) {

            // REQUIRED: Custom exception is caught and handled.
            JOptionPane.showMessageDialog(
                    this,
                    exception.getMessage(),
                    "Invalid Player Name",
                    JOptionPane.WARNING_MESSAGE
            );

            nameField.requestFocusInWindow();
            nameField.selectAll();
        }
    }

    private void showGameOver(String result) {

        // Display the final score.
        JOptionPane.showMessageDialog(
                this,
                result,
                "Game Over",
                JOptionPane.INFORMATION_MESSAGE
        );

        // Update the high score displayed on the screen.
        refreshHighScore();
    }

    private void refreshHighScore() {

        try {
            String bestScore = scoreStore.readBestScore();

            highScoreLabel.setText(
                    "High Score: " + bestScore
            );

        } catch (IOException exception) {

            // Handle file-reading errors without crashing.
            highScoreLabel.setText(
                    "High Score: Unable to load"
            );
        }
    }
}