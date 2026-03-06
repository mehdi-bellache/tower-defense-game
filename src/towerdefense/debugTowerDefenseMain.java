package towerdefense;

import towerdefense.boards.Board;
import towerdefense.boards.ClassicalBoard;

/**
 * Class to debug the Tower Defense Game
 */
public class debugTowerDefenseMain {

    /**
     * Main file can be modified as the project progresses for debugging purposes.
     * 
     * @param args variable arguments depending on the debugging objective
     */
    public static void main(String[] args) {
        int columns = Integer.parseInt(args[0]);
        int rows = Integer.parseInt(args[1]);
        int nbBalloons = Integer.parseInt(args[2]);

        Board bdisplay10X20 = new ClassicalBoard(rows, columns);
        BloonTowerDefenseGame game = new BloonTowerDefenseGame(bdisplay10X20, true, nbBalloons);
        game.play();
    }
}
