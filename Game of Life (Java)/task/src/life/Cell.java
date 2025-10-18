package life;

public class Cell {
    // "O" if alive, " " (whitespace) if dead
    private String state;

    public Cell(String state) {
        this.state = state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getState() {
        return state;
    }

    public boolean isAlive() {
        return state.equals("O");
    }
}
