package Backend;

/**
 * Exception thrown when attempting an invalid shot.
 * This includes shooting at already-targeted positions or out-of-bounds coordinates.
 */
public class InvalidShotException extends Exception {
    private int x;
    private int y;
    
    public InvalidShotException(String message) {
        super(message);
    }
    
    public InvalidShotException(String message, int x, int y) {
        super(message);
        this.x = x;
        this.y = y;
    }
    
    public int getX() { return x; }
    public int getY() { return y; }
    
    @Override
    public String toString() {
        return String.format("InvalidShotException: %s [position=(%d,%d)]", getMessage(), x, y);
    }
}
