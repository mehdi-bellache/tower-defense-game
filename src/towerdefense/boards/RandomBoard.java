package towerdefense.boards;

import java.util.HashMap;
import java.util.Random;
//import towerdefense.path.*; will be implemented after Deliverable 2

/**
 * Represent a random board where all ballons will move hirontally or vertically 
 * depending on their spawn position 
 */
public class RandomBoard extends Board{

    /**
     * Create a random board and initialize its grid
     * @param rows the number of rows
     * @param columns the number of columns
     * @param nbPath the number of path which will be generated
     */
    public RandomBoard(int rows, int columns, int nbPath){
        super(rows, columns,nbPath); 
        this.generatePath();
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
        for(int i = 0; i < this.getNbPath(); i++){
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
    * Generates random horizontal, vertical paths on the board.
    * Each path is stored in the Hashmap map and marked as a path cell.
     */
    @Override
    protected void generatePath(){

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
                int fixedRowOrColumn = rand.nextInt(this.getRows());

                // Left to Right
                if(directionSign == 0){ 
                    for(int j = 0; j < this.getColumns(); j++){
                        this.getGrid()[fixedRowOrColumn][j].setPath();
                        this.getMap(key).add(this.getGrid()[fixedRowOrColumn][j]);
                    }
                }
                // Right to left
                else{
                    for(int j = this.getColumns()-1; j >= 0; j--){
                        this.getGrid()[fixedRowOrColumn][j].setPath();
                        this.getMap(key).add(this.getGrid()[fixedRowOrColumn][j]);
                    }
                }
            }

            // Vertical Path
            else if(pathDirections.get(key) == 'v'){
                // Choosing a random column 
                int fixedRowOrColumn = rand.nextInt(this.getColumns());

                // top to bottom
                if(directionSign == 0){
                    for(int j = 0; j < this.getRows(); j++){
                        this.getGrid()[j][fixedRowOrColumn].setPath();
                        this.getMap(key).add(this.getGrid()[j][fixedRowOrColumn]);
                    }
                }
                // bottom to top
                else{
                    for(int j = this.getRows()-1; j >= 0; j--){
                        this.getGrid()[j][fixedRowOrColumn].setPath();
                        this.getMap(key).add(this.getGrid()[j][fixedRowOrColumn]);
                    }
                }
            }
    
        }

    }

}