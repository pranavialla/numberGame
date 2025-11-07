package Service;

import javax.management.InvalidAttributeValueException;

import Entity.Board;
import Entity.Move;
import Entity.Tile;
import Utility.BoardsUtility;
import Utility.BoardsUtility.*;

/*


initilise with 2 tiles - Board

CheckGameStatus
    print state
    make moves(Move)

    SlideTIles

    if(2048 in any tile) 
        if any merged tile is 2048 then Congratulations
    
    if(notSpaceLeft) 
        if no slide happened  Game over
    
    addRandomTileToEMptyPosition
        firstTile

*/

public class Game {
    Board board;
    Tile[][] gameBoard ;
    public Game(int n) throws InvalidAttributeValueException{
        if(n<2)  throw new InvalidAttributeValueException("board value should be greater than 1");
        board = new Board(n);
        gameBoard = board.getGameBoard();

        gameBoard[0][0] = new Tile(2);
        gameBoard[0][1] = new Tile(2); 
        BoardsUtility.view(gameBoard);
    }


    public boolean makeMake(Move curMove ){
        if(curMove.equals(Move.BOTTOM)) slidBottom();
        else if(curMove.equals(Move.TOP)) slidTop();
        else if(curMove.equals(Move.LEFT)) slidLeft();
        else if(curMove.equals(Move.RIGHT)) slidRight();
        return true;
    }

    /*
     * 
     * 
     * for(0-r)
            each row
                how many empty grids for that row
                lastmost = n-i

     * merge w
    if(board[r][i+1]==i && tem[lastAdded]==board[r][i])
        merge 
    else
        slide the tile without merge
    */
    public void slidLeft(){
        for(int r =0; r<board.getBoardLength(); r++){
            Tile[] curRowToSlide = gameBoard[r];
            Tile[] tempCurRow = gameBoard[r];
            int pointerToTemp = 0;
            int firstNonEmpty = 0;
            while(firstNonEmpty < board.getBoardLength() && curRowToSlide[firstNonEmpty]!=null) firstNonEmpty++;
            Tile prevTile = null;
            for(int c=firstNonEmpty; c<gameBoard.length; c++){
                Tile curTile = curRowToSlide[c];

                if(prevTile!=null && curTile.getNumber()==prevTile.getNumber() &&
                     (pointerToTemp!=0 && curTile.getNumber()==tempCurRow[pointerToTemp-1].getNumber())){
                        tempCurRow[pointerToTemp-1].setNumber(  2*tempCurRow[pointerToTemp].getNumber());
                }
                else{
                     tempCurRow[pointerToTemp].setNumber(curTile.getNumber());
                     prevTile = tempCurRow[pointerToTemp];
                     pointerToTemp++;
                }
            }
        }


    }

    public void slidRight(){
        for(int r =0; r<board.getBoardLength(); r++){
            Tile[] curRowToSlide = gameBoard[r];
            Tile[] tempCurRow = gameBoard[r];
            int pointerToTemp = board.getBoardLength()-1;
            int firstNonEmpty = board.getBoardLength()-1;
            while(firstNonEmpty >=0 && curRowToSlide[firstNonEmpty]!=null) firstNonEmpty--;
            Tile prevTile = null;
            for(int c=firstNonEmpty; c>=0; c--){
                Tile curTile = curRowToSlide[c];

                if(prevTile!=null && curTile.getNumber()==prevTile.getNumber() &&
                     (pointerToTemp!=board.getBoardLength()-1 && curTile.getNumber()==tempCurRow[pointerToTemp+1].getNumber())){
                        tempCurRow[pointerToTemp+1].setNumber(  2*tempCurRow[pointerToTemp].getNumber());
                }
                else{
                    tempCurRow[pointerToTemp].setNumber(curTile.getNumber());
                    prevTile = tempCurRow[pointerToTemp];
                    pointerToTemp--;
                }
            }
        }
    }


    public void slidTop(){
        for(int c =0; c<board.getBoardLength(); c++){
            Tile[] curColToSlide = gameBoard[c];
            Tile[] tempCurCol = gameBoard[c];
            int pointerToTemp = 0;
            int firstNonEmpty = 0;
            while(firstNonEmpty < board.getBoardLength() && curColToSlide[firstNonEmpty]!=null) firstNonEmpty++;
            Tile prevTile = null;
            for(int r=firstNonEmpty; r>=0; r--){
                Tile curTile = curColToSlide[c];

                if(prevTile!=null && curTile.getNumber()==prevTile.getNumber() &&
                     (pointerToTemp!=0 && curTile.getNumber()==tempCurCol[pointerToTemp-1].getNumber())){
                        tempCurCol[pointerToTemp-1].setNumber(  2*tempCurCol[pointerToTemp].getNumber());
                }
                else{
                    tempCurCol[pointerToTemp].setNumber(curTile.getNumber());
                    prevTile = tempCurCol[pointerToTemp];
                    pointerToTemp++;
                }
            }
        }
    }

    public void slidBottom(){
        for(int c =0; c<board.getBoardLength(); c++){
            Tile[] curColToSlide = gameBoard[c];
            Tile[] tempCurCol = gameBoard[c];
            int pointerToTemp = board.getBoardLength()-1;
            int firstNonEmpty = board.getBoardLength()-1;
            while(firstNonEmpty >=0 && curColToSlide[firstNonEmpty]!=null) firstNonEmpty--;
            Tile prevTile = null;
            for(int r=firstNonEmpty; r>=0; r--){
                Tile curTile = curColToSlide[c];

                if(prevTile!=null && curTile.getNumber()==prevTile.getNumber() &&
                     (pointerToTemp!=board.getBoardLength()-1 && curTile.getNumber()==tempCurCol[pointerToTemp+1].getNumber())){
                        tempCurCol[pointerToTemp-1].setNumber(  2*tempCurCol[pointerToTemp].getNumber());
                }
                else{
                    tempCurCol[pointerToTemp].setNumber(curTile.getNumber());
                    prevTile = tempCurCol[pointerToTemp];
                    pointerToTemp--;
                }
            }
        }
    }






}
