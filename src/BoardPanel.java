import javax.swing.*;
import java.awt.*;

public class BoardPanel extends JPanel {
    private JButton[][] buttons = new JButton[10][10];
    private GameController controller;

    public BoardPanel(GameController controller) {
        this.controller = controller;
        setLayout(new GridLayout(10, 10, 2, 2));
        for (int r = 0; r < 10; r++) {
            for (int c = 0; c < 10; c++) {
                final int row = r, col = c;
                buttons[r][c] = new JButton("~");
                buttons[r][c].setBackground(new Color(135, 206, 235));
                buttons[r][c].setFont(new Font("Arial", Font.BOLD, 14));
                buttons[r][c].setFocusPainted(false);
                buttons[r][c].addActionListener(e -> {
                    buttons[row][col].setEnabled(false);
                    controller.handleCellClick(row, col);
                });
                add(buttons[r][c]);
            }
        }
    }

    public void updateCell(int row, int col, String state) {
        if (state.equals("HIT")) {
            buttons[row][col].setText("X");
            buttons[row][col].setBackground(Color.RED);
        } else {
            buttons[row][col].setText("M");
            buttons[row][col].setBackground(Color.YELLOW);
        }
    }

    public void resetBoard() {
        for (int r = 0; r < 10; r++)
            for (int c = 0; c < 10; c++) {
                buttons[r][c].setText("~");
                buttons[r][c].setBackground(new Color(135, 206, 235));
                buttons[r][c].setEnabled(true);
            }
    }
}

