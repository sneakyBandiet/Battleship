package Backend;
import java.util.ArrayList;
import java.util.List;

public class Board {
    private Field[][] fields = new Field[10][10];
    private List<Ship> ships = new ArrayList<>();

    public Board() {
        for (int y = 0; y < 10; y++) {
            for (int x = 0; x < 10; x++) {
                fields[y][x] = new Field();
            }
        }
    }

    // --- LOGIK: PLATZIEREN ---
    // x/y sind Startkoordinaten (0-9), horizontal = true heißt nach rechts
    public boolean placeShip(Ship ship, int x, int y, boolean horicontal) {
        // 1. Prüfen: Ist das Schiff innerhalb des Brettes?
        if (horicontal) {
            if (x + ship.getLength() > 10) return false; // Ragt rechts raus
        } else {
            if (y + ship.getLength() > 10) return false; // Ragt unten raus
        }

        // 2. Prüfen: Ist da schon ein Schiff? (Kollision)
        for (int i = 0; i < ship.getLength(); i++) {
            int px = horicontal ? x + i : x;
            int py = horicontal ? y : y + i;
            
            if (fields[py][px].hasShip()) {
                return false; // Platz belegt!
            }
            // HIER könntest du später auch die Abstandsregel prüfen!
        }

        // 3. Wenn wir hier sind, ist alles okay -> Schiff wirklich setzen
        for (int i = 0; i < ship.getLength(); i++) {
            int px = horicontal ? x + i : x;
            int py = horicontal ? y : y + i;
            fields[py][px].setShip(ship);
        }
        ships.add(ship);  // Track the ship
        return true;
    }
    public Field getField(int x, int y) {
        return fields[y][x];
    }

    // --- LOGIK: SCHIESSEN ---
    // Rückgabe: 0=Daneben, 1=Treffer, 2=Versenkt
    public int shoot(int x, int y) {
        Field field = fields[y][x];
        
        if (field.wasShot()) {
            System.out.println("Hier hast du schon geschossen!");
            return 0; // Oder Fehler werfen
        }
        
        field.markAsShot();

        if (field.hasShip()) {
            Ship s = field.getShip();
            s.hit();
            if (s.isSunk()) {
                return 2; // Versenkt!
            }
            return 1; // Treffer!
        }
        return 0; // Wasser
    }
    
    // Anzeigemethode (wie vorher besprochen) hier einfügen...
    public void display(boolean showShips) {
        System.out.println("  0 1 2 3 4 5 6 7 8 9");
        for (int y = 0; y < 10; y++) {
            System.out.print((char)('A' + y) + " "); // Buchstaben A-J als Zeilen
            for (int x = 0; x < 10; x++) {
                System.out.print(fields[y][x].getSymbol(showShips) + " ");
            }
            System.out.println();
        }
    }
    
    public List<Ship> getShips() {
        return ships;
    }
    
    public boolean allShipsSunk() {
        for (Ship ship : ships) {
            if (!ship.isSunk()) {
                return false;
            }
        }
        return true;
    }
}