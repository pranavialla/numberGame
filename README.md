Rules of the game
All the tiles on the board will be a power of 2 like 2, 4, 8, 16, 32, 64, 128,...., 2048.
There are 4 possible moves: left, right, top, bottom.
On each move, all the tiles slide in the direction of the move until they are stopped by another tile or an edge.
A random tile will be inserted at a random empty spot on the board after every move.
If after sliding, two tiles with the same values collide in the direction of the slide then they will merge into a tile with the value being the total of the collided tiles.
Example: Two tiles numbered 4 will merge to form a tile numbered 8. The merging will happen in the direction of the movement.
A merged tile will not merge with another tile in the same move.
In case 3 consecutive tiles have the same number then the farther tile in the direction of the move will merge. In case all four tiles have the same number then the first two and last two will merge.
The game is won if the board has a tile numbered 2048.
The game is lost if there are no possible moves left: No empty tile and no adjacent tiles with the same number.

Create a command-line application for the above game with the following requirements:
Initialize the game with two tiles numbered 2 at random positions.
Print the board after initializing
Allow the user to make moves.
The user will make a move by entering a number.
0 denotes left
1 denotes right
2 denotes top
3 denotes bottom
Slide the tiles based on the value, if the slide is possible.
Add a random tile on the board
Print the board after the move
End the game if it is won or lost
Print "Congratulations" if the game is won
Print "Game over" if the game is lost


22422_ _
----444
Entities

222--

---42
---24

---444

22422_ _

merge w
    if(board[r][i+1==i && tem[lastAdded]==board[r][i])
        merge 
    else
        slide the tile without merge

Board
    String id
    int boardLength
    Tile[][] 


Tile
    String id 
   int  number

4 2
816


// User
Actions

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



    SlideTIles(0)
        //right
        r
        for(0-r)
            each row
                how many empty grids for that row
                lastmost = n-i










