package pieces;

import board.Color;
import board.Position;

import java.util.ArrayList;
import java.util.List;

/**
 * Конь.
 */
public class Knight extends Piece{

    public Knight(Color color) {
        super(color);
    }

    @Override
    public List<Position> getPossibleMoves() {
        Position current = this.getCurrentPosition();
        List<Position> moves = new ArrayList<>();
        int[][] offsets = {
                {2, 1}, {2, -1}, {-2, 1}, {-2, -1},
                {1, 2}, {1, -2}, {-1, 2}, {-1, -2}
        };

        for (int[] offset : offsets) {
            int newRow = current.getRow() + offset[0];
            int newCol = current.getColumn() + offset[1];

            if (newRow >= 0 && newRow < 8 && newCol >= 0 && newCol < 8) {
                moves.add(new Position(newRow, newCol));
            }
        }

        return moves;
    }
}
