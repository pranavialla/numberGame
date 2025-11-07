package Entity;

import java.util.UUID;

public class Tile {
    private final UUID id ; 
    private final int number ;
    public Tile(int n){
        number = n;
        id = UUID.randomUUID();
    }
    public UUID getId() {
        return id;
    }
    public int getNumber() {
        return number;
    }
    public void setNumber(int i) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'setNumber'");
    }
    
}
