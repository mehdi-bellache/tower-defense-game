package towerdefense.balloons.generator;

import java.util.Random;

import towerdefense.balloons.Balloon;
import towerdefense.balloons.CumulusBalloon;
import towerdefense.balloons.StratusBalloon;
import towerdefense.balloons.ZephyrBalloon;
import towerdefense.boards.Board;

/**
 * Generates balloons of random types and places them on random paths.
 */
public class RandomBalloonGenerator implements BalloonGenerator {

    private Random random ;

    @Override
    public void generateBalloons(int nbBalloon, Board board) {
        random = new Random();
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


