package towerdefense.boards;


import towerdefense.cell.*;
import java.util.*;


//import towerdefense.path.*;

/**
 * Represent a classical borad where all ballons follow the same predefined path
 */
public class ClassicalBoard extends Board{


    /**
     * Create a classical board and generates its path
     * @param rows number of rows
     * @param columns number of columns
     */
    public ClassicalBoard(int rows, int columns){
        super(rows, columns, 1);
        //this.path = new GenerateOnePath(this);
        this.generatePath();
    }


    // ### PATH GENERATION ###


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
        if(potentialNeighbours.isEmpty()){
            throw new IllegalStateException("No neighbors available to continue the journey from " + currentCell);
        }
        return potentialNeighbours.get((int)(Math.random() * potentialNeighbours.size()));
    }

 
    
    /**
     * @see Board#generatePath()
     */
    @Override
    public void generatePath() {
        boolean validPath = false;

        while (!validPath) {
            try {
                int startRow = (int) (Math.random() * this.getRows());
                Cell currCell = this.getGrid()[startRow][0];

                currCell.setPath();
                this.getMap(0).add(currCell);

                int minLength = this.getRows();


                while ( this.getSizeMap() < minLength || !isOnBorder(currCell)) {
                    Cell nextCell = getNextCellPath(currCell);
                    nextCell.setPath();
                    this.getMap(0).add(nextCell);
                    currCell = nextCell;
                }

                validPath = true;

            } catch (IllegalStateException e) { 
                clearPath(this.getMap(0));
            }
        }
    }


 





    
    // /**
    //  * @see Board#generatePath()
    //  */
    // @Override
    // public void generatePath(){
    //     this.path.generate();
    // }
}