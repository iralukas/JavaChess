package pieces;

import board.Color;
import board.Position;

import java.util.ArrayList;
import java.util.List;

/**
 * Ферзь.
 */
public class Queen extends Piece {
    public Queen(Color color) {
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

        // Все 4 диагональных направления
        int[][] directions = {{1, 1}, {1, -1}, {-1, 1}, {-1, -1}};

        for (int[] dir : directions) {
            int dr = dir[0], dc = dir[1];
            int r = current.getRow() + dr;
            int c = current.getColumn() + dc;

            while (r >= 0 && r < 8 && c >= 0 && c < 8) {
                moves.add(new Position(r, c));
                r += dr;
                c += dc;
            }
        }

        return moves;
    }
}
