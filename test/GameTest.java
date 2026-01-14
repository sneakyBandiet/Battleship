package test;

import Backend.*;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the Game class.
 * Tests game state management and turn coordination.
 */
public class GameTest {
    private Game game;
    
    @BeforeEach
    public void setUp() {
        game = new Game("Player 1", "Player 2");
    }
    
    @Test
    @DisplayName("Game initialization")
    public void testGameInitialization() {
        assertEquals("Player 1", game.getPlayer1().getName());
        assertEquals("Player 2", game.getPlayer2().getName());
        assertEquals(game.getPlayer1(), game.getCurrentPlayer());
        assertEquals(Game.GameState.SETUP, game.getState());
    }
    
    @Test
    @DisplayName("Start game transitions state")
    public void testStartGame() throws GameStateException {
        game.startGame();
        assertEquals(Game.GameState.IN_PROGRESS, game.getState());
    }
    
    @Test
    @DisplayName("Cannot start game twice")
    public void testCannotStartGameTwice() throws GameStateException {
        game.startGame();
        assertThrows(GameStateException.class, () -> game.startGame());
    }
    
    @Test
    @DisplayName("Switch turns")
    public void testSwitchTurn() throws GameStateException {
        game.startGame();
        Player firstPlayer = game.getCurrentPlayer();
        
        game.switchTurn();
        Player secondPlayer = game.getCurrentPlayer();
        
        assertNotEquals(firstPlayer, secondPlayer);
        
        game.switchTurn();
        assertEquals(firstPlayer, game.getCurrentPlayer());
    }
    
    @Test
    @DisplayName("Cannot switch turns during setup")
    public void testCannotSwitchTurnsDuringSetup() {
        assertThrows(GameStateException.class, () -> game.switchTurn());
    }
    
    @Test
    @DisplayName("Get opponent")
    public void testGetOpponent() {
        Player current = game.getCurrentPlayer();
        Player opponent = game.getOpponent();
        
        assertNotEquals(current, opponent);
        assertTrue(opponent == game.getPlayer1() || opponent == game.getPlayer2());
    }
    
    @Test
    @DisplayName("Record and check shots")
    public void testShotRecording() {
        Position pos1 = new Position(0, 0);
        Position pos2 = new Position(5, 5);
        
        assertFalse(game.hasShot(pos1));
        
        game.recordShot(pos1);
        assertTrue(game.hasShot(pos1));
        assertFalse(game.hasShot(pos2));
        
        game.recordShot(pos2);
        assertTrue(game.hasShot(pos2));
    }
    
    @Test
    @DisplayName("Check win condition")
    public void testWinCondition() throws GameStateException {
        game.startGame();
        
        // Place and sink all ships for player 2
        Board p2Board = game.getPlayer2().getBoard();
        Ship ship = new Ship(1, "Test");
        p2Board.placeShip(ship, 0, 0, true);
        p2Board.shoot(0, 0); // Sink the ship
        
        assertTrue(game.checkWinCondition());
        assertEquals(Game.GameState.FINISHED, game.getState());
        assertEquals(game.getPlayer1(), game.getWinner());
    }
    
    @Test
    @DisplayName("Get shot count")
    public void testGetShotCount() {
        assertEquals(0, game.getShotCount(game.getPlayer1()));
        
        game.recordShot(new Position(0, 0));
        game.recordShot(new Position(1, 1));
        
        assertEquals(2, game.getShotCount(game.getCurrentPlayer()));
    }
}
