package  towerdefense.boards;
import towerdefense.cell.*;
import towerdefense.*;
import java.util.*;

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

    public Cell[] getPath(){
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

    /**
     * return the possible neighbours of a cell
     * @param currentCell the cell we are at
     * @return the neighbours of the cell
     */
    private List<Cell> getAdjacentCells(Cell currentCell){
        List<Cell> neighbours = new ArrayList<>();
        int x = currentCell.getPosition().getX();
        int y = currentCell.getPosition().getY();
        for (Direction d : Direction.values()){
            int newX = x + d.getDx();
            int newY = y + d.getDy();
            if (inBounds(newX, newY)){
                neighbours.add(this.grid[newX][newY]);
            }
        }
        return neighbours;
    }

    /**
     * tells us if we are withing the board limits
     * @param x 
     * @param y 
     * @return true if (x,y) is within the board
     */
    private boolean inBounds(int x, int y){
        return x >= 0 && x < this.rows && y >= 0 && y < this.columns;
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
    
    public void generatePath(){

    }
    
}