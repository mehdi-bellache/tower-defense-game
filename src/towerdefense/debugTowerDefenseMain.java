package towerdefense;


import towerdefense.boards.Board;
import towerdefense.boards.ClassicalBoard;

/**
 * Class to debug the Tower Defense Game
 */
public class debugTowerDefenseMain {
    /**
     * Main file can be modified as the project progresses for debugging purposes.
     * @param args variable arguments depending on the debugging objective
     */
    public static void main(String[] args) {
        Board bdisplay10X20 = new ClassicalBoard(10, 10);
        BloonTowerDefenseGame game = new BloonTowerDefenseGame(bdisplay10X20, true);
        game.play();
    }
}
