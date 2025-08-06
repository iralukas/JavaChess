package pieces;

import board.Color;
import board.Position;

import java.util.ArrayList;
import java.util.List;

/**
 * Слон. Ходит по диагонали
 */
public class Bishop extends Piece {
    public Bishop(Color color) {
        super(color);
    }

    @Override
    public List<Position> getPossibleMoves() {
        Position current = this.getCurrentPosition();
        List<Position> moves = new ArrayList<>();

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
