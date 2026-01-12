package towerdefense.boards;

/**
 * Represent a random borad where all ballons will move hirontally or vertically 
 * depending on their spawn position 
 *  
 */
public class RandomBoard extends  Board{

    /**
     * Create a random board and initialize its grid
     * @param rows the number of rows
     * @param columns the number of columns
     */
    public RandomBoard(int rows, int columns){
        super(rows, columns);
    }

    @Override
    public void generateGrid(){
        for (int i = 0; i < this.rows; i++) {
            for(int j= 0; j< this.columns; j++){
                this.grid [i][j] = new Cell(new Position(i,j));
            }
        }
    }


    
    
}
