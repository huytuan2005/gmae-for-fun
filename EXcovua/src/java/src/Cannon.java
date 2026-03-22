package src;

public class Cannon extends Piece {
    public Cannon(boolean isRed) {
        super(isRed ? "炮" : "砲", isRed);
    }

    @Override
    public boolean isValidMove(int fr, int fc, int tr, int tc, Piece[][] board) {
        if (fr != tr && fc != tc) return false;
        int rStep = Integer.compare(tr, fr);
        int cStep = Integer.compare(tc, fc);
        int r = fr + rStep, c = fc + cStep;
        int blockCount = 0;
        while (r != tr || c != tc) {
            if (board[r][c] != null) blockCount++;
            r += rStep; c += cStep;
        }
        Piece dest = board[tr][tc];
        if (dest == null) return blockCount == 0;
        else return blockCount == 1 && dest.isRed != this.isRed;
    }
}
