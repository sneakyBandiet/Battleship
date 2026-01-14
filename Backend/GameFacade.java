package Backend;

import java.util.ArrayList;
import java.util.List;

/**
 * Facade pattern for simplified game operations.
 * Provides a unified, high-level interface for complex game interactions.
 * 
 * Design Pattern: Facade (Structural Pattern)
 * Purpose: Simplifies the interface to the complex subsystem of Game, Board,
 *          Player, and Ship interactions. Hides complexity from the UI layer.
 */
public class GameFacade {
    private Game game;
    private List<GameObserver> observers;
    private ShipFactory shipFactory;
    
    public GameFacade() {
        observers = new ArrayList<>();
        shipFactory = ShipFactory.getInstance();
    }
    
    /**
     * Initializes a new game with two players.
     */
    public void initializeGame(String player1Name, String player2Name) {
        game = new Game(player1Name, player2Name);
        notifyGameStateChanged(null, Game.GameState.SETUP);
    }
    
    /**
     * Places a ship for the specified player.
     * 
     * @throws InvalidPlacementException if placement is invalid
     */
    public void placeShip(Player player, ShipType type, int x, int y, boolean horizontal) 
            throws InvalidPlacementException {
        Ship ship = shipFactory.createShip(type);
        Board board = player.getBoard();
        
        boolean success = board.placeShip(ship, x, y, horizontal);
        if (!success) {
            throw new InvalidPlacementException(
                "Cannot place ship at this position", x, y, horizontal, type.getLength());
        }
        
        notifyShipPlaced(player, ship, new Position(x, y), horizontal);
    }
    
    /**
     * Places a ship with custom length (for backwards compatibility).
     */
    public void placeShip(Player player, int length, int x, int y, boolean horizontal) 
            throws InvalidPlacementException {
        Ship ship = shipFactory.createShip(length);
        Board board = player.getBoard();
        
        boolean success = board.placeShip(ship, x, y, horizontal);
        if (!success) {
            throw new InvalidPlacementException(
                "Cannot place ship at this position", x, y, horizontal, length);
        }
        
        notifyShipPlaced(player, ship, new Position(x, y), horizontal);
    }
    
    /**
     * Starts the game after all ships are placed.
     */
    public void startGame() throws GameStateException {
        Game.GameState oldState = game.getState();
        game.startGame();
        notifyGameStateChanged(oldState, Game.GameState.IN_PROGRESS);
    }
    
    /**
     * Processes a shot from the current player.
     * 
     * @return Result: 0=miss, 1=hit, 2=sunk, -1=already shot
     * @throws InvalidShotException if shot is invalid
     * @throws GameStateException if game is not in progress
     */
    public int fireShot(int x, int y) throws InvalidShotException, GameStateException {
        if (game.getState() != Game.GameState.IN_PROGRESS) {
            throw new GameStateException("Cannot fire shot - game not in progress",
                    game.getState().toString(), "fireShot");
        }
        
        Position pos = new Position(x, y);
        if (!pos.isValid()) {
            throw new InvalidShotException("Shot position out of bounds", x, y);
        }
        
        if (game.hasShot(pos)) {
            throw new InvalidShotException("Position already targeted", x, y);
        }
        
        Player shooter = game.getCurrentPlayer();
        Player opponent = game.getOpponent();
        Board opponentBoard = opponent.getBoard();
        
        int result = opponentBoard.shoot(x, y);
        game.recordShot(pos);
        
        Field shotField = opponentBoard.getField(x, y);
        boolean hit = shotField.hasShip();
        boolean sunk = (result == 2);
        
        notifyShotFired(shooter, pos, hit, sunk);
        
        // Check win condition
        if (game.checkWinCondition()) {
            notifyGameEnded(game.getWinner());
        }
        
        return result;
    }
    
    /**
     * Switches to the next player's turn.
     */
    public void nextTurn() throws GameStateException {
        game.switchTurn();
        notifyTurnChanged(game.getCurrentPlayer());
    }
    
    /**
     * Gets the current game instance.
     */
    public Game getGame() {
        return game;
    }
    
    /**
     * Registers an observer for game events.
     */
    public void addObserver(GameObserver observer) {
        observers.add(observer);
    }
    
    /**
     * Unregisters an observer.
     */
    public void removeObserver(GameObserver observer) {
        observers.remove(observer);
    }
    
    // Observer notification methods
    private void notifyShotFired(Player shooter, Position pos, boolean hit, boolean sunk) {
        for (GameObserver observer : observers) {
            observer.onShotFired(shooter, pos, hit, sunk);
        }
    }
    
    private void notifyTurnChanged(Player newPlayer) {
        for (GameObserver observer : observers) {
            observer.onTurnChanged(newPlayer);
        }
    }
    
    private void notifyShipPlaced(Player player, Ship ship, Position pos, boolean horizontal) {
        for (GameObserver observer : observers) {
            observer.onShipPlaced(player, ship, pos, horizontal);
        }
    }
    
    private void notifyGameStateChanged(Game.GameState oldState, Game.GameState newState) {
        for (GameObserver observer : observers) {
            observer.onGameStateChanged(oldState, newState);
        }
    }
    
    private void notifyGameEnded(Player winner) {
        for (GameObserver observer : observers) {
            observer.onGameEnded(winner);
        }
    }
    
    /**
     * Gets statistics about the current game.
     */
    public String getGameStatistics() {
        if (game == null) return "No game in progress";
        
        return String.format(
            "Game Statistics:\n" +
            "State: %s\n" +
            "Current Player: %s\n" +
            "Player 1 Ships: %d/%d\n" +
            "Player 2 Ships: %d/%d\n" +
            "Player 1 Shots: %d\n" +
            "Player 2 Shots: %d",
            game.getState(),
            game.getCurrentPlayer().getName(),
            game.getPlayer1().getRemainingShips(), game.getPlayer1().getBoard().getShips().size(),
            game.getPlayer2().getRemainingShips(), game.getPlayer2().getBoard().getShips().size(),
            game.getShotCount(game.getPlayer1()),
            game.getShotCount(game.getPlayer2())
        );
    }
}
