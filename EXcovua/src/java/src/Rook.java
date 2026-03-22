package src;

public class Rook extends Piece {
    public Rook(boolean isRed) {
        super(isRed ? "俥" : "車", isRed);
    }

    @Override
    public boolean isValidMove(int fr, int fc, int tr, int tc, Piece[][] board) {
        if (fr != tr && fc != tc) return false;
        int rStep = Integer.compare(tr, fr);
        int cStep = Integer.compare(tc, fc);
        int r = fr + rStep, c = fc + cStep;
        while (r != tr || c != tc) {
            if (board[r][c] != null) return false;
            r += rStep; c += cStep;
        }
        return board[tr][tc] == null || board[tr][tc].isRed != this.isRed;
    }
}
