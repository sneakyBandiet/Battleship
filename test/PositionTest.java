package test;

import Backend.*;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for Position class.
 * Tests coordinate handling and validation.
 */
public class PositionTest {
    
    @Test
    @DisplayName("Position creation")
    public void testPositionCreation() {
        Position pos = new Position(3, 5);
        assertEquals(3, pos.getX());
        assertEquals(5, pos.getY());
    }
    
    @Test
    @DisplayName("Valid positions")
    public void testValidPositions() {
        assertTrue(new Position(0, 0).isValid());
        assertTrue(new Position(5, 5).isValid());
        assertTrue(new Position(9, 9).isValid());
    }
    
    @Test
    @DisplayName("Invalid positions")
    public void testInvalidPositions() {
        assertFalse(new Position(-1, 5).isValid());
        assertFalse(new Position(5, -1).isValid());
        assertFalse(new Position(10, 5).isValid());
        assertFalse(new Position(5, 10).isValid());
    }
    
    @Test
    @DisplayName("Position offset")
    public void testOffset() {
        Position pos = new Position(5, 5);
        Position offset = pos.offset(2, -3);
        
        assertEquals(7, offset.getX());
        assertEquals(2, offset.getY());
    }
    
    @Test
    @DisplayName("Position equality")
    public void testEquality() {
        Position pos1 = new Position(3, 5);
        Position pos2 = new Position(3, 5);
        Position pos3 = new Position(5, 3);
        
        assertEquals(pos1, pos2);
        assertNotEquals(pos1, pos3);
    }
    
    @Test
    @DisplayName("Position hashCode consistency")
    public void testHashCode() {
        Position pos1 = new Position(3, 5);
        Position pos2 = new Position(3, 5);
        
        assertEquals(pos1.hashCode(), pos2.hashCode());
    }
    
    @Test
    @DisplayName("Position toString")
    public void testToString() {
        Position pos = new Position(3, 5);
        assertEquals("(3,5)", pos.toString());
    }
}
