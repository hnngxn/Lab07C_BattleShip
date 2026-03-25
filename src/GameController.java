import javax.swing.*;

public class GameController {
    private GameBoard board;
    private BoardPanel boardPanel;
    private StatusPanel statusPanel;

    private int missCounter = 0;
    private int strikeCounter = 0;
    private int totalMiss = 0;
    private int totalHit = 0;

    public GameController(GameBoard board, BoardPanel boardPanel, StatusPanel statusPanel) {
        this.board = board;
        this.boardPanel = boardPanel;
        this.statusPanel = statusPanel;
    }

    public void handleCellClick(int row, int col) {
        boolean hit = board.fireAt(row, col);
        boardPanel.updateCell(row, col, hit ? "HIT" : "MISS");

        if (hit) {
            totalHit++;
            missCounter = 0;
            Ship ship = board.getShipAt(row, col);
            if (ship.isSunk()) {
                JOptionPane.showMessageDialog(null, "You sunk a ship!");
            }
            if (board.allShipsSunk()) {
                JOptionPane.showMessageDialog(null, "You WIN! All ships sunk!");
                promptReplay();
                return;
            }
        } else {
            totalMiss++;
            missCounter++;
            if (missCounter >= 5) {
                missCounter = 0;
                strikeCounter++;
                if (strikeCounter >= 3) {
                    JOptionPane.showMessageDialog(null, "3 STRIKES — You LOSE!");
                    promptReplay();
                    return;
                }
            }
        }
        statusPanel.updateCounters(missCounter, strikeCounter, totalMiss, totalHit);
    }

    private void promptReplay() {
        int choice = JOptionPane.showConfirmDialog(null, "Play again?", "Game Over", JOptionPane.YES_NO_OPTION);
        if (choice == JOptionPane.YES_OPTION) startNewGame();
        else System.exit(0);
    }

    public void startNewGame() {
        board.reset();
        boardPanel.resetBoard();
        missCounter = strikeCounter = totalMiss = totalHit = 0;
        statusPanel.updateCounters(0, 0, 0, 0);
    }
}