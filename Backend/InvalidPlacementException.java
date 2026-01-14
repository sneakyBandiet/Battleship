package Backend;

/**
 * Exception thrown when attempting an invalid ship placement.
 * This includes placements that go out of bounds, overlap with existing ships,
 * or violate game rules.
 */
public class InvalidPlacementException extends Exception {
    private int x;
    private int y;
    private boolean horizontal;
    private int shipLength;
    
    public InvalidPlacementException(String message) {
        super(message);
    }
    
    public InvalidPlacementException(String message, int x, int y, boolean horizontal, int shipLength) {
        super(message);
        this.x = x;
        this.y = y;
        this.horizontal = horizontal;
        this.shipLength = shipLength;
    }
    
    public int getX() { return x; }
    public int getY() { return y; }
    public boolean isHorizontal() { return horizontal; }
    public int getShipLength() { return shipLength; }
    
    @Override
    public String toString() {
        return String.format("InvalidPlacementException: %s [position=(%d,%d), orientation=%s, length=%d]",
                getMessage(), x, y, horizontal ? "horizontal" : "vertical", shipLength);
    }
}
