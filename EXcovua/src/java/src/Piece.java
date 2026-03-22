package src;

import java.io.Serializable;

public abstract class Piece implements Serializable {
    public String name;
    public boolean isRed;

    public Piece(String name, boolean isRed) {
        this.name = name;
        this.isRed = isRed;
    }

    public abstract boolean isValidMove(int fromRow, int fromCol, int toRow, int toCol, Piece[][] board);

    @Override
    public String toString() { return name; }
}
