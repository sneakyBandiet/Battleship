package Backend;

public class ConnectFour {
    private int[][] board; // 0 = empty, 1 = player 1, 2 = player 2
    private int currentPlayer;
    private static final int ROWS = 6;
    private static final int COLS = 7;
    
    public ConnectFour() {
        board = new int[ROWS][COLS];
        currentPlayer = 1;
    }
    
    public int getCurrentPlayer() {
        return currentPlayer;
    }
    
    public void switchPlayer() {
        currentPlayer = (currentPlayer == 1) ? 2 : 1;
    }
    
    public boolean dropPiece(int col) {
        if (col < 0 || col >= COLS) return false;
        
        // Find lowest empty row in this column
        for (int row = ROWS - 1; row >= 0; row--) {
            if (board[row][col] == 0) {
                board[row][col] = currentPlayer;
                return true;
            }
        }
        return false; // Column is full
    }
    
    public int getCell(int row, int col) {
        if (row < 0 || row >= ROWS || col < 0 || col >= COLS) return -1;
        return board[row][col];
    }
    
    public boolean isColumnFull(int col) {
        if (col < 0 || col >= COLS) return true;
        return board[0][col] != 0;
    }
    
    public boolean isBoardFull() {
        for (int col = 0; col < COLS; col++) {
            if (!isColumnFull(col)) return false;
        }
        return true;
    }
    
    public boolean checkWin() {
        // Check horizontal
        for (int row = 0; row < ROWS; row++) {
            for (int col = 0; col < COLS - 3; col++) {
                if (board[row][col] != 0 &&
                    board[row][col] == board[row][col + 1] &&
                    board[row][col] == board[row][col + 2] &&
                    board[row][col] == board[row][col + 3]) {
                    return true;
                }
            }
        }
        
        // Check vertical
        for (int col = 0; col < COLS; col++) {
            for (int row = 0; row < ROWS - 3; row++) {
                if (board[row][col] != 0 &&
                    board[row][col] == board[row + 1][col] &&
                    board[row][col] == board[row + 2][col] &&
                    board[row][col] == board[row + 3][col]) {
                    return true;
                }
            }
        }
        
        // Check diagonal (down-right)
        for (int row = 0; row < ROWS - 3; row++) {
            for (int col = 0; col < COLS - 3; col++) {
                if (board[row][col] != 0 &&
                    board[row][col] == board[row + 1][col + 1] &&
                    board[row][col] == board[row + 2][col + 2] &&
                    board[row][col] == board[row + 3][col + 3]) {
                    return true;
                }
            }
        }
        
        // Check diagonal (down-left)
        for (int row = 0; row < ROWS - 3; row++) {
            for (int col = 3; col < COLS; col++) {
                if (board[row][col] != 0 &&
                    board[row][col] == board[row + 1][col - 1] &&
                    board[row][col] == board[row + 2][col - 2] &&
                    board[row][col] == board[row + 3][col - 3]) {
                    return true;
                }
            }
        }
        
        return false;
    }
    
    public int getRows() { return ROWS; }
    public int getCols() { return COLS; }
}
