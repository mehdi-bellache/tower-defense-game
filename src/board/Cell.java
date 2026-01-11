package board ;

import java.util.* ;


/** class for Cell */
public class Cell{
  /** position the position of the Cell object */
  private Position position ;
  /** */
  private boolean isPath ;
  private ArrayList<Ballon> ballons ;
  private ArrayList<Tower> towers ;

  public Cell(Position position){
    this.position = position ;
    this.ballon = new ArrayList<>() ;
    this.tower = new ArrayList<>() ;
    this.isPath = false ; 
  }

  public Position getPosition(){
    return this.position ;
  }

  public boolean getIsPath(){
    return this.isPath ;
  }

  public void setIsPath(){
    this.isPath = true ; 
  }

  public ArrayList<Ballon> getBallon(){
    return this.ballon ;
  }

  public ArrayList<Tower> getTower(){
    return this.tower ;
  }

  public void addBallon(Ballon ballon){
    this.ballon.add(ballon) ;
  }

  public void addTower(Tower tower){
    this.tower.add(tower) ;
  }

  public void removeBallon(Ballon ballon){
    this.ballon.remove(ballon) ;
  }

  public void removeTower(Tower tower){
    this.tower.remove(tower) ;
  }


}