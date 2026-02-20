package towerdefense.path.generators;

import java.util.ArrayList;
import java.util.List;

import towerdefense.boards.Board;
import towerdefense.cell.*;
import towerdefense.path.Path;
import towerdefense.util.exceptions.MaxIterationReachedException;

/**
 * Generates a single valid path on a board.
 * The generated path starts on the left border of the board 
 */
public class GenerateOnePath extends GeneratePath {

    /**
     * Creates a path generator for a board.
     *
     * @param board the board on which the path will be generated
     */
    public GenerateOnePath(Board board) {
        super(board);
    }

    /**
     * Generates one valid path for the board.
     * The method randomly selects a starting cell on the left edge of the board, 
     * then chooses one of the neighboring cells that is not yet part of the path. 
     * If the path is invalid (e.g., the chosen cell is surrounded by cells that are already part of the path), 
     * the generation process restarts.
     * @throws MaxIterationReachedException in the event that no path has been found after a certain number of attempts
     * 
     * @see GeneratePath#generate()
     */
    @Override
    public void generate() {
        boolean validPath = false;
        int attempts = 0;
        int MAX_ATTEMPTS = 100;

        while (!validPath && attempts < MAX_ATTEMPTS) {

            this.path = new Path();
            attempts ++;
            
            try {
                int startRow = (int) (Math.random() * board.getRows());
                Cell currCell = board.getGrid()[startRow][0];

                currCell.setPath();
                this.path.addCell(currCell);

                int minLength = board.getRows();

                // Other conditions will need to be added here to obtain a more complex and controllable path 
                // (go to the right edge, top, bottom / Minimum number of cells for the path...).
                while (this.path.size() < minLength || !board.isOnBorder(currCell)) {
                    Cell nextCell = getNextCellPath(currCell);
                    nextCell.setPath();
                    this.path.addCell(nextCell);
                    currCell = nextCell;
                }

                validPath = true;

            } catch (IllegalStateException e) {
                this.path.clear(); // Remove the cells from the path and take away their status
            } 
        }

        if(!validPath){
            throw new MaxIterationReachedException("Unable to generate a valid path after" + MAX_ATTEMPTS +  "iterations.\n Hint: Try changing the board or generation settings.");
        }

        // Add to the board
        board.setPath(0, this.path);
    }

    /**
     * Returns a randomly selected next cell among the valid neighbours of the current cell.
     * A valid neighboring cell is a cell above, below, to the right, or to the left of the current cell that is not one of the neighbors.
     * The neighboring cell is obviously on the board.
     *
     * @param currentCell the current cell in the path
     * @return a valid neighbouring cell
     * @throws IllegalStateException if no valid neighbouring cell exists
     */
    private Cell getNextCellPath(Cell currentCell) {
        List<Cell> potentialNeighbours = new ArrayList<>();
        List<Cell> adjacentCells = board.getAdjacentCells(currentCell,1);  // Range of 1 for the moment, wait for Boris instructions.

        for (Cell cell : adjacentCells) {
            if (!cell.isOnPath()) {
                potentialNeighbours.add(cell);
            }
        }

        if (potentialNeighbours.isEmpty()) {
            throw new IllegalStateException("No neighbors available to continue the path from " + currentCell);
        }

        return potentialNeighbours.get((int) (Math.random() * potentialNeighbours.size()));
    }
}


