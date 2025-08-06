package pieces;

import board.Color;
import board.Position;

import java.util.ArrayList;
import java.util.List;

/**
 * Ладья.
 */
public class Rook extends Piece {
    public Rook(Color color) {
        super(color);
    }

    @Override
    public List<Position> getPossibleMoves() {
        Position current = this.getCurrentPosition();
        List<Position> moves = new ArrayList<>();

        // Движение по вертикали
        for (int row = 0; row < 8; row++) {
            if (row != current.getRow()) {
                moves.add(new Position(row, current.getColumn()));
            }
        }

        // Движение по горизонтали
        for (int col = 0; col < 8; col++) {
            if (col != current.getColumn()) {
                moves.add(new Position(current.getRow(), col));
            }
        }

        return moves;
    }
}
