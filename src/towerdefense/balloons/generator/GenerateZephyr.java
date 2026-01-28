package towerdefense.balloons.generator ; 

import towerdefense.boards.* ; 
import towerdefense.balloons.* ; 


public class GenerateZephyr implements BalloonGenerator{


    @Override
    public void generateBalloons(int nbBalloon, Board board) {

        int nbPath = board.getNbPath();

        for (int b = 0; b < nbBalloon; b++) {
            int pathIndex = b % nbPath;
            board.getActiveBalloons().add(new CumulusBalloon(board.getMap(pathIndex)));
        }
    }

}