package Utility;

import Entity.Tile;

public final class BoardsUtility {
    public static void view(Tile[][] gameBoards){
        for(Tile[] row : gameBoards){
            for(Tile grid : row){
                System.out.print(grid + " ");
            }
             System.out.println();
        }
    }
}
