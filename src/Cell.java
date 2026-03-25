public class Cell {
    public enum State { BLANK, HIT, MISS }
    private State state = State.BLANK;
    private Ship ship = null;

    public State getState() { return state; }
    public void setState(State state) { this.state = state; }
    public Ship getShip() { return ship; }
    public void setShip(Ship ship) { this.ship = ship; }
}