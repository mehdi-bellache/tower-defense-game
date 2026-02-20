package towerdefense.util;

/**
 * Represent a position in a 2D grid
 */
public class Position{

  /** attribute for the x */
  private int x ;

  /** attribute for the y */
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
   * @return the x position
   */
  public int getX(){
    return this.x ;
  }

  /**
   * getter for the y position
   * @return the y position
   */
  public int getY(){
    return this.y ; 
  }

  /**
   * Reresentate a position in a 2D grid
   * @return a representation of a position in a 2D grid
   */
  public String toString(){
    return "(x:"+ this.getX() + ",y:" + this.getY() +")";
  }

  public boolean equals(Object o){
    if(o instanceof Position){
      Position other = (Position) o;
      return (this.getX() == other.getX()) && (this.getY() == other.getY());
    }
    return false;
  }
  
}  