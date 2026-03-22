package src;

public class Advisor extends Piece {
    public Advisor(boolean isRed) {
        super(isRed ? "仕" : "士", isRed);
    }

    @Override
    public boolean isValidMove(int fr, int fc, int tr, int tc, Piece[][] board) {
        if (Math.abs(fr - tr) != 1 || Math.abs(fc - tc) != 1) return false;
        if (tc < 3 || tc > 5) return false;
        if (isRed) {
            if (tr < 7 || tr > 9) return false;
        } else {
            if (tr < 0 || tr > 2) return false;
        }
        return board[tr][tc] == null || board[tr][tc].isRed != this.isRed;
    }
}
