package towerdefense; 
import java.util.*;

public class Position{
  /* attribut for the x */
  private int x ;
  /* attribut for the y */
  private int y ;
  /**
  * constructor for the position
  * @param  x the x position
  * @param  y the y position
  */
  public Position(int x, int y){
    this.x = x ;
    this.y = y ;
  }
  /**
   * getter for the x position
   * @return
   */
  public int getX(){
    return this.x ;
  }
  /**
   * getter for the y position
   * @return
   */
  public int getY(){
    return this.y ; 
  }
  
}  