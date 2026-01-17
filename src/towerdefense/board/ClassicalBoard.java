package  towerdefense.board;
import towerdefense.*;
import towerdefense.cell.*;
import towerdefense.util.*;
import java.util.*;


/**
 * Represent a classical borad where all ballons follow the same predefined path
 */
public class ClassicalBoard extends Board{

    /* Cell on the grid where balloons will appear */
    private Cell spawnCell;
    /* Cell on the grid where balloons will disappear  */
    private Cell endCell;

    /**
     * Create a classical board and generates its path
     * @param rows number of rows
     * @param columns number of columns
     */
    public ClassicalBoard(int rows, int columns){
        super(rows, columns);
        this.spawnCell = null ; 
        this.endCell = null ;
    }

    // ### GETTERS ### 

    /**
     * Get the spawn cell, where balloons will appear 
     * @return the spawn cell
     */
    public Cell getSpawnCell(){
        return this.spawnCell;
    }

    /**
     * Get the end cell, where balloons will disappear
     * @return the end cell
     */
    public Cell getEndCell(){
        return this.endCell;
    }


    /**
     * return a random next cell from the neighbours of current cell 
     * @param currentCell the cell we are at
     * @return the next random cell
     */
    private Cell getNextCellPath(Cell currentCell){
        List<Cell> potentialNeighbours = new ArrayList<Cell>();
        List<Cell> adjacentCells = getAdjacentCells(currentCell);
        for (Cell cell : adjacentCells){
            if (!(cell.isOnPath())){
                potentialNeighbours.add(cell);
            }
        }
        return potentialNeighbours.get((int)(Math.random() * potentialNeighbours.size()));
    }
    
    /**
     * @see Board#generatePath()
     */
    public void generatePath(){
        int startRow = (int) (Math.random() * this.getRows());
        Cell currCell = this.getGrid()[startRow][0];
        currCell.setPath();
        this.getPath().add(currCell);
         int minLength = this.getRows();
        while(this.getPath().size() < minLength || !isOnBorder(currCell)){
            Cell nextCell = getNextCellPath(currCell);
            nextCell.setPath();
            this.getPath().add(nextCell);
            currCell = nextCell;
        }
    }
    
}
