package towerdefence.cell ;

import java.util.* ;


/** class for Cell */
public class Cell{
  /** position the position of the Cell object */
  private Position position ;
  /** */
  private boolean isPath ;

  public Cell(Position position){
    this.position = position ;
    this.isPath = false ; 
  }

  public Position getPosition(){
    return this.position ;
  }

  public boolean canBeOccupied(){
    return !(this.isPath) ; 
  }

  public void setPath(){
    this.isPath = true ; 
  }
  
}