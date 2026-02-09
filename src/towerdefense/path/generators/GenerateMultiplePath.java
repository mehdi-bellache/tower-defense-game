package towerdefense.path.generators;

import java.util.HashMap;
import java.util.Random;

import towerdefense.boards.Board;
import towerdefense.path.Path;

/**
 * Generates multiple straight paths on a board.
 * The paths are horizontal or vertical; it is possible to have several paths that overlap.
 */
public class GenerateMultiplePath extends GeneratePath {

    /**
     * Creates a path generator for a board.
     *
     * @param board the board on which the paths will be generated
     */
    public GenerateMultiplePath(Board board) {
        super(board);
    }

    /**
     * Generates random directions for each path to be created.
     * Each path is assigned either a horizontal ('h') or vertical ('v') direction.
     *
     * @return a map associating each path index with its direction (may change in the future)
     */
    private HashMap<Integer, Character> generatePathDirections() {
        HashMap<Integer, Character> map = new HashMap<>();
        Random rand = new Random();
        

        // Assign a random direction (horizontal or vertical) for each path
        for (int i = 0; i < board.getNbPath(); i++) {
            int choice = rand.nextInt(2);
            if(choice == 0){
                map.put(i, 'h');
            } 
            else{
                map.put(i, 'v');
            }
        }

        return map;
    }

    /**
     * Generates multiple straight paths on the board.
     */
    @Override
    public void generate() {
        // Generate random directions for all paths (h = horizontal, v = vertical)
        HashMap<Integer, Character> pathDirections = this.generatePathDirections();
        Random rand = new Random();

        // For each path to generate
        for (Integer key : pathDirections.keySet()) {

            // Random direction order (normal or reversed)
            int directionSign = rand.nextInt(2);

            // Initialize a new Path
            Path currentPath = new Path();


            // Horizontal Path
            if(pathDirections.get(key) == 'h'){

                // Choosing a random row
                int fixedRowOrColumn = rand.nextInt(board.getRows());

                // Left to Right
                if(directionSign == 0){ 
                    for(int j = 0; j < board.getColumns(); j++){ 
                        board.getGrid()[fixedRowOrColumn][j].setPath();
                        currentPath.addCell(board.getGrid()[fixedRowOrColumn][j]);
                    }
                }
                // Right to left
                else{
                    for(int j = board.getColumns()-1; j >= 0; j--){
                        board.getGrid()[fixedRowOrColumn][j].setPath();
                        currentPath.addCell(board.getGrid()[fixedRowOrColumn][j]);
                    }
                }
                }

            // Vertical Path
            else if(pathDirections.get(key) == 'v'){
                // Choosing a random column 
                int fixedRowOrColumn = rand.nextInt(board.getColumns());

                // top to bottom
                if(directionSign == 0){
                    for(int j = 0; j < board.getRows(); j++){
                        board.getGrid()[j][fixedRowOrColumn].setPath();
                        currentPath.addCell(board.getGrid()[j][fixedRowOrColumn]);
                    }
                }
                // bottom to top
                else{
                    for(int j = board.getRows()-1; j >= 0; j--){
                        board.getGrid()[j][fixedRowOrColumn].setPath();
                        currentPath.addCell(board.getGrid()[j][fixedRowOrColumn]);
                    }
                }
            }

            // Set path into the board
            board.setPath(key, currentPath);

        }
    }
}
