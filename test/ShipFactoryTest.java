package test;

import Backend.*;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the ShipFactory class.
 * Tests factory pattern implementation and ship creation.
 */
public class ShipFactoryTest {
    private ShipFactory factory;
    
    @BeforeEach
    public void setUp() {
        factory = ShipFactory.getInstance();
        factory.reset();
    }
    
    @Test
    @DisplayName("Factory is singleton")
    public void testSingleton() {
        ShipFactory factory1 = ShipFactory.getInstance();
        ShipFactory factory2 = ShipFactory.getInstance();
        assertSame(factory1, factory2);
    }
    
    @Test
    @DisplayName("Create ship by type")
    public void testCreateShipByType() {
        Ship carrier = factory.createShip(ShipType.CARRIER);
        assertEquals(5, carrier.getLength());
        assertEquals("Carrier", carrier.getName());
        
        Ship destroyer = factory.createShip(ShipType.DESTROYER);
        assertEquals(2, destroyer.getLength());
        assertEquals("Destroyer", destroyer.getName());
    }
    
    @Test
    @DisplayName("Create ship by custom length")
    public void testCreateShipByLength() {
        Ship custom = factory.createShip(7);
        assertEquals(7, custom.getLength());
        assertEquals("Custom Ship", custom.getName());
    }
    
    @Test
    @DisplayName("Create full fleet")
    public void testCreateFleet() {
        Ship[] fleet = factory.createFleet();
        assertEquals(5, fleet.length);
        
        // Verify all ship types are present
        assertEquals(ShipType.CARRIER.getLength(), fleet[0].getLength());
        assertEquals(ShipType.BATTLESHIP.getLength(), fleet[1].getLength());
        assertEquals(ShipType.CRUISER.getLength(), fleet[2].getLength());
        assertEquals(ShipType.SUBMARINE.getLength(), fleet[3].getLength());
        assertEquals(ShipType.DESTROYER.getLength(), fleet[4].getLength());
    }
    
    @Test
    @DisplayName("Track ship creation statistics")
    public void testStatistics() {
        factory.createShip(ShipType.CARRIER);
        factory.createShip(ShipType.CARRIER);
        factory.createShip(ShipType.DESTROYER);
        
        assertEquals(2, factory.getShipCount(ShipType.CARRIER));
        assertEquals(1, factory.getShipCount(ShipType.DESTROYER));
        assertEquals(0, factory.getShipCount(ShipType.BATTLESHIP));
    }
    
    @Test
    @DisplayName("Reset factory statistics")
    public void testReset() {
        factory.createShip(ShipType.CARRIER);
        factory.createShip(ShipType.DESTROYER);
        
        factory.reset();
        
        assertEquals(0, factory.getShipCount(ShipType.CARRIER));
        assertEquals(0, factory.getShipCount(ShipType.DESTROYER));
    }
}
