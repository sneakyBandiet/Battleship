package Backend;

/**
 * Represents a coordinate position on the game board.
 * Provides utility methods for position manipulation and validation.
 */
public class Position {
    private final int x;
    private final int y;
    
    public Position(int x, int y) {
        this.x = x;
        this.y = y;
    }
    
    public int getX() { return x; }
    public int getY() { return y; }
    
    /**
     * Checks if this position is within valid board bounds (0-9).
     */
    public boolean isValid() {
        return x >= 0 && x < 10 && y >= 0 && y < 10;
    }
    
    /**
     * Returns a new Position offset by the given deltas.
     */
    public Position offset(int dx, int dy) {
        return new Position(x + dx, y + dy);
    }
    
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Position)) return false;
        Position other = (Position) obj;
        return x == other.x && y == other.y;
    }
    
    @Override
    public int hashCode() {
        return 31 * x + y;
    }
    
    @Override
    public String toString() {
        return String.format("(%d,%d)", x, y);
    }
}
