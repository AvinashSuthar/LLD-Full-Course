package creational.prototype.badcode;

import java.util.ArrayList;
import java.util.List;

public class Board {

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
}
