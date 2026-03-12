package towerdefense.towers;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import towerdefense.balloons.Balloon;
import towerdefense.boards.Board;
import towerdefense.cell.Cell;
import towerdefense.strategy.Strategy;
import towerdefense.util.Position;



/**
 * Represent a tower in the Bloons Tower Defense game
 */
public abstract class Tower {

    /** Cost of the tower */
    protected int cost;
    /** Attack range of the tower */
    protected int baseRange;
    /** Number of ticks between two shots */
    protected int cadence;
    /** Last tick when the tower fired */
    protected int lastShootTime;
    /** Position of the tower on the board */
    protected Position position;
    /** Strategy used to select a target */
    protected Strategy strategy;
    /** The upgrades the tower currently has */
    private  Set<String> activeUpgrades;
    /** A list of upgrades this tower is allowed to buy*/
    private  Set<String> allowedUpgradeIds;
    /** the  original stats*/
    protected int baseDamge;

    /**
     * Create a new tower
     * 
     * @param cost the cost the player will have to spend to place this tower
     * @param range the tower's attack range
     * @param cadence the tower's rate of fire
     * @param position the current position of the tower
     * @param strategy the strategy used by the tower
     */
    public Tower(int cost, int baseRange, int cadence, Position position, Strategy strategy) {
        this.cadence = cadence;
        this.cost = cost;
        this.baseRange = baseRange;
        this.lastShootTime = 0;
        this.position = position;
        this.strategy = strategy;
        this.activeUpgrades = new HashSet<>();
        this.allowedUpgradeIds = new  HashSet<>();
    }

    /**
     * get the cost of the tower
     * 
     * @return the cost of the tower
     */
    public int getCost() {
        return this.cost;
    }

    /**
     * get the cadence of the tower
     * 
     * @return the cadence of the tower
     */
    public int getCadence() {
        return this.cadence;
    }

    /**
     * get the range of the tower
     * 
     * @return the range of the tower
     */
    public int getRange() {
        return this.baseRange;
    }

    /**
     * get the last shoot of the tower
     * 
     * @return the last shoot time of the tower
     */
    public int getLastShootTime() {
        return this.lastShootTime;
    }

    /**
     * get the position of the tower
     * 
     * @return the position of the tower
     */
    public Position getPosition() {
        return this.position;
    }

    /**
     * return the strategy of the tower object
     * 
     * @return the strategy of the tower object
     */
    public Strategy getStrategy() {
        return this.strategy;
    }

    /**
     * return all the list of selected balloons
     * 
     * @return the list of selected balloons
     */
    public List<Balloon> getTargets() {
        return this.strategy.selectTarget();
    }

    /**
     * get the base damage of the tower
     * @return the base damage of the tower
     */
    public int getBaseDamage(){
        return this.baseDamge;
    }

    

    /**
     * return a bolean to see if a Tower object has an infinite range or not
     * 
     * @return <code>true </code> if the tower has an infinite range,
     *         <code>false</code> otherwise.
     */
    public boolean hasInfiniteRange() {
        return this.baseRange == -1;
    }

    /**
     * Returns the list of all board cells that are within the tower's attack range.
     * @param board board the game board
     * @return the list of reachable cells
     */
    public List<Cell> getCellsInRange(Board board) {
    int cellRange = this.getRange() / 100;
    Cell myCell = board.getCell(this.position);
    return board.getAdjacentCells(myCell, cellRange);
}

    /**
     * Checks whether a balloon is inside the tower range.
     *
     * @param balloon balloon to test
     * @return <code>true</code> if balloon is in range, <code>false</code>
     *         otherwise.
     */
    protected boolean isInRange(Balloon balloon,Board board) {

       List<Cell> reachableCells = this.getCellsInRange(board);
       Cell balloonCell = board.getCell(balloon.getPosition());
       return reachableCells.contains(balloonCell);
    }

    // /**
    // *
    // */
    // public void applyEvolution();

    // /**
    //  * Returns the amount of money earned when selling the tower.
    //  *
    //  * @return half of the original cost
    //  */
    // public int sell() {
    //     return this.cost / 2;
    // }

    /**
     * Checks whether the tower can shoot at the current tick.
     * 
     * @param currentTick current game tick
     * @return true if enough time passed since last shot
     */
    public boolean canShoot(int currentTick) {
        return (currentTick - lastShootTime) >= cadence;
    }

    /**
     * Sets the targeting strategy of the tower
     * 
     * @param strategy the strategy to assign to this tower
     */
    public void setStrategy(Strategy strategy) {
        this.strategy = strategy;
    }

    /**
     * Makes the tower act, fires an arrow, a bomb, triggers an effect, etc
     */
    public abstract void act(int tick);

    /**
     * Adds the upgrade from the active list.
     * @param id id The unique identifier of the upgrade
     */
    public void addUpgrade(String id){
        this.activeUpgrades.add(id);
    }
    /**
     * Remove the upgrade from the active list.
     * @param id id The unique identifier of the upgrade
     */
    public void removeUpgrade(String id){
        if ( ! this.activeUpgrades.contains(id)){
            System.out.println("this id doesn't exits on this tower");
        }
        this.activeUpgrades.remove(id);
    }
     /* sets the last time the tower shot
     * 
     * @param lastShootTime the lastShootTime of Tower Object
     */
    public void setLastShootTime(int lastShootTime) {
        this.lastShootTime = lastShootTime;
    }

    /**
     * Checks if the tower already has a specific upgrade.
     * @param id id The unique identifier of the upgrade
     * @return
     */
    public boolean hasUpgrade(String id){
        return this.activeUpgrades.contains(id);
    }

    /**
     * Checks if the tower is allowed to have this upgrade and doesn't already own it
     * @param id id The unique identifier of the upgrade
     * @return true if the upgrade can be applied, false otherwise
     */
    public boolean canAcceptUpgrade(String id){
        return  this.allowedUpgradeIds.contains(id) && ! (this.hasUpgrade(id)) ;
         
    }

    // <<< DEBUG >>> //

    /**
     * A String representation of this tower
     * 
     * @return a representation of this tower
     */
    public String getTextualRepresentation() {
        return "Type: " + this.getClass().getSimpleName() +
                " / Position: " + this.getPosition() +
                " / Strategy: " + this.getStrategy().getClass().getSimpleName();
    }

    /**
     * Get a String representation of this tower
     * @return a String reprensentation of this tower
     */
    public String toString(){
        return "T";
    }

    /**
     * Get the visual symbol of this tower for the grid
     * 
     * @return the symbol representing the tower
     */
    public String getSymbol() {
        return "🗼 ";
    }

    

}