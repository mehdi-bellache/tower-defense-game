package towerdefense.boards;

import java.util.*;

import towerdefense.cell.*;
import towerdefense.balloons.*;
import towerdefense.towers.*;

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
    /* List of all active balloons on the board */
    private List<Balloon> activeBalloonsList;
    /* List of all active towers on the board */
    private List<Tower> activeTowersList;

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
        this.activeBalloonsList = new ArrayList<>();
        this.activeTowersList = new ArrayList<>();
        this.generateGrid();
    }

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

    /**
     * Get the list of all active balloons
     * @return the list of all active balloons
     */
    public List<Balloon> getActiveBalloons(){
        return this.activeBalloonsList;
    }

    /**
     * Get the list of all active towers
     * @return the list of all active towers
     */
    public List<Tower> getActiveTowers(){
        return this.activeTowersList;
    }

    /**
     * Initialize the board according to the "variant" of the game
     */
    protected abstract void generateGrid();

    /**
     * Initialize the path according to the "variant" of the game
     */
    protected abstract void generatePath();
}