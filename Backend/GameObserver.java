package Backend;

/**
 * Interface for observing game events.
 * 
 * Design Pattern: Observer (Behavioral Pattern)
 * Purpose: Allows UI and other components to react to game state changes
 *          without tight coupling to the game logic.
 */
public interface GameObserver {
    /**
     * Called when a shot is fired.
     */
    void onShotFired(Player shooter, Position position, boolean hit, boolean sunk);
    
    /**
     * Called when a player's turn changes.
     */
    void onTurnChanged(Player newCurrentPlayer);
    
    /**
     * Called when a ship is placed.
     */
    void onShipPlaced(Player player, Ship ship, Position position, boolean horizontal);
    
    /**
     * Called when the game state changes.
     */
    void onGameStateChanged(Game.GameState oldState, Game.GameState newState);
    
    /**
     * Called when the game ends.
     */
    void onGameEnded(Player winner);
}
