package towerdefense.path.generators;

import java.util.HashMap;
import java.util.Random;

import towerdefense.boards.Board;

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
        Board Board = (Board) this.board;

        // Assign a random direction (horizontal or vertical) for each path
        for (int i = 1; i <= Board.getNbPath(); i++) {
            int choice = rand.nextInt(2);
            map.put(i, choice == 0 ? 'h' : 'v');
        }

        return map;
    }

    /**
     * Generates multiple straight paths on the board.
     */
    @Override
    public void generate() {
        // Generate random directions for all paths
        HashMap<Integer, Character> map = this.generatePathDirections();
        Random rand = new Random();

        
        for (Integer key : map.keySet()) {

            // Horizontal path
            if (map.get(key) == 'h') {
                int randomRow = rand.nextInt(board.getRows());

                for (int j = 0; j < board.getColumns(); j++) {
                    board.getGrid()[randomRow][j].setPath(); // mark cell
                    board.getPath().add(board.getGrid()[randomRow][j]); // add to path list
                }

            // Vertical path
            } else if (map.get(key) == 'v') {
                int randomColumn = rand.nextInt(board.getColumns());

                for (int j = 0; j < board.getRows(); j++) {
                    board.getGrid()[j][randomColumn].setPath(); // mark cell
                    board.getPath().add(board.getGrid()[j][randomColumn]); // add to path list
                }
            }
        }
    }
}
