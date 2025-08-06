package pieces;

import board.Color;
import board.Position;

/**
 * Шахматная фигура.
 */
public abstract class Piece implements Movable{
   private Position currentPosition;
   private final Color color;

   public Piece(Color color) {
      this.color = color;
   }

   public Color getColor() {
      return color;
   }

   public Position getCurrentPosition() {
      return currentPosition;
   }

   public void setCurrentPosition(Position currentPosition) {
      this.currentPosition = currentPosition;
   }

   @Override
   public void move(Position position) {
      System.out.println("Возможные ходы: " + this.getPossibleMoves());
      if (this.getPossibleMoves().contains(position)) {
         this.setCurrentPosition(position);
      }
   }

}
