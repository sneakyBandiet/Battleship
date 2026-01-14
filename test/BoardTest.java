package test;

import Backend.*;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the Board class.
 * Tests ship placement, shooting logic, and win conditions.
 */
public class BoardTest {
    private Board board;
    
    @BeforeEach
    public void setUp() {
        board = new Board();
    }
    
    @Test
    @DisplayName("New board is empty")
    public void testNewBoard() {
        assertEquals(0, board.getShips().size());
        assertFalse(board.allShipsSunk());
    }
    
    @Test
    @DisplayName("Place ship horizontally within bounds")
    public void testPlaceShipHorizontal() {
        Ship ship = new Ship(3, "Cruiser");
        assertTrue(board.placeShip(ship, 0, 0, true));
        assertEquals(1, board.getShips().size());
    }
    
    @Test
    @DisplayName("Place ship vertically within bounds")
    public void testPlaceShipVertical() {
        Ship ship = new Ship(3, "Cruiser");
        assertTrue(board.placeShip(ship, 0, 0, false));
        assertEquals(1, board.getShips().size());
    }
    
    @Test
    @DisplayName("Cannot place ship out of bounds horizontally")
    public void testPlaceShipOutOfBoundsHorizontal() {
        Ship ship = new Ship(3, "Cruiser");
        assertFalse(board.placeShip(ship, 8, 0, true)); // Would go to x=10
    }
    
    @Test
    @DisplayName("Cannot place ship out of bounds vertically")
    public void testPlaceShipOutOfBoundsVertical() {
        Ship ship = new Ship(3, "Cruiser");
        assertFalse(board.placeShip(ship, 0, 8, false)); // Would go to y=10
    }
    
    @Test
    @DisplayName("Cannot place overlapping ships")
    public void testPlaceOverlappingShips() {
        Ship ship1 = new Ship(3, "Cruiser");
        Ship ship2 = new Ship(3, "Submarine");
        
        assertTrue(board.placeShip(ship1, 0, 0, true)); // x: 0,1,2
        assertFalse(board.placeShip(ship2, 1, 0, true)); // Would overlap at x=1,2
    }
    
    @Test
    @DisplayName("Shoot at empty water")
    public void testShootMiss() {
        int result = board.shoot(5, 5);
        assertEquals(0, result); // Miss
    }
    
    @Test
    @DisplayName("Shoot and hit ship")
    public void testShootHit() {
        Ship ship = new Ship(3, "Cruiser");
        board.placeShip(ship, 0, 0, true);
        
        int result = board.shoot(1, 0);
        assertEquals(1, result); // Hit
        assertFalse(ship.isSunk());
    }
    
    @Test
    @DisplayName("Shoot and sink ship")
    public void testShootSink() {
        Ship ship = new Ship(2, "Destroyer");
        board.placeShip(ship, 0, 0, true);
        
        board.shoot(0, 0); // First hit
        int result = board.shoot(1, 0); // Second hit - sinks
        assertEquals(2, result); // Sunk
        assertTrue(ship.isSunk());
    }
    
    @Test
    @DisplayName("Cannot shoot same position twice")
    public void testShootSamePositionTwice() {
        board.shoot(5, 5);
        int result = board.shoot(5, 5);
        assertEquals(-1, result); // Already shot
    }
    
    @Test
    @DisplayName("All ships sunk condition")
    public void testAllShipsSunk() {
        Ship ship1 = new Ship(2, "Destroyer");
        Ship ship2 = new Ship(2, "Patrol");
        
        board.placeShip(ship1, 0, 0, true);
        board.placeShip(ship2, 0, 2, true);
        
        assertFalse(board.allShipsSunk());
        
        // Sink first ship
        board.shoot(0, 0);
        board.shoot(1, 0);
        assertFalse(board.allShipsSunk());
        
        // Sink second ship
        board.shoot(0, 2);
        board.shoot(1, 2);
        assertTrue(board.allShipsSunk());
    }
    
    @Test
    @DisplayName("Track shot positions")
    public void testShotPositionsTracking() {
        board.shoot(0, 0);
        board.shoot(5, 5);
        board.shoot(9, 9);
        
        assertEquals(3, board.getShotPositions().size());
        assertTrue(board.getShotPositions().contains(new Position(0, 0)));
        assertTrue(board.getShotPositions().contains(new Position(5, 5)));
        assertTrue(board.getShotPositions().contains(new Position(9, 9)));
    }
}
