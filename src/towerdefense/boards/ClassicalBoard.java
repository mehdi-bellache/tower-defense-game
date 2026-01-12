package  towerdefense.boards;

/**
 * Represent a classical borad where all ballons follow the same predefined path
 */
public class ClassicalBoard extends Board{

    /**path followed by all ballons */
    private  Cell[] path;

    /**
     * Createsa classical board and generates its paths a
     * @param rows number of rows
     * @param columns number of columns
     */
    public ClassicalBoard(int rows, int columns){
        super(rows, columns);
        
    }

    public Cell getPath(){
        return this.path;
    }
    @Override
    public void generateGrid(){
        for (int i = 0; i < this.rows; i++) {
            for(int j= 0; j< this.columns; j++){
                this.grid [i][j] = new Cell(new Position(i,j));
            }
        }
    }

    public void generatePath(){

    }
    
}