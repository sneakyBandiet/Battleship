package Frontend;

import Backend.ConnectFour;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class ConnectFourPanel extends JPanel {
    private ConnectFour game;
    private JButton[][] cells;
    private JLabel statusLabel;
    private Runnable onExit;
    private static final Color PLAYER1_COLOR = new Color(220, 20, 60); // Red
    private static final Color PLAYER2_COLOR = new Color(255, 215, 0);  // Yellow/Gold
    
    public ConnectFourPanel(Runnable onExitCallback) {
        this.onExit = onExitCallback;
        game = new ConnectFour();
        
        setLayout(new BorderLayout());
        setBackground(new Color(30, 60, 100));
        setPreferredSize(new Dimension(600, 550));
        
        // Top panel with status and controls
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setOpaque(false);
        topPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        JButton backButton = new JButton("Back to Menu");
        backButton.setFont(new Font("Arial", Font.BOLD, 14));
        backButton.addActionListener(e -> onExit.run());
        topPanel.add(backButton, BorderLayout.WEST);
        
        statusLabel = new JLabel("Player 1's Turn (Red)", SwingConstants.CENTER);
        statusLabel.setFont(new Font("Arial", Font.BOLD, 20));
        statusLabel.setForeground(Color.WHITE);
        topPanel.add(statusLabel, BorderLayout.CENTER);
        
        JButton resetButton = new JButton("New Game");
        resetButton.setFont(new Font("Arial", Font.BOLD, 14));
        resetButton.addActionListener(e -> resetGame());
        topPanel.add(resetButton, BorderLayout.EAST);
        
        add(topPanel, BorderLayout.NORTH);
        
        // Game board
        JPanel boardPanel = new JPanel(new GridLayout(game.getRows(), game.getCols(), 5, 5));
        boardPanel.setBackground(new Color(50, 80, 120));
        boardPanel.setBorder(BorderFactory.createEmptyBorder(20, 50, 20, 50));
        
        cells = new JButton[game.getRows()][game.getCols()];
        
        for (int row = 0; row < game.getRows(); row++) {
            for (int col = 0; col < game.getCols(); col++) {
                final int column = col;
                JButton btn = new JButton();
                btn.setBackground(Color.WHITE);
                btn.setOpaque(true);
                btn.setPreferredSize(new Dimension(70, 70));
                btn.setFont(new Font("Arial", Font.BOLD, 24));
                btn.setFocusPainted(false);
                
                // Only add listener to top row buttons for dropping pieces
                if (row == 0) {
                    btn.addActionListener(new ActionListener() {
                        @Override
                        public void actionPerformed(ActionEvent e) {
                            handleMove(column);
                        }
                    });
                    btn.setBorder(BorderFactory.createLineBorder(Color.CYAN, 2));
                } else {
                    btn.setEnabled(false);
                    btn.setBorder(BorderFactory.createLineBorder(new Color(50, 80, 120), 2));
                }
                
                cells[row][col] = btn;
                boardPanel.add(btn);
            }
        }
        
        add(boardPanel, BorderLayout.CENTER);
        
        updateDisplay();
    }
    
    private void handleMove(int col) {
        if (game.isColumnFull(col)) {
            JOptionPane.showMessageDialog(this, "Column is full! Choose another.");
            return;
        }
        
        int currentPlayer = game.getCurrentPlayer();
        
        if (game.dropPiece(col)) {
            updateDisplay();
            
            if (game.checkWin()) {
                showVictory(currentPlayer);
                return;
            }
            
            if (game.isBoardFull()) {
                showDraw();
                return;
            }
            
            game.switchPlayer();
            updateStatus();
        }
    }
    
    private void updateDisplay() {
        for (int row = 0; row < game.getRows(); row++) {
            for (int col = 0; col < game.getCols(); col++) {
                int cell = game.getCell(row, col);
                if (cell == 1) {
                    cells[row][col].setBackground(PLAYER1_COLOR);
                } else if (cell == 2) {
                    cells[row][col].setBackground(PLAYER2_COLOR);
                } else {
                    cells[row][col].setBackground(Color.WHITE);
                }
            }
        }
    }
    
    private void updateStatus() {
        int player = game.getCurrentPlayer();
        if (player == 1) {
            statusLabel.setText("Player 1's Turn (Red)");
            statusLabel.setForeground(PLAYER1_COLOR);
        } else {
            statusLabel.setText("Player 2's Turn (Yellow)");
            statusLabel.setForeground(PLAYER2_COLOR);
        }
    }
    
    private void showVictory(int winner) {
        // Disable all buttons
        for (int row = 0; row < game.getRows(); row++) {
            for (int col = 0; col < game.getCols(); col++) {
                cells[row][col].setEnabled(false);
            }
        }
        
        JDialog dialog = new JDialog((Frame) SwingUtilities.getWindowAncestor(this), "Victory!", true);
        dialog.setUndecorated(true);
        
        JPanel panel = new JPanel(new GridBagLayout());
        panel.setBackground(winner == 1 ? PLAYER1_COLOR : PLAYER2_COLOR);
        panel.setBorder(BorderFactory.createLineBorder(Color.WHITE, 5));
        
        JPanel content = new JPanel();
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));
        content.setOpaque(false);
        
        JLabel title = new JLabel("PLAYER " + winner + " WINS!");
        title.setFont(new Font("Arial", Font.BOLD, 48));
        title.setForeground(Color.WHITE);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JButton playAgainBtn = new JButton("Play Again");
        playAgainBtn.setFont(new Font("Arial", Font.BOLD, 18));
        playAgainBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        playAgainBtn.setPreferredSize(new Dimension(180, 45));
        playAgainBtn.addActionListener(e -> {
            dialog.dispose();
            resetGame();
        });
        
        JButton menuBtn = new JButton("Main Menu");
        menuBtn.setFont(new Font("Arial", Font.BOLD, 18));
        menuBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        menuBtn.setPreferredSize(new Dimension(180, 45));
        menuBtn.addActionListener(e -> {
            dialog.dispose();
            onExit.run();
        });
        
        content.add(title);
        content.add(Box.createVerticalStrut(30));
        content.add(playAgainBtn);
        content.add(Box.createVerticalStrut(15));
        content.add(menuBtn);
        
        panel.add(content);
        dialog.setContentPane(panel);
        dialog.setSize(450, 300);
        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);
    }
    
    private void showDraw() {
        JOptionPane.showMessageDialog(this, "It's a draw! Board is full.");
        resetGame();
    }
    
    private void resetGame() {
        game = new ConnectFour();
        
        // Re-enable top row buttons
        for (int col = 0; col < game.getCols(); col++) {
            cells[0][col].setEnabled(true);
        }
        
        updateDisplay();
        updateStatus();
    }
}
