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
import java.util.List;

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
    private JLabel shipStatusLabel;  // Display ship status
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
        JButton startButton = new JButton("Battleship");
        startButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                mainMenu.setVisible(false);
                startGame();               
            }
        });
        
        // Connect Four button
        JButton connectFourButton = new JButton("Bonus Game: Connect Four");
        connectFourButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                mainMenu.setVisible(false);
                startConnectFour();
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
                JOptionPane.showMessageDialog(UI.this, "Battleship & Connect Four\nCreated by Pascal Schieman and Mike Obrietan.");
            }
        });

        // Help button
        JButton helpButton = new JButton("Help");
        helpButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JOptionPane.showMessageDialog(UI.this, "Choose a game to play!\nBattleship: Classic naval combat\nConnect Four: Drop and connect 4 in a row \n Maximize window for proper resolution.");
            }
        });

        // Arrange buttons vertically with center alignment
        startButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        aboutButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        helpButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        buttonPanel.add(startButton);
        buttonPanel.add(Box.createVerticalStrut(8));
        buttonPanel.add(aboutButton);
        buttonPanel.add(Box.createVerticalStrut(8));
        buttonPanel.add(helpButton);

        mainMenu.add(buttonPanel, BorderLayout.CENTER);

        // Add clickable Connect Four icon in bottom right corner of main menu panel
        try {
            BufferedImage c4Icon = ImageIO.read(new File("Frontend/resources/connect4_icon.png"));
            // Shrink to 70% for better fit
            int width = (int)(c4Icon.getWidth() * 0.7);
            int height = (int)(c4Icon.getHeight() * 0.7);
            Image scaledC4 = c4Icon.getScaledInstance(width, height, Image.SCALE_SMOOTH);
            JLabel c4Label = new JLabel(new ImageIcon(scaledC4));
            c4Label.setCursor(new Cursor(Cursor.HAND_CURSOR));
            c4Label.setToolTipText("🎮 Secret Game - Click to play!");
            c4Label.addMouseListener(new java.awt.event.MouseAdapter() {
                @Override
                public void mouseClicked(java.awt.event.MouseEvent e) {
                    bgPanel.removeAll();
                    startConnectFour();
                }
            });
            
            JPanel c4Panel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 5, 5));
            c4Panel.setOpaque(false);
            c4Panel.add(c4Label);
            mainMenu.add(c4Panel, BorderLayout.SOUTH);
        } catch (Exception ex) {
            System.err.println("Could not load Connect Four icon: " + ex.getMessage());
        }

        // Create a vertical container for menu and FHGR logo
        JPanel menuLogoContainer = new JPanel();
        menuLogoContainer.setOpaque(false);
        menuLogoContainer.setLayout(new BoxLayout(menuLogoContainer, BoxLayout.Y_AXIS));
        mainMenu.setAlignmentX(Component.CENTER_ALIGNMENT);
        menuLogoContainer.add(mainMenu);
        
        // Add FHGR logo below main menu
        try {
            BufferedImage logoImg = ImageIO.read(new File("Frontend/resources/fhgr_logo.png"));
            // Scale to 50% of original size (shrink by 50%)
            int width = (int)(logoImg.getWidth() * 0.5);
            int height = (int)(logoImg.getHeight() * 0.5);
            Image scaledLogo = logoImg.getScaledInstance(width, height, Image.SCALE_SMOOTH);
            JLabel logoLabel = new JLabel(new ImageIcon(scaledLogo));
            logoLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            logoLabel.setBorder(BorderFactory.createEmptyBorder(20, 0, 0, 0));
            menuLogoContainer.add(logoLabel);
        } catch (Exception ex) {
            System.err.println("Could not load FHGR logo: " + ex.getMessage());
        }

        // Wrap mainMenu in a centering wrapper
        JPanel centerWrapper = new JPanel(new GridBagLayout());
        centerWrapper.setOpaque(false);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0; gbc.gridy = 0; gbc.anchor = GridBagConstraints.CENTER;
        centerWrapper.add(menuLogoContainer, gbc);

        // add wrapper to UI object and refresh layout
        bgPanel.add(centerWrapper, BorderLayout.CENTER);
        
        this.revalidate();
        this.repaint();
    }
    private void showMainMenu(){
        bgPanel.removeAll();
        
        // Recreate main menu to ensure it's properly displayed
        mainMenu.setVisible(true);
        
        // Create a vertical container for menu and FHGR logo
        JPanel menuLogoContainer = new JPanel();
        menuLogoContainer.setOpaque(false);
        menuLogoContainer.setLayout(new BoxLayout(menuLogoContainer, BoxLayout.Y_AXIS));
        mainMenu.setAlignmentX(Component.CENTER_ALIGNMENT);
        menuLogoContainer.add(mainMenu);
        
        // Add FHGR logo below main menu
        try {
            BufferedImage logoImg = ImageIO.read(new File("Frontend/resources/fhgr_logo.png"));
            int width = (int)(logoImg.getWidth() * 0.5);
            int height = (int)(logoImg.getHeight() * 0.5);
            Image scaledLogo = logoImg.getScaledInstance(width, height, Image.SCALE_SMOOTH);
            JLabel logoLabel = new JLabel(new ImageIcon(scaledLogo));
            logoLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
            logoLabel.setBorder(BorderFactory.createEmptyBorder(20, 0, 0, 0));
            menuLogoContainer.add(logoLabel);
        } catch (Exception ex) {
            System.err.println("Could not load FHGR logo: " + ex.getMessage());
        }
        
        // Wrap mainMenu in a centering container so it stays smaller than the frame
        JPanel centerWrapper = new JPanel(new GridBagLayout());
        centerWrapper.setOpaque(false);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0; gbc.gridy = 0; gbc.anchor = GridBagConstraints.CENTER;
        centerWrapper.add(menuLogoContainer, gbc);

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
    
    private void startConnectFour() {
        bgPanel.removeAll();
        
        ConnectFourPanel gamePanel = new ConnectFourPanel(() -> {
            bgPanel.removeAll();
            showMainMenu();
        });
        
        JPanel wrapper = new JPanel(new GridBagLayout());
        wrapper.setOpaque(false);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridx = 0; gbc.gridy = 0; gbc.anchor = GridBagConstraints.CENTER;
        wrapper.add(gamePanel, gbc);
        
        bgPanel.add(wrapper, BorderLayout.CENTER);
        bgPanel.revalidate();
        bgPanel.repaint();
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
        }, () -> {
            // Cancel callback - return to main menu
            bgPanel.removeAll();
            showMainMenu();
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

        // Reset button arrays to ensure clean state
        attackButtonsP1 = new JButton[10][10];
        attackButtonsP2 = new JButton[10][10];
        ownButtonsP1 = new JButton[10][10];
        ownButtonsP2 = new JButton[10][10];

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

        // Create top panel with leave button and ship status
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setOpaque(false);
        
        JButton leaveButton = new JButton("Leave Game");
        leaveButton.setFont(new Font("Arial", Font.BOLD, 14));
        leaveButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int choice = JOptionPane.showConfirmDialog(
                    UI.this, 
                    "Are you sure you want to leave the game?", 
                    "Leave Game", 
                    JOptionPane.YES_NO_OPTION
                );
                if (choice == JOptionPane.YES_OPTION) {
                    bgPanel.removeAll();
                    showMainMenu();
                }
            }
        });
        topPanel.add(leaveButton, BorderLayout.WEST);
        
        shipStatusLabel = new JLabel("", SwingConstants.CENTER);
        shipStatusLabel.setForeground(Color.WHITE);
        shipStatusLabel.setFont(new Font("Arial", Font.BOLD, 16));
        shipStatusLabel.setOpaque(true);
        shipStatusLabel.setBackground(new Color(0, 0, 0, 150));
        shipStatusLabel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        topPanel.add(shipStatusLabel, BorderLayout.CENTER);
        
        bgPanel.add(topPanel, BorderLayout.NORTH);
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

                        // Check for victory
                        if (opponentBoard.allShipsSunk()) {
                            showVictoryScreen(currentPlayer);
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

    private void showVictoryScreen(int winner) {
        JDialog dialog = new JDialog(this, "Victory!", true);
        dialog.setUndecorated(true);
        
        JPanel victoryPanel = new JPanel(new GridBagLayout());
        victoryPanel.setBackground(new Color(0, 100, 0));
        victoryPanel.setOpaque(true);
        victoryPanel.setBorder(BorderFactory.createLineBorder(Color.YELLOW, 5));
        
        JPanel content = new JPanel();
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));
        content.setOpaque(false);
        
        JLabel trophy = new JLabel("*** VICTORY ***", SwingConstants.CENTER);
        trophy.setFont(new Font("Arial", Font.BOLD, 60));
        trophy.setForeground(Color.YELLOW);
        trophy.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JLabel message = new JLabel("PLAYER " + winner + " WINS!");
        message.setFont(new Font("Arial", Font.BOLD, 48));
        message.setForeground(Color.YELLOW);
        message.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JLabel subMessage = new JLabel("All enemy ships destroyed!");
        subMessage.setFont(new Font("Arial", Font.PLAIN, 24));
        subMessage.setForeground(Color.WHITE);
        subMessage.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        JButton mainMenuBtn = new JButton("Return to Main Menu");
        mainMenuBtn.setFont(new Font("Arial", Font.BOLD, 20));
        mainMenuBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        mainMenuBtn.setPreferredSize(new Dimension(280, 50));
        mainMenuBtn.setBackground(new Color(255, 215, 0));
        mainMenuBtn.addActionListener(e -> {
            dialog.dispose();
            bgPanel.removeAll();
            showMainMenu();
        });
        
        JButton newGameBtn = new JButton("New Game");
        newGameBtn.setFont(new Font("Arial", Font.BOLD, 20));
        newGameBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        newGameBtn.setPreferredSize(new Dimension(280, 50));
        newGameBtn.setBackground(new Color(100, 200, 100));
        newGameBtn.addActionListener(e -> {
            dialog.dispose();
            startGame();
        });
        
        content.add(trophy);
        content.add(Box.createVerticalStrut(20));
        content.add(message);
        content.add(Box.createVerticalStrut(10));
        content.add(subMessage);
        content.add(Box.createVerticalStrut(40));
        content.add(newGameBtn);
        content.add(Box.createVerticalStrut(15));
        content.add(mainMenuBtn);
        
        victoryPanel.add(content);
        dialog.setContentPane(victoryPanel);
        dialog.setSize(500, 450);
        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);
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

        JButton continueBtn = new JButton("Start My Turn (or press ENTER)");
        continueBtn.setFont(new Font("Arial", Font.BOLD, 20));
        continueBtn.setAlignmentX(Component.CENTER_ALIGNMENT);
        continueBtn.setPreferredSize(new Dimension(280, 50));
        
        ActionListener dismissDialog = e -> {
            dialog.dispose();
            updateBoardDisplay();
        };
        
        continueBtn.addActionListener(dismissDialog);
        
        // Allow Enter key to dismiss dialog
        dialog.getRootPane().setDefaultButton(continueBtn);
        KeyStroke enterKey = KeyStroke.getKeyStroke("ENTER");
        dialog.getRootPane().getInputMap().put(enterKey, "dismissDialog");
        dialog.getRootPane().getActionMap().put("dismissDialog", new javax.swing.AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent e) {
                dialog.dispose();
                updateBoardDisplay();
            }
        });

        content.add(message);
        content.add(Box.createVerticalStrut(30));
        content.add(continueBtn);

        passPanel.add(content);
        dialog.setContentPane(passPanel);
        
        // Make dialog cover the entire frame
        dialog.setSize(this.getWidth(), this.getHeight());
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
        
        // Update ship status display
        updateShipStatus();
    }
    
    private void updateShipStatus() {
        Board ownBoard = (currentPlayer == 1) ? playerOneBoard : playerTwoBoard;
        Board opponentBoard = (currentPlayer == 1) ? playerTwoBoard : playerOneBoard;
        
        List<Backend.Ship> ownShips = ownBoard.getShips();
        List<Backend.Ship> enemyShips = opponentBoard.getShips();
        
        int ownAlive = 0, ownSunk = 0;
        int enemyAlive = 0, enemySunk = 0;
        
        for (Backend.Ship ship : ownShips) {
            if (ship.isSunk()) ownSunk++;
            else ownAlive++;
        }
        
        for (Backend.Ship ship : enemyShips) {
            if (ship.isSunk()) enemySunk++;
            else enemyAlive++;
        }
        
        String status = String.format(
            "<html><div style='text-align: center;'>" +
            "<b>Player %d</b> | " +
            "Your Ships: <span style='color: #00FF00;'>%d Alive</span> <span style='color: #FF0000;'>%d Sunk</span> | " +
            "Enemy Ships: <span style='color: #00FF00;'>%d Alive</span> <span style='color: #FF0000;'>%d Sunk</span>" +
            "</div></html>",
            currentPlayer, ownAlive, ownSunk, enemyAlive, enemySunk
        );
        
        shipStatusLabel.setText(status);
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