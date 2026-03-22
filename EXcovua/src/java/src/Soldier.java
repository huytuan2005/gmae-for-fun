package src;

public class Soldier extends Piece {
    public Soldier(boolean isRed) {
        super(isRed ? "兵" : "卒", isRed);
    }

    @Override
    public boolean isValidMove(int fr, int fc, int tr, int tc, Piece[][] board) {
        int dr = tr - fr;
        int dc = Math.abs(fc - tc);
        if (dc + Math.abs(dr) != 1) return false;

        if (isRed) {
            // Đỏ tiến về phía row 0
            if (tr > fr) return false; // không lùi
            if (fr >= 5 && dc > 0) return false; // chưa qua sông, không đi ngang
        } else {
            // Đen tiến về phía row 9
            if (tr < fr) return false; // không lùi
            if (fr <= 4 && dc > 0) return false; // chưa qua sông, không đi ngang
        }

        return board[tr][tc] == null || board[tr][tc].isRed != this.isRed;
    }
}
