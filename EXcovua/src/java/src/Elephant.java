package src;

public class Elephant extends Piece {
    public Elephant(boolean isRed) {
        super(isRed ? "相" : "象", isRed);
    }

    @Override
    public boolean isValidMove(int fr, int fc, int tr, int tc, Piece[][] board) {
        if (Math.abs(fr - tr) != 2 || Math.abs(fc - tc) != 2) return false;
        int eyeR = (fr + tr) / 2, eyeC = (fc + tc) / 2;
        if (board[eyeR][eyeC] != null) return false;
        if (isRed && tr < 5) return false;
        if (!isRed && tr > 4) return false;
        return board[tr][tc] == null || board[tr][tc].isRed != this.isRed;
    }
}
