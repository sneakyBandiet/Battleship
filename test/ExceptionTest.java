package test;

import Backend.*;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for custom exception classes.
 */
public class ExceptionTest {
    
    @Test
    @DisplayName("InvalidPlacementException with position")
    public void testInvalidPlacementException() {
        InvalidPlacementException ex = new InvalidPlacementException(
            "Ship out of bounds", 8, 0, true, 3);
        
        assertEquals("Ship out of bounds", ex.getMessage());
        assertEquals(8, ex.getX());
        assertEquals(0, ex.getY());
        assertTrue(ex.isHorizontal());
        assertEquals(3, ex.getShipLength());
    }
    
    @Test
    @DisplayName("InvalidPlacementException simple")
    public void testInvalidPlacementExceptionSimple() {
        InvalidPlacementException ex = new InvalidPlacementException("Invalid placement");
        assertEquals("Invalid placement", ex.getMessage());
    }
    
    @Test
    @DisplayName("InvalidShotException with position")
    public void testInvalidShotException() {
        InvalidShotException ex = new InvalidShotException("Already shot", 5, 5);
        
        assertEquals("Already shot", ex.getMessage());
        assertEquals(5, ex.getX());
        assertEquals(5, ex.getY());
    }
    
    @Test
    @DisplayName("InvalidShotException simple")
    public void testInvalidShotExceptionSimple() {
        InvalidShotException ex = new InvalidShotException("Out of bounds");
        assertEquals("Out of bounds", ex.getMessage());
    }
    
    @Test
    @DisplayName("GameStateException with state info")
    public void testGameStateException() {
        GameStateException ex = new GameStateException(
            "Cannot shoot during setup", "SETUP", "fireShot");
        
        assertEquals("Cannot shoot during setup", ex.getMessage());
        assertEquals("SETUP", ex.getCurrentState());
        assertEquals("fireShot", ex.getAttemptedAction());
    }
    
    @Test
    @DisplayName("GameStateException simple")
    public void testGameStateExceptionSimple() {
        GameStateException ex = new GameStateException("Invalid state");
        assertEquals("Invalid state", ex.getMessage());
    }
}
