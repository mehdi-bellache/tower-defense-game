package  towerdefense.boards;
import towerdefense.cell.*;
import towerdefense.*;
import java.util.*;


/**
 * Represent a classical borad where all ballons follow the same predefined path
 */
public class ClassicalBoard extends Board{

    /** Path followed by all ballons */
    private List<Cell> path;

    /**
     * Create a classical board and generates its path
     * @param rows number of rows
     * @param columns number of columns
     */
    public ClassicalBoard(int rows, int columns){
        super(rows, columns);
    }

    /**
     * Get the path of this
     * @return the path of this
     */
    public List<Cell> getPath(){
        return this.path;
    }

    @Override
    /**
     * @see Board#generateGrid()
     */
    public void generateGrid(){
        for (int i = 0; i < this.getRows(); i++) {
            for(int j= 0; j< this.getColumns(); j++){
                this.getGrid() [i][j] = new Cell(new Position(i,j));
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
                neighbours.add(this.getGrid()[newX][newY]);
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
        return x >= 0 && x < this.getRows() && y >= 0 && y < this.getColumns();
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
     * Make sure we're not on the borad's edge
     * @param cell the cell to check
     * @return true if the cell is on the border , false otherwise.
     */
    public boolean  isOnBorder(Cell cell){
        int x = cell.getPosition().getX();
        int y = cell.getPosition().getY();
        return x == 0 || x ==this.getRows() - 1 ||
                y==0 || y== this.getColumns()-1;
    }
    
    /**
     * @see Board#generatePath()
     */
    public void generatePath(){
        /* Implementation of first cell */
        this.path = new ArrayList<>();
        int startRow = (int) (Math.random() * this.getRows());
        Cell currCell = this.getGrid()[startRow][0];
        currCell.setPath();
        this.getPath().add(currCell);
        /* Create the whole path */
        while(!isOnBorder(currCell)){
            Cell nextCell = getNextCellPath(currCell);
            nextCell.setPath();
            this.getPath().add(nextCell);
            currCell = nextCell;
        }
    }
    
}