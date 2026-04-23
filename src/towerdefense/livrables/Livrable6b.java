package towerdefense.livrables;

import towerdefense.boards.*;
import towerdefense.game.*;

/**
 * 
 */
public class Livrable6b {

    private Livrable6b(){}

    public static void main(String[] args) {

        if (args.length < 3) {
            System.out.println("Usage: java Livrable6b <rows> <columns> <nbPaths>");
            return;
        }

        int rows = Integer.parseInt(args[0]);
        int cols = Integer.parseInt(args[1]);
        int nbPaths = Integer.parseInt(args[2]);

        // Generate the board
        Board board = new RandomBoard(rows, cols, nbPaths);


        BloonTowerDefenseGame game = new InteractiveGame(board, true);
        game.play();
    }



    
    
}
