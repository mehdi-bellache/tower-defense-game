package towerdefense.balloons.generator;

import towerdefense.boards.*;

/** An interface for BalloonGenerator */
public interface BalloonGenerator {

  /**
   * abstract methode that serve to generate balloons on a given board
   * 
   * @param nbBalloon number of balloons that will be generated
   * @param board     the selected board where the balloons will be placed
   * @param gameLevel The game level at the start of the game (can be ignored by static generators).
   */
  public void generateBalloons(int nbBalloon, Board board, int gameLevel);

}