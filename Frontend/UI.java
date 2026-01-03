package Frontend;
import Backend.Board;
import Backend.Field;
import Backend.Ship;

import javax.swing.*;
import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.image.BufferedImage;
import java.io.File;

public class UI extends JFrame {
    private Board playerOneBoard;
    private Board playerTwoBoard;
    private JPanel mainMenu;
    // Attack boards per player (right side)
    private JButton[][] attackButtonsP1 = new JButton[10][10];
    private JButton[][] attackButtonsP2 = new JButton[10][10];
    // Defense boards per player (left side)
    private JButton[][] ownButtonsP1 = new JButton[10][10];
    private JButton[][] ownButtonsP2 = new JButton[10][10];
    private BackgroundPanel bgPanel;
    private JPanel currentPanel;
    private JPanel gameBoardsContainer;  // Store game boards to avoid recreating
    private JPanel ownCardPanel;   // CardLayout for own boards
    private JPanel attackCardPanel; // CardLayout for attack boards
    private int currentPlayer = 1;

    public UI () {        
        this.setTitle("Battleship by Pascal and Mike");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(600, 600);
        
        // Set background image as contentPane
        bgPanel = new BackgroundPanel("Frontend/resources/background_mainmenu.jpg");
        bgPanel.setLayout(new BorderLayout());
        this.setContentPane(bgPanel);
        
        this.setVisible(true);
        createMainMenu();
    }
    private void createMainMenu(){
        // Simple menu panel (no background image - that's on the frame now)
        mainMenu = new JPanel(new BorderLayout());
        mainMenu.setBorder(BorderFactory.createLineBorder(Color.BLUE, 3));
        mainMenu.setPreferredSize(new Dimension(360, 180));
        mainMenu.setOpaque(true);
        mainMenu.setBackground(new Color(50, 50, 50, 200));  // Semi-transparent dark background

        // Start game button
        JButton startButton = new JButton("Start Game");
        startButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                mainMenu.setVisible(false);
                startGame();               
            }
        });
        // Use a transparent button panel so the main menu border/background shows
        JPanel buttonPanel = new JPanel();
        buttonPanel.setOpaque(false);
        buttonPanel.setLayout(new BoxLayout(buttonPanel, BoxLayout.Y_AXIS));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(12,12,12,12));

        // About button
        JButton aboutButton = new JButton("About");
        aboutButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(UI.this, "Battleship Game\nCreated by Pascal and Mike.");
            }
        });

        // Help button
        JButton helpButton = new JButton("Help");
        helpButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(UI.this, "We need help too :/ <3");
            }
        });

        // Arrange buttons vertically
        buttonPanel.add(startButton);
        buttonPanel.add(Box.createVerticalStrut(8));
        buttonPanel.add(aboutButton);
        buttonPanel.add(Box.createVerticalStrut(8));
        buttonPanel.add(helpButton);

        mainMenu.add(buttonPanel, BorderLayout.CENTER);

        // Wrap mainMenu in a centering container so it stays smaller than the frame
        JPanel centerWrapper = new JPanel(new GridBagLayout());
        centerWrapper.setOpaque(false);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0; gbc.gridy = 0; gbc.anchor = GridBagConstraints.CENTER;
        centerWrapper.add(mainMenu, gbc);

        // add wrapper to UI object and refresh layout
        this.add(centerWrapper, BorderLayout.CENTER);
        this.revalidate();
        this.repaint();
    }
    private void showMainMenu(){
        bgPanel.removeAll();
        
        // Wrap mainMenu in a centering container so it stays smaller than the frame
        JPanel centerWrapper = new JPanel(new GridBagLayout());
        centerWrapper.setOpaque(false);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0; gbc.gridy = 0; gbc.anchor = GridBagConstraints.CENTER;
        centerWrapper.add(mainMenu, gbc);

        bgPanel.add(centerWrapper, BorderLayout.CENTER);
        bgPanel.revalidate();
        bgPanel.repaint();
    }
    private void startGame(){
        playerOneBoard = new Board();
        playerTwoBoard = new Board();
        currentPlayer = 1;
        showShipPlacement(1);
    }

    private void showShipPlacement(int playerNum) {
        // Completely clear the background panel
        bgPanel.removeAll();
        
        // Use the correct board for each player
        Board boardForThisPlayer = (playerNum == 1) ? playerOneBoard : playerTwoBoard;
        
        ShipPlacementPanel shipPanel = new ShipPlacementPanel(boardForThisPlayer, playerNum, () -> {
            if (playerNum == 1) {
                // After Player 1, show Player 2
                showShipPlacement(2);
            } else {
                // After Player 2, start the game
                startActualGame();
            }
        });
        
        currentPanel = shipPanel;
        
        // Wrap in a centered container
        JPanel wrapper = new JPanel(new GridBagLayout());
        wrapper.setOpaque(false);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0; gbc.gridy = 0; gbc.anchor = GridBagConstraints.CENTER;
        wrapper.add(shipPanel, gbc);
        
        bgPanel.add(wrapper, BorderLayout.CENTER);
        bgPanel.revalidate();
        bgPanel.repaint();
    }

    private void startActualGame() {
        // Completely clear everything
        bgPanel.removeAll();
        currentPlayer = 1;

        // Create container for both boards
        JPanel boardsContainer = new JPanel(new GridLayout(1, 2, 20, 0));
        boardsContainer.setOpaque(false);

        // Left board (defense) with CardLayout per player
        ownCardPanel = new JPanel(new CardLayout());
        ownCardPanel.setOpaque(false);
        ownCardPanel.add(createOwnBoardPanel(ownButtonsP1, "Your Ships - P1"), "P1");
        ownCardPanel.add(createOwnBoardPanel(ownButtonsP2, "Your Ships - P2"), "P2");

        // Right board (attack) with CardLayout per player
        attackCardPanel = new JPanel(new CardLayout());
        attackCardPanel.setOpaque(false);
        attackCardPanel.add(createAttackBoardPanel(attackButtonsP1, 1), "P1");
        attackCardPanel.add(createAttackBoardPanel(attackButtonsP2, 2), "P2");

        boardsContainer.add(ownCardPanel);
        boardsContainer.add(attackCardPanel);

        // Store the game boards container
        gameBoardsContainer = boardsContainer;

        JButton leaveButton = new JButton("Leave Game");
        leaveButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                bgPanel.removeAll();
                showMainMenu();
            }
        });
        
        bgPanel.add(leaveButton, BorderLayout.NORTH);
        bgPanel.add(boardsContainer, BorderLayout.CENTER);
        
        updateBoardDisplay();
        
        bgPanel.revalidate();
        bgPanel.repaint();
    }

    // Build a defense board panel for the given button matrix and title
    private JPanel createOwnBoardPanel(JButton[][] btns, String title) {
        JPanel container = new JPanel(new BorderLayout());
        container.setOpaque(false);
        JLabel label = new JLabel(title, SwingConstants.CENTER);
        label.setForeground(Color.WHITE);
        label.setFont(new Font("Arial", Font.BOLD, 16));
        container.add(label, BorderLayout.NORTH);

        JPanel grid = new JPanel(new GridLayout(10, 10));
        for (int y = 0; y < 10; y++) {
            for (int x = 0; x < 10; x++) {
                JButton btn = new JButton();
                btn.setEnabled(false);
                btn.setBackground(Color.CYAN);
                btn.setFont(new Font("Monospaced", Font.PLAIN, 20));
                btns[y][x] = btn;
                grid.add(btn);
            }
        }
        container.add(grid, BorderLayout.CENTER);
        return container;
    }

    // Build an attack board panel for the given player (playerId = 1 or 2)
    private JPanel createAttackBoardPanel(JButton[][] btns, int playerId) {
        JPanel container = new JPanel(new BorderLayout());
        container.setOpaque(false);
        JLabel label = new JLabel("Enemy Waters - P" + playerId, SwingConstants.CENTER);
        label.setForeground(Color.WHITE);
        label.setFont(new Font("Arial", Font.BOLD, 16));
        container.add(label, BorderLayout.NORTH);

        JPanel grid = new JPanel(new GridLayout(10, 10));
        for (int y = 0; y < 10; y++) {
            for (int x = 0; x < 10; x++) {
                JButton button = new JButton();
                button.setBackground(Color.BLUE);
                button.setFont(new Font("Monospaced", Font.PLAIN, 20));
                final int fx = x;
                final int fy = y;
                button.addActionListener(new ActionListener() {
                    @Override
                    public void actionPerformed(ActionEvent e) {
                        // Ensure the current player matches this board
                        if ((currentPlayer == 1 && playerId != 1) || (currentPlayer == 2 && playerId != 2)) {
                            return;
                        }
                        Board opponentBoard = (currentPlayer == 1) ? playerTwoBoard : playerOneBoard;
                        int result = opponentBoard.shoot(fx, fy);

                        System.out.println("Player " + currentPlayer + " shot at (" + fx + "," + fy + ") - result: " + result);

                        Backend.Field shotField = opponentBoard.getField(fx, fy);
                        if (shotField.hasShip()) {
                            btns[fy][fx].setBackground(Color.RED);
                            btns[fy][fx].setText("X");
                        } else {
                            btns[fy][fx].setBackground(Color.GRAY);
                            btns[fy][fx].setText("~");
                        }
                        btns[fy][fx].setEnabled(false);

                        if (result == 1) {
                            JOptionPane.showMessageDialog(UI.this, "Player " + currentPlayer + " - Hit!");
                        } else if (result == 0) {
                            JOptionPane.showMessageDialog(UI.this, "Player " + currentPlayer + " - Miss!");
                        } else if (result == 2) {
                            JOptionPane.showMessageDialog(UI.this, "Player " + currentPlayer + " - Sunk!");
                        } else {
                            JOptionPane.showMessageDialog(UI.this, "Already shot!");
                            return;
                        }

                        currentPlayer = (currentPlayer == 1) ? 2 : 1;
                        showPassScreen();
                    }
                });
                btns[y][x] = button;
                grid.add(button);
            }
        }

        container.add(grid, BorderLayout.CENTER);
        return container;
    }

    public void placeShip(Ship ship, Field field) {
        // Logic to place a ship on the board
        //gameboard.placeShip(ship, field); // Assuming you have a placeShip method in Board
    }

    public void makeMove(Field field) {
        // Logic for making a move
        //gameboard.makeMove(field); // Assuming you have a makeMove method in Board
    }

    private void showPassScreen() {
        // Use a modal dialog so nothing under it can be clicked
        JDialog dialog = new JDialog(this, "Pass", true);
        dialog.setUndecorated(true);
        JPanel passPanel = new JPanel(new GridBagLayout());
        passPanel.setBackground(Color.BLACK);
        passPanel.setOpaque(true);

        JPanel content = new JPanel();
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));
        content.setOpaque(false);

        JLabel message = new JLabel("Pass device to Player " + currentPlayer);
        message.setFont(new Font("Arial", Font.BOLD, 32));
        message.setForeground(Color.WHITE);
        message.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton continueBtn = new JButton("Start My Turn");
        continueBtn.setFont(new Font("Arial", Font.BOLD, 20));
        continueBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        continueBtn.setPreferredSize(new Dimension(200, 50));
        continueBtn.addActionListener(e -> {
            dialog.dispose();
            updateBoardDisplay();
        });

        content.add(message);
        content.add(Box.createVerticalStrut(30));
        content.add(continueBtn);

        passPanel.add(content);
        dialog.setContentPane(passPanel);
        dialog.pack();
        dialog.setSize(400, 200);
        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);
    }

    private void updateBoardDisplay() {
        System.out.println("Updating board display for Player " + currentPlayer);

        // Switch visible cards
        CardLayout ownCl = (CardLayout) ownCardPanel.getLayout();
        CardLayout atkCl = (CardLayout) attackCardPanel.getLayout();
        ownCl.show(ownCardPanel, currentPlayer == 1 ? "P1" : "P2");
        atkCl.show(attackCardPanel, currentPlayer == 1 ? "P1" : "P2");

        JButton[][] ownButtons = (currentPlayer == 1) ? ownButtonsP1 : ownButtonsP2;
        JButton[][] attackButtons = (currentPlayer == 1) ? attackButtonsP1 : attackButtonsP2;

        // Left board: Show current player's own ships
        Board ownBoard = (currentPlayer == 1) ? playerOneBoard : playerTwoBoard;
        for (int y = 0; y < 10; y++) {
            for (int x = 0; x < 10; x++) {
                Backend.Field field = ownBoard.getField(x, y);
                char symbol = field.getSymbol(true);  // true = show own ships
                ownButtons[y][x].setText(String.valueOf(symbol));

                // Color coding for own board
                if (field.wasShot() && field.hasShip()) {
                    ownButtons[y][x].setBackground(Color.RED);  // Hit on your ship
                } else if (field.wasShot()) {
                    ownButtons[y][x].setBackground(Color.GRAY);  // Miss on your board
                } else if (field.hasShip()) {
                    ownButtons[y][x].setBackground(Color.GREEN);  // Your ship (not hit)
                } else {
                    ownButtons[y][x].setBackground(Color.CYAN);  // Empty water
                }
            }
        }

        // Right board: Show opponent's board (only hits/misses, no ships)
        Board opponentBoard = (currentPlayer == 1) ? playerTwoBoard : playerOneBoard;
        int hitCount = 0, missCount = 0;
        for (int y = 0; y < 10; y++) {
            for (int x = 0; x < 10; x++) {
                Backend.Field field = opponentBoard.getField(x, y);
                char symbol = field.getSymbol(false);  // false = hide opponent ships
                attackButtons[y][x].setText(String.valueOf(symbol));

                // Color coding for attack board
                if (field.wasShot() && field.hasShip()) {
                    attackButtons[y][x].setBackground(Color.RED);  // You hit their ship
                    attackButtons[y][x].setText("X");
                    attackButtons[y][x].setEnabled(false);
                    hitCount++;
                } else if (field.wasShot()) {
                    attackButtons[y][x].setBackground(Color.GRAY);  // You missed
                    attackButtons[y][x].setText("~");
                    attackButtons[y][x].setEnabled(false);
                    missCount++;
                } else {
                    attackButtons[y][x].setBackground(Color.BLUE);  // Unknown water
                    attackButtons[y][x].setText("");
                    attackButtons[y][x].setEnabled(true);
                }
            }
        }
        System.out.println("Attack board for Player " + currentPlayer + ": " + hitCount + " hits, " + missCount + " misses");
    } 
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new UI());  // Safe way to start GUI
    }

    // Inner class: Panel with background image
    static class BackgroundPanel extends JPanel {
        private BufferedImage backgroundImage;

        BackgroundPanel(String imagePath) {
            setOpaque(false);  // Critical: must be transparent to see background painting
            try {
                File imgFile = new File(imagePath);
                if (!imgFile.exists()) {
                    System.err.println("Image file not found: " + imgFile.getAbsolutePath());
                } else {
                    backgroundImage = ImageIO.read(imgFile);
                    System.out.println("Image loaded: " + imagePath);
                }
            } catch (Exception e) {
                System.err.println("Could not load image: " + imagePath);
                e.printStackTrace();
            }
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            if (backgroundImage != null) {
                // Scale image to fit panel, maintain aspect ratio
                int panelWidth = getWidth();
                int panelHeight = getHeight();
                int imgWidth = backgroundImage.getWidth();
                int imgHeight = backgroundImage.getHeight();

                double scaleX = (double) panelWidth / imgWidth;
                double scaleY = (double) panelHeight / imgHeight;
                double scale = Math.max(scaleX, scaleY);

                int scaledWidth = (int) (imgWidth * scale);
                int scaledHeight = (int) (imgHeight * scale);
                int x = (panelWidth - scaledWidth) / 2;
                int y = (panelHeight - scaledHeight) / 2;

                Graphics2D g2 = (Graphics2D) g;
                g2.drawImage(backgroundImage, x, y, scaledWidth, scaledHeight, this);

                // Lighter overlay for better readability
                g2.setColor(new Color(0, 0, 0, 40));
                g2.fillRect(0, 0, panelWidth, panelHeight);
            }
        }
    }
}