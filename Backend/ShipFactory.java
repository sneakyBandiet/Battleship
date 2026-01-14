package Backend;

import java.util.HashMap;
import java.util.Map;

/**
 * Factory pattern for creating ships of different types.
 * Ensures consistent ship creation and manages ship type metadata.
 * 
 * Design Pattern: Factory (Creational Pattern)
 * Purpose: Centralizes ship creation logic and ensures ships are created
 *          with correct attributes based on their type.
 */
public class ShipFactory {
    private static ShipFactory instance;
    private Map<ShipType, Integer> shipCounts;
    
    private ShipFactory() {
        shipCounts = new HashMap<>();
    }
    
    /**
     * Gets the singleton instance of ShipFactory.
     */
    public static ShipFactory getInstance() {
        if (instance == null) {
            instance = new ShipFactory();
        }
        return instance;
    }
    
    /**
     * Creates a ship of the specified type.
     * 
     * @param type The type of ship to create
     * @return A new Ship instance with appropriate length and name
     */
    public Ship createShip(ShipType type) {
        Ship ship = new Ship(type.getLength(), type.getName());
        shipCounts.put(type, shipCounts.getOrDefault(type, 0) + 1);
        return ship;
    }
    
    /**
     * Creates a complete fleet of all ship types.
     * 
     * @return Array of ships representing a full fleet
     */
    public Ship[] createFleet() {
        ShipType[] types = ShipType.values();
        Ship[] fleet = new Ship[types.length];
        for (int i = 0; i < types.length; i++) {
            fleet[i] = createShip(types[i]);
        }
        return fleet;
    }
    
    /**
     * Creates a ship with custom length (for backwards compatibility).
     */
    public Ship createShip(int length) {
        return new Ship(length, "Custom Ship");
    }
    
    /**
     * Gets the number of ships created of a specific type.
     */
    public int getShipCount(ShipType type) {
        return shipCounts.getOrDefault(type, 0);
    }
    
    /**
     * Resets the factory statistics.
     */
    public void reset() {
        shipCounts.clear();
    }
    
    /**
     * Gets statistics about created ships.
     */
    public Map<ShipType, Integer> getStatistics() {
        return new HashMap<>(shipCounts);
    }
}
