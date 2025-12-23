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
    public boolean wasShot(){
        return (placedShip!= null) && this.isShot;    
    }
    public char getSymbol(boolean zeigeSchiffe) {
        if (wasShot()) return 'X'; // Treffer
        if (isShot && !hasShip()) return 'O'; // Daneben
        if (hasShip() && zeigeSchiffe) return '#'; // Schiff sichtbar
        return '~'; // Wasser / Versteckt
    }

}