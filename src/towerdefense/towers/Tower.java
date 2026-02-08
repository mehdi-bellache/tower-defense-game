package towerdefense.towers ; 

import java.util.List;

import towerdefense.balloons.Balloon;
import towerdefense.strategy.TargetStrategy;
import towerdefense.util.Position;

/**
 * Represent a tower in the Bloons Tower Defense game
 */
public abstract class Tower{

    /** Cost of the tower  */
    protected  int  cost;
    /**Attack range of the tower  */
    protected  double  range;
    /** Number of ticks between two shots */
    protected  int cadence;
    /**  Last tick when the tower fired*/
    protected  int lastShootTime;
    /** Position of the tower on the board */
    protected  Position position;
    /**Strategy used to select a target */
    protected TargetStrategy strategy;

    /**
     *  Create a new tower
     * @param cost
     * @param range
     * @param cadence
     * @param position
     */
    public Tower(int cost, double range, int cadence, Position position, TargetStrategy strategy){
        this.cadence = cadence;
        this.cost = cost;
        this.range = range ;
        this.lastShootTime= 0;
        this.position = position;
        this.strategy = strategy;
    }
    /**
     * get the cost of the tower
     * @return
     */
    public int getCost(){
        return this.cost;
    }
    /**
     * get the cadence of the tower
     * @return
     */
    public int getCadence(){
        return this.cadence;
    }
    /**
     * get the range of the tower
     * @return
     */
    public double  getRange(){
        return this.range;
    }
    /**
     * get the last shoot of the tower
     * @return
     */
    public int getLastShootTime(){
        return this.lastShootTime;
    }
    /**
     * get the position of the tower
     * @return
     */
    public Position getPosition(){
        return this.position;
    }
    /**
     * Chooses a balloon to attack among the balloons in range.
     *
     * @param balloons list of active balloons
     * @return a balloon in range, or null if none found
     */
    public Balloon chooseTarget(List<Balloon> balloons) {
        return strategy.selectTarget(this, balloons);
    }
    /**
     * Checks whether a balloon is inside the tower range.
     *
     * @param balloon balloon to test
     * @return true if balloon is in range
     */
    protected boolean isInRange(Balloon balloon) {

    Position balloonPos = balloon.getCurrentCell().getPosition();

    int dx = this.getPosition().getX() - balloonPos.getX();
    int dy = this.getPosition().getY() - balloonPos.getY();

    double distance = Math.sqrt(dx * dx + dy * dy);

    return distance <= this.range;
    }
    

    // /**
    //  * 
    //  */
    //  public void applyEvolution();
  

    /**
     * Returns the amount of money earned when selling the tower.
     *
     * @return half of the original cost
     */
    public int sell() {
        return this.cost;
    }

    /** 
    * Checks whether the tower can shoot at the current tick.
    * @param currentTick current game tick
    * @return true if enough time passed since last shot
     */
    public boolean canShoot(int currentTick) {
        return (currentTick - lastShootTime)>= cadence;
    }

    /**
     * Abstract method called when the tower shoots.
     * Must be implemented by subclasses.
     *
     * @param target balloon to attack
     */
    protected abstract void shoot(Balloon target);

}