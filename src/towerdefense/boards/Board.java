package towerdefense.boards;


import java.util.ArrayList;
import java.util.List;

import towerdefense.cell.Cell;
import towerdefense.util.Direction;
import towerdefense.util.Position;

/**
 * Representate a board for the Bloons Tower Defense Game
 */
public abstract class Board {

    /* The 2-dimensional grid containing cells */
    private Cell[][] grid;
    /* Number of rows in this */
    private int rows;
    /* Number of columns in this */
    private int columns;
    /* Cell on the grid where balloons will appear */
    private Cell spawnCell;
    /* Cell on the grid where balloons will disappear  */
    private Cell endCell;
    // /* List of all active balloons on the board */
    // private List<Balloon> activeBalloonsList;
    // /* List of all active towers on the board */
    // private List<Tower> activeTowersList;
    /* The path on the grid */
    private List<Cell> path;

    /**
     * Construct a board with the desired number of rows and columns
     * @param rows desired number of rows
     * @param columns desired number of columns
     */
    public Board(int rows, int columns){
        this.rows = rows;
        this.columns = columns;
        this.spawnCell = null;
        this.endCell = null;
        // this.activeBalloonsList = new ArrayList<>();
        // this.activeTowersList = new ArrayList<>();
        this.grid = new Cell[rows][columns];
        this.generateGrid();
        this.generatePath();
    }


    // ### GETTERS ###


    /**
     * Get the number of rows in this
     * @return the number of rows in this
     */
    public int getRows(){
        return this.rows;
    }

    /**
     * Get the number of columns in this
     * @return the number of columns in this
     */
    public int getColumns(){
        return this.columns;
    }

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
     * Get the full grid of this
     * @return the full grid of this
     */
    public Cell[][] getGrid(){
        return this.grid;
    }

    // /**
    //  * Get the list of all active balloons
    //  * @return the list of all active balloons
    //  */
    // public List<Balloon> getActiveBalloons(){
    //     return this.activeBalloonsList;
    // }

    // /**
    //  * Get the list of all active towers
    //  * @return the list of all active towers
    //  */
    // public List<Tower> getActiveTowers(){
    //     return this.activeTowersList;
    // }

    /**
     * Get the path of this
     * @return the path of this
     */
    public List<Cell> getPath(){
        return this.path;
    }


    // ### TOOLS ###


    /**
     * tells us if we are withing the board limits
     * @param x 
     * @param y 
     * @return true if (x,y) is within the board
     */
    public boolean inBounds(int x, int y){
        return x >= 0 && x < this.getRows() && y >= 0 && y < this.getColumns();
    }    
    
   
    /**
     * Make sure we're not on the board's edge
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
     * return the possible neighbours of a cell
     * @param currentCell the cell we are at
     * @return the neighbours of the cell
     */
    public List<Cell> getAdjacentCells(Cell currentCell){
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


    // ### INITIALIZATION ###

    /**
     * Initialize the board
     */
    public void generateGrid(){
        for (int i = 0; i < this.getRows(); i++) {
            for(int j= 0; j< this.getColumns(); j++){
                this.getGrid() [i][j] = new Cell(new Position(i,j));
            }
        }
    }

    /**
     * Initialize the path according to the "variant" of the game
     */
    protected abstract void generatePath();



    // ### OTHER ###

    /**
     * Display a graphical representation of the board
     */
    public void display(){
        String dataOfALine = "";
        String displayLettersAbove = "";
        for(int k = 0; k < this.grid[0].length; k ++){
            displayLettersAbove += "    " + (char) (65 + k);
        }
        System.out.println(displayLettersAbove);
        for(int i = 0; i < this.grid.length; i++){
            System.out.println("  +---+" + "+---+".repeat(this.grid[0].length - 1));
            for(int j = 0; j < this.grid[0].length; j++){
                dataOfALine += ("| " + this.getGrid()[i][j] + " |");
            }
            System.out.println((i + 1) + " " + dataOfALine);
            dataOfALine = "";  
        }
        System.out.println("  +---+" + "+---+".repeat(this.grid[0].length - 1));        
    }

    /**
     *  return A Textual representation of the board
     * 
     * @return A Textual representation of the board 
     * 
     */
    public String getTextualRepresentation(){
        String description =  "A Board of "+this.rows+" rows and "+this.columns+" columns, contains "+this.getPath().size()+" cell path, the coordinate of the cells path are : \n" ;

        for(Cell c : this.getPath()){
            description = description + "(x="+c.getPosition().getX()+", y="+c.getPosition().getY()+")\t";
        }
        return description ;
    }

}