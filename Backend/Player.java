package Backend;

/**
 * Represents a player in the Battleship game.
 * Each player has a name and their own board.
 */
public class Player {
    private final String name;
    private final Board board;
    private final int playerNumber;
    
    public Player(String name, int playerNumber) {
        this.name = name;
        this.playerNumber = playerNumber;
        this.board = new Board();
    }
    
    public String getName() { return name; }
    public Board getBoard() { return board; }
    public int getPlayerNumber() { return playerNumber; }
    
    /**
     * Checks if this player has lost (all ships sunk).
     */
    public boolean hasLost() {
        return board.allShipsSunk();
    }
    
    /**
     * Gets the number of remaining (not sunk) ships.
     */
    public int getRemainingShips() {
        int count = 0;
        for (Ship ship : board.getShips()) {
            if (!ship.isSunk()) {
                count++;
            }
        }
        return count;
    }
    
    @Override
    public String toString() {
        return String.format("Player %d: %s (Ships remaining: %d)", 
                playerNumber, name, getRemainingShips());
    }
}
