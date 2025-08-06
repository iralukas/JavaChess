package pieces;

import board.Color;
import board.Position;

import java.util.ArrayList;
import java.util.List;

/**
 * Король.
 */
public class King extends Piece{

    public King(Color color) {
        super(color);
    }

    @Override
    public List<Position> getPossibleMoves() {
        Position current = this.getCurrentPosition();
        List<Position> moves = new ArrayList<>();

        for (int dr = -1; dr <= 1; dr++) {
            for (int dc = -1; dc <= 1; dc++) {
                if (dr == 0 && dc == 0) continue; // Текущая позиция

                int newRow = current.getRow() + dr;
                int newCol = current.getColumn() + dc;

                if (newRow >= 0 && newRow < 8 && newCol >= 0 && newCol < 8) {
                    moves.add(new Position(newRow, newCol));
                }
            }
        }

        return moves;
    }
}
