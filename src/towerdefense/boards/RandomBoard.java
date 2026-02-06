package towerdefense.boards;

import towerdefense.path.GenerateMultiplePath;

//import towerdefense.path.*; will be implemented after Deliverable 2

/**
 * Represent a random board where all ballons will move hirontally or vertically 
 * depending on their spawn position 
 */
public class RandomBoard extends Board{

    /**
     * Create a random board and initialize its grid
     * @param rows the number of rows
     * @param columns the number of columns
     * @param nbPath the number of path which will be generated
     */
    public RandomBoard(int rows, int columns, int nbPath){
        super(rows, columns,nbPath);
        this.path = new GenerateMultiplePath(this); 
        this.generatePath();
    }

    /**
    * Generates random horizontal, vertical paths on the board.
    * Each path is stored in the Hashmap map and marked as a path cell.
     */
    @Override
    protected void generatePath(){
        this.path.generate();

    }
}