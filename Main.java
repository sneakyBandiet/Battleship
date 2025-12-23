import Backend.Board;
import Backend.Ship;
public class Main {
    public static void main(String[] args) {
        Board board = new Board();
        Ship boot = new Ship(3, "Small D. Boat");
        
        // Teste Platzieren
        boolean wasPlaced = board.placeShip(boot, 0, 0, true); // auf A0, A1, A2
        System.out.println("Ship placed: " + wasPlaced);
        
        board.display(true); // Sollte das Schiff zeigen
        
        // Teste Schuss
        int result = board.shoot(0, 0); // Schuss auf A0
        System.out.println("Shot result: " + result); // Sollte 1 (Treffer) sein
        
        board.display(true); // Sollte ein X bei A0 zeigen
    }
}