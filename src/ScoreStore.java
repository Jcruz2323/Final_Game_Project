import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

public class ScoreStore {
    private final Path scoreFile = Paths.get("highscores.txt");

    // REQUIRED: Reads the saved high score from a file.
    public String readBestScore() throws IOException {
        if (!Files.exists(scoreFile)) {
            return "No high score yet";
        }

        List<String> lines =
                Files.readAllLines(scoreFile, StandardCharsets.UTF_8);

        String bestName = "";
        int bestScore = -1;

        for (String line : lines) {
            String[] parts = line.split("\\|", 2);

            if (parts.length != 2) {
                continue;
            }

            try {
                int score = Integer.parseInt(parts[1]);

                if (score > bestScore) {
                    bestName = parts[0];
                    bestScore = score;
                }
            } catch (NumberFormatException ignored) {
                // Ignore malformed score entries.
            }
        }

        if (bestScore < 0) {
            return "No high score yet";
        }

        return bestName + " — " + bestScore;
    }

    // REQUIRED: Writes a new high score to a file when it beats the existing score.
    public void saveIfBest(String name, int score) throws IOException {
        int bestScore = -1;

        if (Files.exists(scoreFile)) {
            List<String> lines =
                    Files.readAllLines(scoreFile, StandardCharsets.UTF_8);

            for (String line : lines) {
                String[] parts = line.split("\\|", 2);

                if (parts.length == 2) {
                    try {
                        bestScore = Math.max(
                                bestScore,
                                Integer.parseInt(parts[1])
                        );
                    } catch (NumberFormatException ignored) {
                        // Ignore malformed score entries.
                    }
                }
            }
        }

        if (score > bestScore) {
            Files.writeString(
                    scoreFile,
                    name + "|" + score + System.lineSeparator(),
                    StandardCharsets.UTF_8
            );
        }
    }
}
