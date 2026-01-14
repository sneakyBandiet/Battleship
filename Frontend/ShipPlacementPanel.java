package Frontend;

import Backend.Board;
import Backend.Ship;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.ArrayList;
import java.util.List;

public class ShipPlacementPanel extends JPanel {
    private Board board;
    private int playerNum;  // 1 or 2
    private int cellSize = 40;
    private boolean[][] occupied = new boolean[10][10];
    private List<PlacedShip> placedShips = new ArrayList<>();
    
    private int[] shipsToPlace = {5, 4, 3, 3, 2};  // Ship sizes
    private int currentShipIndex = 0;
    private boolean horizontal = true;
    private int hoveredX = -1, hoveredY = -1;
    
    private Runnable onPlacementComplete;
    private Runnable onCancel;

    public ShipPlacementPanel(Board board, int playerNum, Runnable onComplete, Runnable onCancelCallback) {
        this.board = board;
        this.playerNum = playerNum;
        this.onPlacementComplete = onComplete;
        this.onCancel = onCancelCallback;
        
        // Clear visual ships (they're already in the backend board, we just don't show them)
        placedShips.clear();
        
        setLayout(new BorderLayout());
        setBackground(new Color(10, 25, 60));
        setPreferredSize(new Dimension(450, 550));
        
        // Top panel with leave button
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setOpaque(false);
        topPanel.setBorder(BorderFactory.createEmptyBorder(5, 5, 5, 5));
        
        JButton leaveButton = new JButton("Leave Game");
        leaveButton.setFont(new Font("Arial", Font.BOLD, 14));
        leaveButton.addActionListener(e -> {
            int choice = JOptionPane.showConfirmDialog(
                this,
                "Are you sure you want to leave?",
                "Leave Game",
                JOptionPane.YES_NO_OPTION
            );
            if (choice == JOptionPane.YES_OPTION && onCancel != null) {
                onCancel.run();
            }
        });
        topPanel.add(leaveButton, BorderLayout.WEST);
        
        JLabel titleLabel = new JLabel("Player " + playerNum + " - Ship Placement", SwingConstants.CENTER);
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 18));
        topPanel.add(titleLabel, BorderLayout.CENTER);
        
        add(topPanel, BorderLayout.NORTH);
        
        // Game panel with grid
        JPanel gamePanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                paintGameBoard(g);
            }
        };
        gamePanel.setBackground(new Color(10, 25, 60));
        gamePanel.setPreferredSize(new Dimension(450, 520));
        gamePanel.setFocusable(true);
        add(gamePanel, BorderLayout.CENTER);
        
        gamePanel.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                gamePanel.requestFocus();  // Grab focus when mouse enters
            }
            
            @Override
            public void mouseClicked(MouseEvent e) {
                handleClick(e.getX(), e.getY());
            }
            
            @Override
            public void mouseReleased(MouseEvent e) {
                hoveredX = -1;
                hoveredY = -1;
                gamePanel.repaint();
            }
        });
        
        gamePanel.addMouseMotionListener(new MouseAdapter() {
            @Override
            public void mouseMoved(MouseEvent e) {
                hoveredX = e.getX() / cellSize;
                hoveredY = e.getY() / cellSize;
                if (hoveredX >= 10) hoveredX = -1;
                if (hoveredY >= 10) hoveredY = -1;
                gamePanel.repaint();
            }
        });
        
        gamePanel.addKeyListener(new java.awt.event.KeyAdapter() {
            @Override
            public void keyPressed(java.awt.event.KeyEvent e) {
                if (e.getKeyCode() == java.awt.event.KeyEvent.VK_R) {
                    horizontal = !horizontal;
                    System.out.println("Ship rotation: " + (horizontal ? "HORIZONTAL" : "VERTICAL"));
                    gamePanel.repaint();
                } else if (e.getKeyCode() == java.awt.event.KeyEvent.VK_ESCAPE) {
                    int choice = JOptionPane.showConfirmDialog(
                        ShipPlacementPanel.this,
                        "Are you sure you want to leave?",
                        "Leave Game",
                        JOptionPane.YES_NO_OPTION
                    );
                    if (choice == JOptionPane.YES_OPTION && onCancel != null) {
                        onCancel.run();
                    }
                }
            }
        });
        gamePanel.setFocusable(true);
    }
    
    private void paintGameBoard(Graphics g) {
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        
        // Draw grid
        g2.setColor(new Color(50, 100, 150));
        g2.setStroke(new BasicStroke(1));
        for (int i = 0; i <= 10; i++) {
            g2.drawLine(i * cellSize, 0, i * cellSize, 10 * cellSize);
            g2.drawLine(0, i * cellSize, 10 * cellSize, i * cellSize);
        }
        
        // Draw placed ships (only for current player's feedback during placement)
        g2.setColor(new Color(100, 150, 200));
        for (PlacedShip ship : placedShips) {
            if (ship.isHorizontal) {
                g2.fillRect(ship.col * cellSize + 2, ship.row * cellSize + 2,
                           ship.size * cellSize - 4, cellSize - 4);
            } else {
                g2.fillRect(ship.col * cellSize + 2, ship.row * cellSize + 2,
                           cellSize - 4, ship.size * cellSize - 4);
            }
        }
        
        // After all ships placed, show a "Ready" message
        if (currentShipIndex >= shipsToPlace.length) {
            g2.setColor(new Color(0, 0, 0, 150));
            g2.fillRect(0, 0, 450, 520);
            g2.setColor(new Color(100, 255, 100));
            g2.setFont(new Font("Arial", Font.BOLD, 24));
            FontMetrics fm = g2.getFontMetrics();
            String msg = "Ready! Click to continue...";
            int x = (450 - fm.stringWidth(msg)) / 2;
            int y = (520 + fm.getAscent()) / 2;
            g2.drawString(msg, x, y);
        }
        
        // Draw preview of next ship
        if (currentShipIndex < shipsToPlace.length && hoveredX >= 0 && hoveredY >= 0) {
            int shipSize = shipsToPlace[currentShipIndex];
            if (canPlaceShip(hoveredY, hoveredX, shipSize, horizontal)) {
                g2.setColor(new Color(100, 255, 100, 100));
            } else {
                g2.setColor(new Color(255, 100, 100, 100));
            }
            
            if (horizontal) {
                g2.fillRect(hoveredX * cellSize + 2, hoveredY * cellSize + 2,
                           shipSize * cellSize - 4, cellSize - 4);
            } else {
                g2.fillRect(hoveredX * cellSize + 2, hoveredY * cellSize + 2,
                           cellSize - 4, shipSize * cellSize - 4);
            }
        }
        
        // Draw labels
        g2.setColor(Color.WHITE);
        g2.setFont(new Font("Arial", Font.BOLD, 16));
        g2.drawString("Place your ships", 10, 430);
        if (currentShipIndex < shipsToPlace.length) {
            g2.drawString("Ship size: " + shipsToPlace[currentShipIndex] + " (Press R to rotate)", 10, 455);
        } else {
            g2.setColor(new Color(100, 255, 100));
            g2.drawString("All ships placed! Click to continue.", 10, 455);
        }
        g2.setColor(Color.WHITE);
        g2.drawString("Progress: " + currentShipIndex + "/" + shipsToPlace.length, 10, 480);
    }

    private void handleClick(int x, int y) {
        System.out.println("Click detected at (" + x + "," + y + ") - currentShipIndex: " + currentShipIndex + ", shipsToPlace.length: " + shipsToPlace.length);
        
        // If all ships placed, any click triggers completion
        if (currentShipIndex >= shipsToPlace.length) {
            System.out.println("All ships placed! Triggering completion...");
            onPlacementComplete.run();
            return;
        }
        
        int col = x / cellSize;
        int row = y / cellSize;
        
        System.out.println("Trying to place ship at col=" + col + ", row=" + row);
        
        if (col >= 10 || row >= 10) {
            System.out.println("Click outside grid bounds");
            return;
        }
        
        int shipSize = shipsToPlace[currentShipIndex];
        
        // Check if placement is valid
        if (!canPlaceShip(row, col, shipSize, horizontal)) {
            System.out.println("Can't place ship there!");
            JOptionPane.showMessageDialog(this, "Can't place ship there!");
            return;
        }
        
        // Place the ship
        placeShip(row, col, shipSize, horizontal);
        currentShipIndex++;
        
        if (currentShipIndex >= shipsToPlace.length) {
            System.out.println("Player " + playerNum + " finished placing all ships!");
        }
        repaint();
    }

    private boolean canPlaceShip(int row, int col, int size, boolean isHorizontal) {
        if (isHorizontal) {
            if (col + size > 10) return false;
            for (int c = col; c < col + size; c++) {
                if (occupied[row][c]) return false;
            }
        } else {
            if (row + size > 10) return false;
            for (int r = row; r < row + size; r++) {
                if (occupied[r][col]) return false;
            }
        }
        return true;
    }

    private void placeShip(int row, int col, int size, boolean isHorizontal) {
        // Actually place the ship on the Board backend FIRST
        Ship ship = new Ship(size);
        boolean success = board.placeShip(ship, col, row, isHorizontal);
        
        if (!success) {
            System.err.println("Failed to place ship on board at (" + col + "," + row + ")");
            JOptionPane.showMessageDialog(this, "Failed to place ship (backend error)");
            return;  // Don't proceed if backend fails
        }
        
        // Mark cells as occupied locally for UI
        if (isHorizontal) {
            for (int c = col; c < col + size; c++) {
                occupied[row][c] = true;
            }
        } else {
            for (int r = row; r < row + size; r++) {
                occupied[r][col] = true;
            }
        }
        
        // Store the ship for rendering
        placedShips.add(new PlacedShip(row, col, size, isHorizontal));
        System.out.println("Player " + playerNum + " placed ship of size " + size + " at (" + col + "," + row + ") " + (isHorizontal ? "horizontal" : "vertical"));
    }

    static class PlacedShip {
        int row, col, size;
        boolean isHorizontal;
        
        PlacedShip(int row, int col, int size, boolean isHorizontal) {
            this.row = row;
            this.col = col;
            this.size = size;
            this.isHorizontal = isHorizontal;
        }
    }
}
