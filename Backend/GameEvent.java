package Backend;

/**
 * Represents a game event with associated data.
 * Used by the Observer pattern to encapsulate event information.
 */
public class GameEvent {
    public enum EventType {
        SHOT_FIRED,
        TURN_CHANGED,
        SHIP_PLACED,
        GAME_STATE_CHANGED,
        GAME_ENDED
    }
    
    private final EventType type;
    private final Object data;
    private final long timestamp;
    
    public GameEvent(EventType type, Object data) {
        this.type = type;
        this.data = data;
        this.timestamp = System.currentTimeMillis();
    }
    
    public EventType getType() { return type; }
    public Object getData() { return data; }
    public long getTimestamp() { return timestamp; }
    
    @Override
    public String toString() {
        return String.format("GameEvent[type=%s, timestamp=%d]", type, timestamp);
    }
}
