package src;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/game")
public class GameServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        HttpSession session = req.getSession();
        if (session.getAttribute("board") == null) {
            session.setAttribute("board", new Board());
            session.setAttribute("isRedTurn", Boolean.TRUE);
            session.setAttribute("message", "");
        }
        req.getRequestDispatcher("/index.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        HttpSession session = req.getSession();

        String action = req.getParameter("action");
        if ("reset".equals(action)) {
            session.invalidate();
            resp.sendRedirect("game");
            return;
        }

        Board board = (Board) session.getAttribute("board");
        boolean isRedTurn = Boolean.TRUE.equals(session.getAttribute("isRedTurn"));

        if (session.getAttribute("winner") != null) {
            resp.sendRedirect("game");
            return;
        }

        String message = "";
        try {
            int fromRow = Integer.parseInt(req.getParameter("fromRow"));
            int fromCol = Integer.parseInt(req.getParameter("fromCol"));
            int toRow   = Integer.parseInt(req.getParameter("toRow"));
            int toCol   = Integer.parseInt(req.getParameter("toCol"));

            Piece piece = board.board[fromRow][fromCol];

            if (piece == null) {
                message = "Không có quân ở vị trí này!";
            } else if (piece.isRed != isRedTurn) {
                message = isRedTurn ? "Đến lượt quân Đỏ!" : "Đến lượt quân Đen!";
            } else if (piece.isValidMove(fromRow, fromCol, toRow, toCol, board.board)) {
                Piece captured = board.board[toRow][toCol];
                board.board[toRow][toCol] = piece;
                board.board[fromRow][fromCol] = null;

                if (captured instanceof General) {
                    session.setAttribute("winner", isRedTurn ? "Đỏ 🔴" : "Đen ⚫");
                } else {
                    session.setAttribute("isRedTurn", !isRedTurn);
                }
            } else {
                message = "Nước đi không hợp lệ!";
            }
        } catch (Exception e) {
            message = "Lỗi xử lý nước đi!";
        }

        session.setAttribute("message", message);
        resp.sendRedirect("game");
    }
}
