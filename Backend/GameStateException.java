package Backend;

/**
 * Exception thrown when game state operations are invalid.
 * This includes attempting actions during wrong game phases or on completed games.
 */
public class GameStateException extends Exception {
    private String currentState;
    private String attemptedAction;
    
    public GameStateException(String message) {
        super(message);
    }
    
    public GameStateException(String message, String currentState, String attemptedAction) {
        super(message);
        this.currentState = currentState;
        this.attemptedAction = attemptedAction;
    }
    
    public String getCurrentState() { return currentState; }
    public String getAttemptedAction() { return attemptedAction; }
    
    @Override
    public String toString() {
        return String.format("GameStateException: %s [state=%s, action=%s]", 
                getMessage(), currentState, attemptedAction);
    }
}
