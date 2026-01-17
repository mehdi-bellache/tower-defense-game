package towerdefense.board ;


import java.util.Random ; 
import java.util.List ;
import java.util.ArrayList ;
import java.util.HashMap ; 

/**
 * Represent a random borad where all ballons will move hirontally or vertically 
 * depending on their spawn position 
 *  
 */
public class RandomBoard extends  Board{

    /**
     * Represent the number of paths
     */
    private int nbPath ; 

    /**
     * Create a random board and initialize its grid
     * @param rows the number of rows
     * @param columns the number of columns
     */
    public RandomBoard(int rows, int columns, int nbPath){
        super(rows, columns);
        this.nbPath = nbPath ; 
        this.generatePathsOnGrid();
    }


            
    public HashMap<Integer, Character> generatePathDirections(){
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

    public void generatePathsOnGrid(){
        HashMap<Integer, Character> map = this.generatePathDirections();
        Random rand = new Random();

        for (Integer key : map.keySet()) {
            if(map.get(key) == 'h'){
                int randomNumber = rand.nextInt(this.rows);
                for(int j = 0; j<this.columns; j++){
                    this.grid[randomNumber][j].setPath(); 
                    this.path.add(this.grid[randomNumber][j]);
                }
            }
            else if(map.get(key) == 'v'){
                int randomNumber = rand.nextInt(this.columns);
                for(int j = 0; j<this.rows; j++){
                    this.grid[j][randomNumber].setPath(); 
                    this.path.add(this.grid[j][randomNumber]);
                }
            }

        }

    }


    @Override
    /**
     * @see Board#generatePath()
     */
    protected void generatePath(){return;}






     
}