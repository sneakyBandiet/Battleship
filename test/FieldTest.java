package test;

import Backend.*;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the Field class.
 * Tests field state, ship placement, and shot tracking.
 */
public class FieldTest {
    
    @Test
    @DisplayName("New field has no ship")
    public void testNewFieldNoShip() {
        Field field = new Field();
        assertFalse(field.hasShip());
        assertFalse(field.wasShot());
    }
    
    @Test
    @DisplayName("Field can hold a ship")
    public void testFieldWithShip() {
        Field field = new Field();
        Ship ship = new Ship(3, "Cruiser");
        
        field.setShip(ship);
        assertTrue(field.hasShip());
        assertEquals(ship, field.getShip());
    }
    
    @Test
    @DisplayName("Field can be marked as shot")
    public void testFieldShot() {
        Field field = new Field();
        assertFalse(field.wasShot());
        
        field.markAsShot();
        assertTrue(field.wasShot());
    }
    
    @Test
    @DisplayName("Field symbol for empty water")
    public void testSymbolEmptyWater() {
        Field field = new Field();
        assertEquals('~', field.getSymbol(true));
        assertEquals('~', field.getSymbol(false));
    }
    
    @Test
    @DisplayName("Field symbol for ship (visible)")
    public void testSymbolShipVisible() {
        Field field = new Field();
        Ship ship = new Ship(3, "Cruiser");
        field.setShip(ship);
        
        assertEquals('#', field.getSymbol(true));
    }
    
    @Test
    @DisplayName("Field symbol for ship (hidden)")
    public void testSymbolShipHidden() {
        Field field = new Field();
        Ship ship = new Ship(3, "Cruiser");
        field.setShip(ship);
        
        assertEquals('~', field.getSymbol(false));
    }
    
    @Test
    @DisplayName("Field symbol for hit")
    public void testSymbolHit() {
        Field field = new Field();
        Ship ship = new Ship(3, "Cruiser");
        field.setShip(ship);
        field.markAsShot();
        
        assertEquals('X', field.getSymbol(true));
        assertEquals('X', field.getSymbol(false));
    }
    
    @Test
    @DisplayName("Field symbol for miss")
    public void testSymbolMiss() {
        Field field = new Field();
        field.markAsShot();
        
        assertEquals('O', field.getSymbol(true));
        assertEquals('O', field.getSymbol(false));
    }
}
