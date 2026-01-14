package Backend;

import java.util.HashSet;
import java.util.Set;

/**
 * Represents a Battleship game session.
 * Coordinates game state, players, and turn management.
 */
public class Game {
    public enum GameState {
        SETUP,           // Players are placing ships
        IN_PROGRESS,     // Game is being played
        FINISHED         // Game has ended
    }
    
    private Player player1;
    private Player player2;
    private Player currentPlayer;
    private GameState state;
    private Set<Position> player1Shots;
    private Set<Position> player2Shots;
    private Player winner;
    
    public Game(String player1Name, String player2Name) {
        this.player1 = new Player(player1Name, 1);
        this.player2 = new Player(player2Name, 2);
        this.currentPlayer = player1;
        this.state = GameState.SETUP;
        this.player1Shots = new HashSet<>();
        this.player2Shots = new HashSet<>();
    }
    
    public Player getPlayer1() { return player1; }
    public Player getPlayer2() { return player2; }
    public Player getCurrentPlayer() { return currentPlayer; }
    public Player getOpponent() { 
        return currentPlayer == player1 ? player2 : player1; 
    }
    public GameState getState() { return state; }
    public Player getWinner() { return winner; }
    
    /**
     * Starts the actual gameplay after ship placement is complete.
     */
    public void startGame() throws GameStateException {
        if (state != GameState.SETUP) {
            throw new GameStateException("Cannot start game - not in setup phase", 
                    state.toString(), "startGame");
        }
        state = GameState.IN_PROGRESS;
    }
    
    /**
     * Switches turn to the other player.
     */
    public void switchTurn() throws GameStateException {
        if (state != GameState.IN_PROGRESS) {
            throw new GameStateException("Cannot switch turns - game not in progress", 
                    state.toString(), "switchTurn");
        }
        currentPlayer = (currentPlayer == player1) ? player2 : player1;
    }
    
    /**
     * Records a shot position for the current player.
     */
    public void recordShot(Position pos) {
        Set<Position> shots = (currentPlayer == player1) ? player1Shots : player2Shots;
        shots.add(pos);
    }
    
    /**
     * Checks if current player has already shot at this position.
     */
    public boolean hasShot(Position pos) {
        Set<Position> shots = (currentPlayer == player1) ? player1Shots : player2Shots;
        return shots.contains(pos);
    }
    
    /**
     * Checks win condition and updates game state if someone won.
     */
    public boolean checkWinCondition() {
        Player opponent = getOpponent();
        if (opponent.hasLost()) {
            state = GameState.FINISHED;
            winner = currentPlayer;
            return true;
        }
        return false;
    }
    
    /**
     * Gets total shots fired by a player.
     */
    public int getShotCount(Player player) {
        return (player == player1) ? player1Shots.size() : player2Shots.size();
    }
    
    @Override
    public String toString() {
        return String.format("Game [State: %s, Current: %s, P1: %d ships, P2: %d ships]",
                state, currentPlayer.getName(), 
                player1.getRemainingShips(), player2.getRemainingShips());
    }
}
