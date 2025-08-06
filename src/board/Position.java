package board;

import java.util.Objects;

public class Position {
    private final int row;
    private final int column;

    public Position(int row, int column) {
        this.row = row;
        this.column = column;
    }

    public int getRow() {
        return row;
    }

    public int getColumn() {
        return column;
    }

    @Override
    public String toString() {
        char columnChar = (char) ('a' + column); // 0 -> 'a', 1 -> 'b', ..., 7 -> 'h'
        int rowNumber = 8 - row;                 // 0 -> 8, 1 -> 7, ..., 7 -> 1
        return "" + columnChar + rowNumber;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Position position = (Position) o;
        return row == position.row && column == position.column;
    }

    @Override
    public int hashCode() {
        return Objects.hash(row, column);
    }
}
