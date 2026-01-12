package towerdefense.cell;
import towerdefense.*;


/** class for Cell */
public class Cell{
  /** position the position of the Cell object */
  private Position position ;
  /** attribut for the path*/
  private boolean isPath ;
  /** constructor for Cell
   * @param position the position of the Cell object
  */
  public Cell(Position position){
    this.position = position ;
    this.isPath = false ; 
  }
  /**
   * get the position of the Cell object
   * @return the position of the Cell object
   */
  public Position getPosition(){
    return this.position ;
  }
  /**
   * let us know if position can be Occupied
    @return true if position can be Occupied
   */
  public boolean canBeOccupied(){
    return !(this.isPath) ; 
  }
  /**
   * set the cell in path
   */
  public void setPath(){
    this.isPath = true ; 
  }
  
}