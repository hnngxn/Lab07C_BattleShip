public class Ship {
    private int size;
    private int hits = 0;

    public Ship(int size) { this.size = size; }
    public int getSize() { return size; }
    public void hit() { hits++; }
    public boolean isSunk() { return hits >= size; }
}