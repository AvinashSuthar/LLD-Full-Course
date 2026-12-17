package creational.prototype.badcode;

public class Main {
    static void main() {

        Board board = new Board();
        board.addPiece(new GamePiece("black" , "e4"));
        board.addPiece(new GamePiece("white" , "a3"));
        Board newBoard = new Board();
        for(GamePiece gp : board.getGamePieces()){
            newBoard.addPiece(new GamePiece(gp.getColor() , gp.getPosition()));
        }

        System.out.println(board.getGamePieces().toString());
        System.out.println(newBoard.getGamePieces().toString());
    }
}
