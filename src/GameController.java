import board.Board;
import board.Color;
import board.ImpossibleMoveException;
import board.Position;

import java.util.Scanner;

public class GameController {
    private final Board board;
    private Color currentPlayer;
    private static final Scanner scanner = new Scanner(System.in);

    public GameController() {
        this.board = new Board();
        this.currentPlayer = Color.WHITE;
    }

    /**
     * Запрашивает у пользователя ход в формате "e2 e4" и возвращает две позиции.
     */
    public Position[] readMove() {
        System.out.println("Ход игрока " + this.currentPlayer);
        System.out.print("Введите ход (например, 'e2 e4'): ");
        String input = scanner.nextLine().trim().toLowerCase();

        String[] parts = input.split(" ");
        if (parts.length != 2) {
            throw new IllegalArgumentException("Некорректный формат хода. Используйте две клетки, например: e2 e4");
        }

        Position from = parsePosition(parts[0]);
        Position to = parsePosition(parts[1]);

        return new Position[]{from, to};
    }

    /**
     * Преобразует строку вида "e4" в Position.
     */
    private static Position parsePosition(String chessNotation) {
        if (chessNotation.length() != 2) {
            throw new IllegalArgumentException("Некорректная клетка: " + chessNotation);
        }

        char colChar = chessNotation.charAt(0);
        char rowChar = chessNotation.charAt(1);

        if (colChar < 'a' || colChar > 'h') {
            throw new IllegalArgumentException("Буква должна быть от a до h: " + colChar);
        }
        if (rowChar < '1' || rowChar > '8') {
            throw new IllegalArgumentException("Цифра должна быть от 1 до 8: " + rowChar);
        }

        int col = colChar - 'a'; // 'a' -> 0, 'b' -> 1, ..., 'h' -> 7
        int row = '8' - rowChar; // '1' -> 7, '2' -> 6, ..., '8' -> 0

        return new Position(row, col);
    }

    public void runGame() {
        while (true) {
            askForMove();
        }
    }

    /**
     * Смена текущего игрока.
     */
    private void nextPlayer() {
        if (this.currentPlayer == Color.BLACK) {
            this.currentPlayer = Color.WHITE;
        } else {
            this.currentPlayer = Color.BLACK;
        }
    }

    /**
     * Запросить у игрока и сделать ход.
     */
    private void askForMove() {
        try {
            System.out.print(this.board);
            Position[] move = readMove();
            Position from = move[0];
            Position to = move[1];

            this.board.makeMove(from, to, this.currentPlayer);
            this.nextPlayer();
        } catch (IllegalArgumentException | ImpossibleMoveException e) {
            System.err.println("Ошибка: " + e.getMessage());
        }
    }
}
