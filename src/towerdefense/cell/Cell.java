package towerdefense.cell ;

import towerdefense.util.* ; 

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

  public boolean isOnPath(){
    return this.isPath ;
  }


  public void setPath(){
    this.isPath = true ; 
  }

  /**
   * A String representation of this (Path or not)
   * @return a representation of this
   */
  public String toString() {
    if (this.isOnPath()){
      return "P";
    }
    return " ";
  }

  
}