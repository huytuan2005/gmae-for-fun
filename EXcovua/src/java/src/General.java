package src;

public class General extends Piece {
    public General(boolean isRed) {
        super(isRed ? "帥" : "將", isRed);
    }

    @Override
    public boolean isValidMove(int fr, int fc, int tr, int tc, Piece[][] board) {
        if (tc < 3 || tc > 5) return false;
        if (isRed) {
            if (tr < 7 || tr > 9) return false;
        } else {
            if (tr < 0 || tr > 2) return false;
        }
        int dr = Math.abs(fr - tr);
        int dc = Math.abs(fc - tc);
        if (dr + dc != 1) return false;
        return board[tr][tc] == null || board[tr][tc].isRed != this.isRed;
    }
}
