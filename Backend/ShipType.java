package Backend;

/**
 * Enum representing different types of ships in Battleship.
 * Each type has a specific length and display name.
 */
public enum ShipType {
    CARRIER("Carrier", 5),
    BATTLESHIP("Battleship", 4),
    CRUISER("Cruiser", 3),
    SUBMARINE("Submarine", 3),
    DESTROYER("Destroyer", 2);
    
    private final String name;
    private final int length;
    
    ShipType(String name, int length) {
        this.name = name;
        this.length = length;
    }
    
    public String getName() { return name; }
    public int getLength() { return length; }
    
    @Override
    public String toString() {
        return name + " (length: " + length + ")";
    }
    
    /**
     * Returns all ship types in order for initial ship placement.
     */
    public static ShipType[] getPlacementOrder() {
        return values();
    }
}
