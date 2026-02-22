package towerdefense.balloons.generator;

import towerdefense.boards.*;
import towerdefense.balloons.*;

/**
 * A class for GenerateZephyr that implements BalloonGenerator
 * 
 * @see BalloonGenerator
 */
public class GenerateZephyr implements BalloonGenerator {

    /**
     * Generate Zephyr-style balloons
     */
    public GenerateZephyr() {
    }

    /**
     * A methode that serve to generate balloons on a given board
     * 
     * @param nbBalloon the number of balloons to generate on the board
     * @param board     the board where to generate the balloons on
     */
    @Override
    public void generateBalloons(int nbBalloon, Board board) {

        int nbPath = board.getNbPath();

        for (int b = 0; b < nbBalloon; b++) {
            int pathIndex = b % nbPath;
            board.addBalloon(new CumulusBalloon(board.getPathOfIndex(pathIndex)));
        }
    }

}