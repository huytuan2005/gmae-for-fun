<%@page import="src.Board"%>
<%@page import="src.Soldier"%>
<%@page import="src.Cannon"%>
<%@page import="src.Knight"%>
<%@page import="src.Rook"%>
<%@page import="src.Elephant"%>
<%@page import="src.Elephant"%>
<%@page import="src.Advisor"%>
<%@page import="src.General"%>
<%@page import="src.Piece"%>
<%@page import="src.Piece"%>
<%@ page import="java.util.*" %>
<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>

<!DOCTYPE html>
<html lang="vi">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Cờ Tướng - Chinese Chess</title>
    <link rel="stylesheet" href="style.css">
</head>
<body>
<%!
    String pieceChar(Piece p) {
        if (p instanceof General)  return p.isRed ? "帥" : "將";
        if (p instanceof Advisor)  return p.isRed ? "仕" : "士";
        if (p instanceof Elephant) return p.isRed ? "相" : "象";
        if (p instanceof Rook)     return p.isRed ? "俥" : "車";
        if (p instanceof Knight)   return p.isRed ? "傌" : "馬";
        if (p instanceof Cannon)   return p.isRed ? "炮" : "砲";
        if (p instanceof Soldier)  return p.isRed ? "兵" : "卒";
        return "?";
    }
%>
<%
    Board board = (Board) session.getAttribute("board");
    if (board == null) { response.sendRedirect("game"); return; }
    boolean isRedTurn = Boolean.TRUE.equals(session.getAttribute("isRedTurn"));
    String message = (String) session.getAttribute("message");
    String winner   = (String) session.getAttribute("winner");
    if (message == null) message = "";
%>

<h1>♟ 象棋 - Cờ Tướng</h1>

<div class="info-bar">
    <% if (winner != null) { %>
        <div class="turn-badge <%= winner.contains("Đỏ") ? "red" : "black" %>">🏆 <%= winner %> THẮNG!</div>
    <% } else { %>
        <div class="turn-badge <%= isRedTurn ? "red" : "black" %>">
            Lượt: <%= isRedTurn ? "🔴 Đỏ" : "⚫ Đen" %>
        </div>
    <% } %>
    <form method="post" action="game" style="display:inline">
        <input type="hidden" name="action" value="reset">
        <button type="submit" class="btn-reset">🔄 Ván mới</button>
    </form>
</div>

<div class="message"><%= message %></div>

<!-- Hidden form for moves -->
<form id="moveForm" method="post" action="game">
    <input type="hidden" id="fromRow" name="fromRow" value="">
    <input type="hidden" id="fromCol" name="fromCol" value="">
    <input type="hidden" id="toRow"   name="toRow"   value="">
    <input type="hidden" id="toCol"   name="toCol"   value="">
</form>

<div class="board-wrap">
    <!-- Column labels A-I -->
    <div class="board-label-row">
        <% for (char ch='A'; ch<='I'; ch++) { %><span><%= ch %></span><% } %>
    </div>

    <%
        // Build valid moves JS array (computed server-side for highlighting)
        // We just render the board; JS handles selection
        for (int r = 0; r < 10; r++) {
            String rowCls = "";
            if (r == 4) rowCls = "river-gap";
            if (r == 5) rowCls = "river-after";
    %>
    <div class="board-row <%= rowCls %>">
        <span class="row-label"><%= 10 - r %></span>
        <% for (int c = 0; c < 9; c++) {
            Piece p = board.board[r][c];
        %>
        <div class="board-cell"
             id="cell-<%= r %>-<%= c %>"
             data-row="<%= r %>"
             data-col="<%= c %>"
             onclick="handleClick(<%= r %>, <%= c %>)">
            <% if (p != null) { %>
            <div class="piece <%= p.isRed ? "red" : "black" %>"
                 id="piece-<%= r %>-<%= c %>">
                 <%= pieceChar(p) %>
            </div>
            <% } %>
        </div>
        <% } %>
        <span class="row-label" style="margin-left:4px"><%= 10 - r %></span>
    </div>
    <% if (r == 4) { %>
    <div style="position:relative; height:16px;">
        <div class="river-label">楚 河&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;漢 界</div>
    </div>
    <% } %>
    <% } %>

    <div class="board-label-row">
        <% for (char ch='A'; ch<='I'; ch++) { %><span><%= ch %></span><% } %>
    </div>
</div>

<!-- Winner overlay -->
<% if (winner != null) { %>
<div class="winner-overlay">
    <div class="winner-box">
        <h2>🏆 Chiến Thắng!</h2>
        <p>Quân <strong><%= winner %></strong> đã thắng!</p>
        <form method="post" action="game">
            <input type="hidden" name="action" value="reset">
            <button type="submit" class="btn-reset">Chơi lại</button>
        </form>
    </div>
</div>
<% } %>

<script>
    let selRow = -1, selCol = -1;
    const gameOver = <%= winner != null ? "true" : "false" %>;

    // Board data from server (for valid move highlighting)
    const boardData = [
        <% for (int r = 0; r < 10; r++) { %>[
            <% for (int c = 0; c < 9; c++) {
                Piece p = board.board[r][c]; %>
            <%= p == null ? "null" : "{isRed:" + p.isRed + "}" %><%= c < 8 ? "," : "" %>
            <% } %>
        ]<%= r < 9 ? "," : "" %>
        <% } %>
    ];
    const isRedTurn = <%= isRedTurn %>;

    function clearHighlights() {
        document.querySelectorAll('.piece.selected').forEach(el => el.classList.remove('selected'));
        document.querySelectorAll('.board-cell.valid-move').forEach(el => el.classList.remove('valid-move'));
    }

    function handleClick(row, col) {
        if (gameOver) return;

        if (selRow === -1) {
            // Try to select a piece
            const pieceEl = document.getElementById('piece-' + row + '-' + col);
            if (!pieceEl) return;

            clearHighlights();
            pieceEl.classList.add('selected');
            selRow = row; selCol = col;

            // Highlight empty destination cells (simple hint - all empty cells on board)
            // Full valid-move highlighting requires server round-trip; omit for now
        } else {
            // Already have a piece selected
            if (row === selRow && col === selCol) {
                clearHighlights();
                selRow = -1; selCol = -1;
                return;
            }

            // Check if clicking another own piece → switch selection
            const destData = boardData[row][col];
            if (destData !== null && destData.isRed === isRedTurn) {
                clearHighlights();
                const pieceEl = document.getElementById('piece-' + row + '-' + col);
                if (pieceEl) pieceEl.classList.add('selected');
                selRow = row; selCol = col;
                return;
            }

            // Submit move
            document.getElementById('fromRow').value = selRow;
            document.getElementById('fromCol').value = selCol;
            document.getElementById('toRow').value   = row;
            document.getElementById('toCol').value   = col;
            selRow = -1; selCol = -1;
            document.getElementById('moveForm').submit();
        }
    }
</script>
</body>
</html>
