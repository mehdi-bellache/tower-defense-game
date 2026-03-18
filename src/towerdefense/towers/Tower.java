package towerdefense.towers;

import java.util.ArrayList;
import java.util.List;

import towerdefense.balloons.Balloon;
import towerdefense.boards.Board;
import towerdefense.cell.Cell;
import towerdefense.strategy.Strategy;
import towerdefense.towers.evolutions.statmodifier.StatModifier;
import towerdefense.util.Position;



/**
 * Represent a tower in the Bloons Tower Defense game
 */
public abstract class Tower {

    /** Cost of the tower */
    protected int cost;
    /** Attack range of the tower without any upgrades */
    protected int baseRange;
    /** Damage from a tower attack without any upgrades */
    protected int baseDamage;
    /** Number of ticks between two shots */
    protected int cadence;
    /** Last tick when the tower fired */
    protected int lastShootTime;
    /** Position of the tower on the board */
    protected Position position;
    /** Strategy used to select a target */
    protected Strategy strategy;
    /** The upgrades the tower currently has */
    protected List<StatModifier> activeUpgrades;
    /** A list of upgrades this tower is allowed to buy */
    protected List<StatModifier> allowedUpgrades;
    

    /**
     * Create a new tower
     * 
     * @param cost     the cost the player will have to spend to place this tower
     * @param baseRange    the tower's attack range
     * @param cadence  the tower's rate of fire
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
        this.activeUpgrades = new ArrayList<>();
        this.allowedUpgrades = new ArrayList<>();
    }

    /// <<< GETTERS & SETTERS >>> //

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
        double finalCadence = this.cadence;
        for (StatModifier mod : activeUpgrades) {
        if (mod.getStatName().equalsIgnoreCase("cadence")) {
            if (mod.isMultiplier()) {
                finalCadence *= mod.getValue();
            } else {
                finalCadence -= mod.getValue();
            }
        }
    }
        return Math.max(1, (int) Math.round(finalCadence));
    }

    /**
     * get the range of the tower
     * 
     * @return the range of the tower
     */
    public int getRange() {
        double totalRange = this.baseRange;
        for (StatModifier mod : activeUpgrades) {
        if (mod.getStatName().equalsIgnoreCase("range")) {
            if (mod.isMultiplier()) {
                totalRange *= mod.getValue();
            } else {
                totalRange += mod.getValue();
            }
        }
    }
        return (int)totalRange;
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
     * 
     * @return the base damage of the tower
     */
    public int getDamage() {
        double totalDamage = this.baseDamage;
        for (StatModifier mod : activeUpgrades) {
        if (mod.getStatName().equalsIgnoreCase("damage")) {
            if (mod.isMultiplier()) {
                totalDamage *= mod.getValue();
            } else {
                totalDamage += mod.getValue();
            }
        }
    }
        return (int) Math.round(totalDamage);
    }

    /**
     * Updates the timestamp of the last shot fired by this tower.
     * @param lastShootTime the tick at which the last shot occurred
     */
    public void setLastShootTime(int lastShootTime) {
        this.lastShootTime = lastShootTime;
    }

    /**
     * Sets the targeting strategy of the tower
     * 
     * @param strategy the strategy to assign to this tower
     */
    public void setStrategy(Strategy strategy) {
        this.strategy = strategy;
    }

    /// <<< TOOLS >>> //


    /**
     * Add this tower to the active towers list of the board given as a parameter
     * @param board the board in which this tower will be added to the active towers
     */
    public void addToBoard(Board board) {
        board.getAllActiveTowers().add(this);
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
     * Returns the list of all board cells that are within the tower's attack range. up/left/right/down/even diagonals
     * Usage of the method in Board getAjdacentCells
     * @param board board the game board
     * @return the list of reachable cells
     */

    public List<Cell> getCellsInRange(Board board) {
        int cellRange = this.getRange() / 50;
        Cell myCell = board.getCell(this.position);
        return board.getAdjacentCells(myCell, cellRange, true);
    }
    /**
     * Checks whether a balloon is inside the tower range.
     *
     * @param balloon balloon to test
     * @param board the board that contains balloon
     * @return <code>true</code> if balloon is in range, <code>false</code>
     *         otherwise.
     */
    protected boolean isInRange(Balloon balloon,Board board) {

       List<Cell> reachableCells = this.getCellsInRange(board);
       Cell balloonCell = board.getCell(balloon.getPosition());
       return reachableCells.contains(balloonCell);
    }

    /**
     * Checks whether the tower can shoot at the current tick.
     * 
     * @param currentTick current game tick
     * @return true if enough time passed since last shot
     */
    public boolean canShoot(int currentTick) {
        return (currentTick - lastShootTime) >= getCadence();
    }

    // << Upgrade Managment >> //

    /**
     * Returns the amount of money earned when selling the tower.
     *
     * @return half of the original cost
     */
    public int sell() {
        return this.cost / 2;
    }

    /**
     * Adds the upgrade from the active list.
     * 
     * @param upgrade The modifier to add to the tower
     * 
     */
    public void addUpgrade(StatModifier upgrade) {
        this.activeUpgrades.add(upgrade);
    }

    /**
     * Remove the upgrade from the active list.
     * 
     * @param upgrade The modifier to add to the tower
     */
    public void removeUpgrade(StatModifier upgrade) {
        if (!this.activeUpgrades.contains(upgrade)) {
            System.out.println(upgrade + " doesn't exits on this tower");
        }
        this.activeUpgrades.remove(upgrade);
    }

    /**
     * Checks if the tower already has a specific upgrade.
     * 
     * @param upgrade The modifier to add to the tower
     * @return the actives upgrade for the tower
     */
    public boolean hasUpgrade(StatModifier upgrade) {
        return this.activeUpgrades.contains(upgrade);
    }
    /**
     * Checks if the tower is allowed to have this upgrade and doesn't already own
     * it
     * 
     * @param upgrade The modifier to add to the tower
     * @return true if the upgrade can be applied, false otherwise
     */
    public boolean canAcceptUpgrade(StatModifier upgrade) {
        return this.allowedUpgrades.contains(upgrade) && (!(this.hasUpgrade(upgrade)));

    }
    /**
     * Adds an upgrade to the list of available evolutions for this tower.
     * @param upgrade the modifier to be made available for purchase
     */
    public void addAllowedUpgrade(StatModifier upgrade) {
        if (upgrade != null && !this.allowedUpgrades.contains(upgrade)) {
            this.allowedUpgrades.add(upgrade);
        }
    }


    // <<< abstract >> //

    /**
     * Makes the tower act, fires an arrow, a bomb, triggers an effect, etc
     * @param  tick the time 
     */
    public abstract void act(int tick);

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
     * 
     * @return a String reprensentation of this tower
     */
    public String toString() {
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