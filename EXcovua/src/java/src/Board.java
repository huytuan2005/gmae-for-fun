package src;

import java.io.Serializable;

public class Board implements Serializable {
    public Piece[][] board = new Piece[10][9];

    public Board() {
        setupInitialPosition();
    }

    public void setupInitialPosition() {
        // Xe (Rook)
        board[0][0] = new Rook(false); board[0][8] = new Rook(false);
        board[9][0] = new Rook(true);  board[9][8] = new Rook(true);

        // Mã (Knight)
        board[0][1] = new Knight(false); board[0][7] = new Knight(false);
        board[9][1] = new Knight(true);  board[9][7] = new Knight(true);

        // Tượng (Elephant)
        board[0][2] = new Elephant(false); board[0][6] = new Elephant(false);
        board[9][2] = new Elephant(true);  board[9][6] = new Elephant(true);

        // Sĩ (Advisor)
        board[0][3] = new Advisor(false); board[0][5] = new Advisor(false);
        board[9][3] = new Advisor(true);  board[9][5] = new Advisor(true);

        // Tướng (General)
        board[0][4] = new General(false);
        board[9][4] = new General(true);

        // Pháo (Cannon)
        board[2][1] = new Cannon(false); board[2][7] = new Cannon(false);
        board[7][1] = new Cannon(true);  board[7][7] = new Cannon(true);

        // Tốt (Soldier) - 5 each side, cols 0,2,4,6,8
        for (int col = 0; col <= 8; col += 2) {
            board[3][col] = new Soldier(false);
            board[6][col] = new Soldier(true);
        }
    }
}
