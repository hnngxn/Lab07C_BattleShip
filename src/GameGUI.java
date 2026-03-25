import javax.swing.*;
import java.awt.*;

public class GameGUI extends JFrame {
    public GameGUI() {
        setTitle("Battleship");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout(5, 5));

        GameBoard board = new GameBoard();
        StatusPanel statusPanel = new StatusPanel();
        // Placeholder controller — will be set after BoardPanel is created
        BoardPanel boardPanel = new BoardPanel(null);
        GameController controller = new GameController(board, boardPanel, statusPanel);
        boardPanel = new BoardPanel(controller);  // recreate with real controller

        // Buttons panel
        JButton playAgain = new JButton("Play Again");
        JButton quit = new JButton("Quit");
        GameController finalController = controller;
        BoardPanel finalBoardPanel = boardPanel;
        playAgain.addActionListener(e -> {
            int r = JOptionPane.showConfirmDialog(this, "Start a new game?", "Play Again", JOptionPane.YES_NO_OPTION);
            if (r == JOptionPane.YES_OPTION) finalController.startNewGame();
        });
        quit.addActionListener(e -> {
            int r = JOptionPane.showConfirmDialog(this, "Really quit?", "Quit", JOptionPane.YES_NO_OPTION);
            if (r == JOptionPane.YES_OPTION) System.exit(0);
        });
        JPanel btnPanel = new JPanel();
        btnPanel.add(playAgain);
        btnPanel.add(quit);

        add(new JLabel("BATTLESHIP", SwingConstants.CENTER), BorderLayout.NORTH);
        add(boardPanel, BorderLayout.CENTER);
        add(statusPanel, BorderLayout.SOUTH);
        add(btnPanel, BorderLayout.PAGE_END);

        setSize(550, 620);
        setLocationRelativeTo(null);
        setVisible(true);
    }
}