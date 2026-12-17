package creational.prototype.goodcode;

import java.util.ArrayList;
import java.util.List;

public class Board  implements  Prototype<Board>{

    private List<GamePiece> gamePieces = new ArrayList<>();

    public Board() {
    }

    public void addPiece(GamePiece gamePiece) {
        this.gamePieces.add(gamePiece);
    }

    public List<GamePiece> getGamePieces() {
        return gamePieces;
    }

    public void setGamePieces(List<GamePiece> gamePieces) {
        this.gamePieces = gamePieces;
    }

    @Override
    public Board clone() {
        Board newBoard = new Board();
        for(GamePiece gamePiece : gamePieces){
            newBoard.addPiece(gamePiece.clone());
        }
        return  newBoard;
    }
}
