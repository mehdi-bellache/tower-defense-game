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
            System.out.println("Usage: java Livrable6a <rows> <columns>");
            return;
        }

        int rows = Integer.parseInt(args[0]);
        int cols = Integer.parseInt(args[1]);

        // Generate the board
        Board board = new ClassicalBoard(rows, cols);


        BloonTowerDefenseGame game = new InteractiveGame(board, true);
        game.play();
    }



    
    
}
