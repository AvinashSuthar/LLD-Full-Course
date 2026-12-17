package creational.prototype.goodcode;

import creational.prototype.goodcode.GamePiece;

public class Main {
    static void main() {
        Board board
                 = new Board();
        board.addPiece(new GamePiece("black" , "e4"));
        board.addPiece(new GamePiece("white" , "a3"));

        System.out.println(board.getGamePieces().toString());
        Board newBoard = board.clone();
        System.out.println(newBoard.getGamePieces().toString());

    }
}
