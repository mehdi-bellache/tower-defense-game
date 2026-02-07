package towerdefense.path;
import java.util.HashMap;
import java.util.Random;

import towerdefense.boards.*;
public class GenerateMultiplePath extends GeneratePath{
    /**
     * constructor for GenerateMultiplePath
     * @param board the Random Board
     */
    public GenerateMultiplePath(RandomBoard board){
        super(board);
    }


    /**
    * Generates random directions for each path.
    * h = horizontal, v = vertical.
    *
    * @return a map where the key is the path index and the value is its direction ('h' or 'v')
    */
    private HashMap<Integer, Character> generatePathDirections(){
        HashMap<Integer, Character> map = new HashMap<>();
        Random rand = new Random();

        // For each path, assign randomly a direction( horizonta 'h' or vertical 'v')
        for(int i = 0; i < board.getNbPath(); i++){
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

    @Override
    public void generate(){
        // Get path directions (h = horizontal, v = vertical)
        HashMap<Integer, Character> pathDirections = this.generatePathDirections();
        Random rand = new Random();

        // For each path to generate
        for (Integer key : pathDirections.keySet()) {

            // Random direction order (normal or reversed)
            int directionSign = rand.nextInt(2);

            // Horizontal Path
            if(pathDirections.get(key) == 'h'){

                // Choosing a random row
                int fixedRowOrColumn = rand.nextInt(board.getRows());

                // Left to Right
                if(directionSign == 0){ 
                    for(int j = 0; j < board.getColumns(); j++){
                        board.getGrid()[fixedRowOrColumn][j].setPath();
                        board.getMap(key).add(board.getGrid()[fixedRowOrColumn][j]);
                    }
                }
                // Right to left
                else{
                    for(int j = board.getColumns()-1; j >= 0; j--){
                        board.getGrid()[fixedRowOrColumn][j].setPath();
                        board.getMap(key).add(board.getGrid()[fixedRowOrColumn][j]);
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
                        board.getMap(key).add(board.getGrid()[j][fixedRowOrColumn]);
                    }
                }
                // bottom to top
                else{
                    for(int j = board.getRows()-1; j >= 0; j--){
                        board.getGrid()[j][fixedRowOrColumn].setPath();
                        board.getMap(key).add(board.getGrid()[j][fixedRowOrColumn]);
                    }
                }
            }
    
        }
    }
}

