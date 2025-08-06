package board;

import pieces.*;

import java.util.List;
import java.util.Objects;

public class Board {
    private final Piece[][] board;
    private List<Piece> outOfGamePieces;

    public Board() {
        board = new Piece[8][8];
        initializeBoard();
    }

    private void initializeBoard() {
        // Расстановка пешек
        for (int col = 0; col < 8; col++) {
            setPiece(new Position(1, col), new Pawn(Color.BLACK));
            setPiece(new Position(6, col), new Pawn(Color.WHITE));
        }

        // Расстановка фигур (черные)
        setPiece(new Position(0, 0), new Rook(Color.BLACK));
        setPiece(new Position(0, 1), new Knight(Color.BLACK));
        setPiece(new Position(0, 2), new Bishop(Color.BLACK));
        setPiece(new Position(0, 3), new Queen(Color.BLACK));
        setPiece(new Position(0, 4), new King(Color.BLACK));
        setPiece(new Position(0, 5), new Bishop(Color.BLACK));
        setPiece(new Position(0, 6), new Knight(Color.BLACK));
        setPiece(new Position(0, 7), new Rook(Color.BLACK));

        // Расстановка фигур (белые)
        setPiece(new Position(7, 0), new Rook(Color.WHITE));
        setPiece(new Position(7, 1), new Knight(Color.WHITE));
        setPiece(new Position(7, 2), new Bishop(Color.WHITE));
        setPiece(new Position(7, 3), new Queen(Color.WHITE));
        setPiece(new Position(7, 4), new King(Color.WHITE));
        setPiece(new Position(7, 5), new Bishop(Color.WHITE));
        setPiece(new Position(7, 6), new Knight(Color.WHITE));
        setPiece(new Position(7, 7), new Rook(Color.WHITE));
    }

    public void makeMove(Position from, Position to, Color currentPlayer) throws ImpossibleMoveException {
        Piece piece = getPiece(from);
        if (Objects.isNull(piece)) {
            throw new ImpossibleMoveException(from, " здесь нет фигуры");
        } else if (piece.getColor() != currentPlayer) {
            throw new ImpossibleMoveException(from, " эту фигуру трогать нельзя");
        }
        this.movePiece(piece, to);
        System.out.println("Ход " + from + "-" + to);
    }

    public void movePiece(Piece piece, Position position) throws ImpossibleMoveException {
        List<Position> possibleMoves = piece.getPossibleMoves();
        if (!possibleMoves.contains(position)) {
            throw new ImpossibleMoveException(position, "ход сюда невозможен");
        }

        if (isCellAvailable(position)) {
            this.setPiece(position, piece);
            System.out.println("Ход выполнен");
        } else {
            this.outOfGamePieces.add(this.getPiece(position));
            this.setPiece(position, piece);
            System.out.println("Фигуру съели");
        }
    }

    private boolean isCellAvailable(Position position) {
        if (!Objects.isNull(this.getPiece(position))) {
            return false;
        }
        return true;
    }

    private void setPiece(Position position, Piece piece) {
        piece.setCurrentPosition(position);
        this.board[position.getRow()][position.getColumn()] = piece;
    }

    public Piece getPiece(Position position) {
        int row = position.getRow();
        int col = position.getColumn();
        if (row < 0 || row >= 8 || col < 0 || col >= 8) {
            throw new IllegalArgumentException("Invalid board position");
        }
        return this.board[row][col];
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("   a  b  c  d  e  f  g  h\n"); // Буквы столбцов сверху

        // Идём от 0-й строки (чёрные фигуры) до 7-й (белые фигуры)
        for (int row = 0; row < 8; row++) {
            sb.append(8 - row).append(" "); // Номера строк (8, 7, ..., 1)
            for (int col = 0; col < 8; col++) {
                Piece piece = board[row][col];
                sb.append("[")
                        .append(piece == null ? " " : getPieceSymbol(piece))
                        .append("]");
            }
            sb.append(" ").append(8 - row).append("\n"); // Номера строк справа
        }

        sb.append("   a  b  c  d  e  f  g  h\n"); // Буквы столбцов снизу
        return sb.toString();
    }

    private String getPieceSymbol(Piece piece) {
        String className = piece.getClass().getSimpleName();
        char symbol;

        switch (className) {
            case "Pawn"   -> symbol = 'P';
            case "Rook"   -> symbol = 'R';
            case "Knight" -> symbol = 'N';
            case "Bishop" -> symbol = 'B';
            case "Queen"  -> symbol = 'Q';
            case "King"   -> symbol = 'K';
            default       -> symbol = '?';
        }

        // Чёрные фигуры выводятся в нижнем регистре
        return piece.getColor() == Color.BLACK
                ? String.valueOf(symbol).toLowerCase()
                : String.valueOf(symbol);
    }
}
