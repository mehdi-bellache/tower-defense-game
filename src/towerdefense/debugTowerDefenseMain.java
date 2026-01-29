package towerdefense;

import towerdefense.balloons.Balloon;
import towerdefense.balloons.CumulusBalloon;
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
        Balloon b1 = new CumulusBalloon(bdisplay10X20.getPath());
        bdisplay10X20.addBalloon(b1);
        System.out.println(bdisplay10X20.getTextualRepresentation());
        while (!b1.isFinishedPath()){
            System.out.println(bdisplay10X20.getBalloonsStillAlive());
            bdisplay10X20.display();
            b1.update();
        }
        System.out.println(bdisplay10X20.getBalloonsStillAlive());
        
    }
}
