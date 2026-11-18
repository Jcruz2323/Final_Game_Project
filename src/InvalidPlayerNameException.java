// REQUIRED: Custom exception for an invalid player name.
public class InvalidPlayerNameException extends Exception {
    public InvalidPlayerNameException(String message) {
        super(message);
    }
}