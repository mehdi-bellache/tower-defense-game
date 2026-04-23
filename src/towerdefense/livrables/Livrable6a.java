package towerdefense.livrables;

import towerdefense.boards.*;
import towerdefense.game.*;

/**
 * 
 */
public class Livrable6a {

    private Livrable6a(){}

    public static void main(String[] args) {

        if (args.length < 2) {
            System.err.println("Usage: java Livrable6a <rows> <columns>");
            return;
        }
         if (args.length > 2) {
            System.out.println("Usage: java Livrable6a <rows> <columns>\n\tWarning: Other elements ignored\n");
        }


        try{
            int rows = Integer.parseInt(args[0]);
            int cols = Integer.parseInt(args[1]);

            if (rows <= 0 || cols <= 0) {
                System.err.println("Error: Dimensions must be positive integers.");
                return;
            }

            // Generate the board
            Board board = new ClassicalBoard(rows, cols);

            BloonTowerDefenseGame game = new InteractiveGame(board, true);
            game.play();

        } catch(NumberFormatException e){
            System.err.println("Usage: java Livrable6a <rows> <columns>\n\tError: Please enter valid integers.");
            return;
        }
        

        
    }

    


    
    
}
