package pieces;

import board.Position;

import java.util.List;

public interface Movable {
    public abstract void move(Position position);
    public abstract List<Position> getPossibleMoves();
}
