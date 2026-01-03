package Backend;
public class Ship {
    private int length;
    private int hits;
    private String name;

    public Ship(int length, String name) {
        this.length = length;
        this.name = name;
        this.hits = 0;        
    }

    public Ship(int length) {
        this(length, "Unnamed Ship");
    }
    public void hit() {
        if(hits < length) {
            hits++;
        }
    }
    public boolean isSunk() {
        return hits >= length;
    }
    public String getName() {
        return name;
    }
    public int getLength() {
        return length;
    }
}