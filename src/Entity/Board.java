package Entity;

import java.util.UUID;

public class Board {
    private final UUID id ; 
    private final int boardLength ;
    private final Tile[][] gameBoard;

    public Tile[][] getGameBoard() {
        return gameBoard;
    }

    public Board(int n){
        boardLength = n;
        gameBoard = new Tile[n][n];
        id =  UUID.randomUUID();
    }

    public UUID getId() {
        return id;
    }
    public int getBoardLength() {
        return boardLength;
    }

    
   
}
