package Frontend;
import Backend.Board;
import Backend.Field;
import Backend.Ship;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class UI extends JFrame {
    private Board gameboard;
    private JButton[][] buttons = new JButton[10][10];

    public UI () {
        gameboard = new Board();
        this.setTitle("Battleship by Pascal and Mike");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(600, 600);  // Window size
        this.setLayout(new BorderLayout());  // Layout for the whole window
        JButton startButton = new JButton("Start Game");
        startButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                startGame();
            }
        });
        this.add(startButton, BorderLayout.NORTH);  // Add start button at the top        
        this.setVisible(true);  // Show the window      
    }
    private void startGame(){
        // Create the board panel (a sub-panel for the grid)
        JPanel boardPanel = new JPanel(new GridLayout(10, 10));
        for (int y = 0; y < 10; y++) {
            for (int x = 0; x < 10; x++) {
                JButton button = new JButton();
                button.setBackground(Color.BLUE);  // Blue for water
                button.setFont(new Font("Monospaced", Font.PLAIN, 20));
                final int fx = x;  // Final for listener
                final int fy = y;
                button.addActionListener(new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        // For now, just print (we'll add shooting later)
                        int result = gameboard.shoot(fx, fy);  // Shoot at the clicked position
                        updateBoardDisplay();  // Refresh the buttons to show changes
                        if (result == 1) {
                            JOptionPane.showMessageDialog(UI.this, "Hit!");                                                 
                        } else if (result == 0) {
                            JOptionPane.showMessageDialog(UI.this, "Miss!");
                        } else if (result == 2) {
                            JOptionPane.showMessageDialog(UI.this, "Sunk!");
                        } else {
                            JOptionPane.showMessageDialog(UI.this, "Already shot!");
                        }                        
                    }
                });
                buttons[y][x] = button;
                boardPanel.add(button);
            }
        }
        this.add(boardPanel, BorderLayout.CENTER);  // Add grid to center of window
        this.setVisible(true);  // Show the window
    }

    public void placeShip(Ship ship, Field field) {
        // Logic to place a ship on the board
        //gameboard.placeShip(ship, field); // Assuming you have a placeShip method in Board
    }

    public void makeMove(Field field) {
        // Logic for making a move
        //gameboard.makeMove(field); // Assuming you have a makeMove method in Board
    }

    private void updateBoardDisplay() {
        for (int y = 0; y < 10; y++) {
            for (int x = 0; x < 10; x++) {
                Field field = gameboard.getField(x, y);  // Get field from board
                char symbol = field.getSymbol(true);  // true = show ships
                buttons[y][x].setText(String.valueOf(symbol));
                if (field.wasShot()) {
                    buttons[y][x].setEnabled(false);  // Disable shot buttons
                }
            }
        }
    } 
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new UI());  // Safe way to start GUI
    }
}