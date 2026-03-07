package towerdefense.towers;

import java.util.List;

import towerdefense.balloons.Balloon;
import towerdefense.strategy.Strategy;
import towerdefense.util.Position;

/**
 * Represent a tower in the Bloons Tower Defense game
 */
public abstract class Tower {

    /** Cost of the tower */
    protected int cost;
    /** Attack range of the tower */
    protected int range;
    /** Number of ticks between two shots */
    protected int cadence;
    /** Last tick when the tower fired */
    protected int lastShootTime;
    /** Position of the tower on the board */
    protected Position position;
    /** Strategy used to select a target */
    protected Strategy strategy;

    /**
     * Create a new tower
     * 
     * @param cost the cost the player will have to spend to place this tower
     * @param range the tower's attack range
     * @param cadence the tower's rate of fire
     * @param position the current position of the tower
     * @param strategy the strategy used by the tower
     */
    public Tower(int cost, int range, int cadence, Position position, Strategy strategy) {
        this.cadence = cadence;
        this.cost = cost;
        this.range = range;
        this.lastShootTime = 0;
        this.position = position;
        this.strategy = strategy;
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
        return this.range;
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
     * return a bolean to see if a Tower object has an infinite range or not
     * 
     * @return <code>true </code> if the tower has an infinite range,
     *         <code>false</code> otherwise.
     */
    public boolean hasInfiniteRange() {
        return this.range == -1;
    }

    /**
     * Checks whether a balloon is inside the tower range.
     *
     * @param balloon balloon to test
     * @return <code>true</code> if balloon is in range, <code>false</code>
     *         otherwise.
     */
    protected boolean isInRange(Balloon balloon) {

        Position balloonPos = balloon.getCurrentCell().getPosition();

        int dx = this.getPosition().getX() - balloonPos.getX();
        int dy = this.getPosition().getY() - balloonPos.getY();

        double distance = Math.sqrt(dx * dx + dy * dy);

        return distance <= this.range;
    }

    // /**
    // *
    // */
    // public void applyEvolution();

    /**
     * Returns the amount of money earned when selling the tower.
     *
     * @return half of the original cost
     */
    public int sell() {
        return this.cost / 2;
    }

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
     * sets the last time the tower shot
     * 
     * @param lastShootTime the lastShootTime of Tower Object
     */
    public void setLastShootTime(int lastShootTime) {
        this.lastShootTime = lastShootTime;
    }

    /**
     * Makes the tower act, fires an arrow, a bomb, triggers an effect, depending on whether it can shoot or not
     * @param currentTick current tick of the game to calculate if the shoot is possible or not
     */
    public abstract void act(int currentTick);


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