package towerdefense.balloons.generator;

import java.util.Random;

import towerdefense.balloons.*;
import towerdefense.boards.Board;

/**
 * Generates balloons of random types and places them on random paths.
 */
public class RandomBalloonGenerator implements BalloonGenerator {

    /**
     * Generates balloons randomly of the following types:
     * - ZephyrBalloon
     * - StratusBalloon
     * - CumulusBalloon
     */
    public RandomBalloonGenerator() {
    }

    /**
     * Randomly generate a number of balloons and place them on the path(s) of the
     * selected board.
     * 
     * @param nbBalloon number of balloons that will be generated
     * @param board     the selected board where the balloons will be placed
     */
    @Override
    public void generateBalloons(int nbBalloon, Board board) {
        Random random = new Random();
        int nbPath = board.getNbPath();
        for (int i = 0; i < nbBalloon; i++) {
            int pathIndex = random.nextInt(nbPath);
            int type = random.nextInt(3);
            Balloon balloon;
            if (type == 0) {
                balloon = new CumulusBalloon(board.getPathOfIndex(pathIndex));
            } else if (type == 1) {
                balloon = new ZephyrBalloon(board.getPathOfIndex(pathIndex));
            } else {
                balloon = new StratusBalloon(board.getPathOfIndex(pathIndex));
            }
            board.getActiveBalloons().add(balloon);
        }
    }
}
