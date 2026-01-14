package Backend;
public class Field {
    private Ship placedShip;
    private boolean isShot;

    public Field() {
        this.placedShip = null;
        this.isShot = false;
    }
    
    public void setShip(Ship ship){
        this.placedShip = ship;
    }
    public Ship getShip(){
        return this.placedShip;
    }
    public void markAsShot(){
        this.isShot = true;
    }
    public boolean hasShip(){
        return this.placedShip != null;
    }
    // True if this cell has been targeted, regardless of ship presence
    public boolean wasShot(){
        return this.isShot;
    }
    public char getSymbol(boolean zeigeSchiffe) {
        if (wasShot() && hasShip()) return 'X'; // Hit on ship
        if (wasShot() && !hasShip()) return 'O'; // Miss
        if (hasShip() && zeigeSchiffe) return '#'; // Ship visible
        return '~'; // Water / Hidden
    }

}