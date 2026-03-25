import java.util.*;

public class GameBoard {
    private Cell[][] grid = new Cell[10][10];
    private Ship[] ships;

    public GameBoard() { reset(); }

    public void reset() {
        for (int r = 0; r < 10; r++)
            for (int c = 0; c < 10; c++)
                grid[r][c] = new Cell();
        ships = new Ship[]{ new Ship(5), new Ship(4), new Ship(3), new Ship(3), new Ship(2) };
        placeShips();
    }

    private void placeShips() {
        Random rand = new Random();
        for (Ship ship : ships) {
            boolean placed = false;
            while (!placed) {
                boolean horizontal = rand.nextBoolean();
                int row = rand.nextInt(10);
                int col = rand.nextInt(10);
                if (canPlace(ship.getSize(), row, col, horizontal)) {
                    for (int i = 0; i < ship.getSize(); i++) {
                        int r = horizontal ? row : row + i;
                        int c = horizontal ? col + i : col;
                        grid[r][c].setShip(ship);
                    }
                    placed = true;
                }
            }
        }
    }

    private boolean canPlace(int size, int row, int col, boolean horizontal) {
        for (int i = 0; i < size; i++) {
            int r = horizontal ? row : row + i;
            int c = horizontal ? col + i : col;
            if (r >= 10 || c >= 10 || grid[r][c].getShip() != null) return false;
        }
        return true;
    }

    // Returns true = HIT, false = MISS
    public boolean fireAt(int row, int col) {
        Cell cell = grid[row][col];
        if (cell.getShip() != null) {
            cell.getShip().hit();
            cell.setState(Cell.State.HIT);
            return true;
        } else {
            cell.setState(Cell.State.MISS);
            return false;
        }
    }

    public Ship getShipAt(int row, int col) { return grid[row][col].getShip(); }
    public boolean allShipsSunk() {
        for (Ship s : ships) if (!s.isSunk()) return false;
        return true;
    }
    public Cell getCell(int row, int col) { return grid[row][col]; }
}