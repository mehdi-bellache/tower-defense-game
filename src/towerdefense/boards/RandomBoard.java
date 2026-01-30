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
     * Generate random paths direction (Path n°i,Direction h/v)
     * @return a map with the direction number as key and h,v for it's direction
     */        
    private HashMap<Integer, Character> generatePathDirections(){
        HashMap<Integer, Character> map = new HashMap<>() ;
        Random rand = new Random();
        for(int i=0; i< this.getNbPath(); i++){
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
        HashMap<Integer, Character> pathDirections = this.generatePathDirections();
        Random rand = new Random();

        for (Integer key : pathDirections.keySet()) {
            int directionSign = rand.nextInt(2);
            if(pathDirections.get(key) == 'h'){
                int fixedRowOrColumn = rand.nextInt(this.getRows());
                if(directionSign == 0){ 
                    for(int j = 0; j<this.getColumns(); j++){
                        this.getGrid()[fixedRowOrColumn][j].setPath(); 
                        this.getMap(key).add(this.getGrid()[fixedRowOrColumn][j]);
                    }

                }
                else{
                    for(int j = this.getColumns()-1; j>=0; j--){
                        this.getGrid()[fixedRowOrColumn][j].setPath(); 
                        this.getMap(key).add(this.getGrid()[fixedRowOrColumn][j]);
                    }
                }
            }
            else if(pathDirections.get(key) == 'v'){
                int fixedRowOrColumn = rand.nextInt(this.getColumns());
                if(directionSign == 0){
                    for(int j = 0; j<this.getRows(); j++){
                        this.getGrid()[j][fixedRowOrColumn].setPath(); 
                        this.getMap(key).add(this.getGrid()[j][fixedRowOrColumn]);
                    }
                }
                else{
                    for(int j = this.getRows()-1; j>=0; j--){
                        this.getGrid()[j][fixedRowOrColumn].setPath(); 
                        this.getMap(key).add(this.getGrid()[j][fixedRowOrColumn]);
                    }
                }
            }

        }
    }   
}