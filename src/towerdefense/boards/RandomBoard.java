package towerdefense.boards;

import java.util.HashMap;
import java.util.Random;
import towerdefense.path.*;

/**
 * Represent a random board where all ballons will move hirontally or vertically 
 * depending on their spawn position 
 */
public class RandomBoard extends Board{

    /**
     * Represent the number of paths
     */
    private int nbPath ; 

    /**
     * Create a random board and initialize its grid
     * @param rows the number of rows
     * @param columns the number of columns
     * @param nbPath the number of path which will be generated
     */
    public RandomBoard(int rows, int columns, int nbPath){
        super(rows, columns);
        this.nbPath = nbPath ;
        this.path = new GenerateMultiplePath(this);
        this.generatePath();
    }

    /**
     * getter for the nb of Path
     * @return nb of PATHS
     */

    public int getNbPaths(){
        return this.nbPath;
    }


    /**
     * Generate random paths direction (Path n°i,Direction h/v)
     * @return a map with the direction number as key and h,v for it's direction
     */        
    private HashMap<Integer, Character> generatePathDirections(){
        HashMap<Integer, Character> map = new HashMap<>() ;
        Random rand = new Random();
        for(int i=1;i<=this.nbPath; i++){
            int choice = rand.nextInt(2);
            if( choice == 0){
                map.put(i,'h');
            }
            else{
                map.put(i,'v');
            }
        }
        return map ;
    }


    @Override
    /**
     * @see Board#generatePath()
     */
    protected void generatePath(){
        HashMap<Integer, Character> map = this.generatePathDirections();
        Random rand = new Random();

        for (Integer key : map.keySet()) {
            if(map.get(key) == 'h'){
                int randomNumber = rand.nextInt(this.getRows());
                for(int j = 0; j<this.getColumns(); j++){
                    this.getGrid()[randomNumber][j].setPath(); 
                    this.getPath().add(this.getGrid()[randomNumber][j]);
                }
            }
            else if(map.get(key) == 'v'){
                int randomNumber = rand.nextInt(this.getColumns());
                for(int j = 0; j<this.getRows(); j++){
                    this.getGrid()[j][randomNumber].setPath(); 
                    this.getPath().add(this.getGrid()[j][randomNumber]);
                }
            }

        }
    }


    
    
}
