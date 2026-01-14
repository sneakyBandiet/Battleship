package test;

import Backend.*;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the Ship class.
 * Tests ship creation, hit tracking, and sinking logic.
 */
public class ShipTest {
    
    @Test
    @DisplayName("Ship creation with length and name")
    public void testShipCreation() {
        Ship ship = new Ship(5, "Carrier");
        assertEquals(5, ship.getLength());
        assertEquals("Carrier", ship.getName());
        assertFalse(ship.isSunk());
    }
    
    @Test
    @DisplayName("Ship creation with length only")
    public void testShipCreationLengthOnly() {
        Ship ship = new Ship(3);
        assertEquals(3, ship.getLength());
        assertEquals("Unnamed Ship", ship.getName());
    }
    
    @Test
    @DisplayName("Ship hit tracking")
    public void testShipHits() {
        Ship ship = new Ship(3, "Cruiser");
        
        ship.hit();
        assertFalse(ship.isSunk());
        
        ship.hit();
        assertFalse(ship.isSunk());
        
        ship.hit();
        assertTrue(ship.isSunk());
    }
    
    @Test
    @DisplayName("Ship cannot be hit more than its length")
    public void testShipExcessiveHits() {
        Ship ship = new Ship(2, "Destroyer");
        
        ship.hit();
        ship.hit();
        assertTrue(ship.isSunk());
        
        // Additional hits should not cause issues
        ship.hit();
        ship.hit();
        assertTrue(ship.isSunk());
    }
    
    @Test
    @DisplayName("Newly created ship is not sunk")
    public void testNewShipNotSunk() {
        Ship ship = new Ship(4, "Battleship");
        assertFalse(ship.isSunk());
    }
}
