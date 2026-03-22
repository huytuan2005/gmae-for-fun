package src;

public class Knight extends Piece {
    public Knight(boolean isRed) {
        super(isRed ? "傌" : "馬", isRed);
    }

    @Override
    public boolean isValidMove(int fr, int fc, int tr, int tc, Piece[][] board) {
        int dr = tr - fr, dc = tc - fc;
        if (Math.abs(dr) == 2 && Math.abs(dc) == 1) {
            if (board[fr + dr / 2][fc] != null) return false;
        } else if (Math.abs(dr) == 1 && Math.abs(dc) == 2) {
            if (board[fr][fc + dc / 2] != null) return false;
        } else return false;
        return board[tr][tc] == null || board[tr][tc].isRed != this.isRed;
    }
}
