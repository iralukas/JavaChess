package board;

public class ImpossibleMoveException extends Exception {
    public ImpossibleMoveException(Position position, String message) {
        super("Ход невозможен: " + position + message);
    }
}
