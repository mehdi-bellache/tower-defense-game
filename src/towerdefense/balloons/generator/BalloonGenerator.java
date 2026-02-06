package towerdefense.balloons.generator ; 


import towerdefense.boards.* ; 



/** An interface for BalloonGenerator */
public interface BalloonGenerator { 


  /**
   * abstract methode that serve to generate balloons on a given board
   * 
   * @param nbBalloon the number of balloons to generate on the board
   * @param board the board where to generate the balloons on 
   */
  public void generateBalloons(int nbBalloon, Board board);
  
}