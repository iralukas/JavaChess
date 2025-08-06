package pieces;

import board.Color;
import board.Position;

import java.util.ArrayList;
import java.util.List;

/**
 * Пешка
 */
public class Pawn extends Piece{
    public Pawn(Color color) {
        super(color);
    }

    @Override
    public List<Position> getPossibleMoves() {
        Position current = this.getCurrentPosition();
        List<Position> moves = new ArrayList<>();
        int direction = (this.getColor() == Color.WHITE) ? -1 : 1; // Белые вверх, чёрные вниз

        // Ход вперёд на 1 клетку
        moves.add(new Position(current.getRow() + direction, current.getColumn()));

        // Ход на 2 клетки из начальной позиции
        boolean isStartingPosition = (this.getColor() == Color.WHITE && current.getRow() == 6) ||
                (this.getColor() == Color.BLACK && current.getRow() == 1);
        if (isStartingPosition) {
            moves.add(new Position(current.getRow() + 2 * direction, current.getColumn()));
        }

        return moves;
    }
}
