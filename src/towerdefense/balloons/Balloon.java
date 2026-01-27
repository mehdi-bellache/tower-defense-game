package towerdefense.balloons ;

import java.util.List;
import towerdefense.cell.Cell;
import towerdefense.util.Effect;

/**
 * Abstract class representing a balloon in the Tower Defense game.
 * A balloon follows a predefined trajectory and moves according to its speed
 * at each game tick.
 */
public abstract class Balloon{
    /** The trajectory followed by the balloon */
    protected List<Cell> trajectory;

    /** Index of the current cell in the trajectory */
    protected int currentIndex;

    /** Balloon movement speed (cells per game tick) */
    protected double speed;

    /** Current life points of the balloon */
    protected int life;
    /** Accumulated waiting time used to manage movement */
    protected double currentWaitingTime;
    /** effect on the ballon au debut at first None because it's not hit */
    protected Effect effect = Effect.NONE;
    /** Wating time for a ballon */
    protected final int WAITINGTIME = 1;
    /** Remaning duration of the currenteffect */
    protected int effectDuration = 0;
    /**
     * Creates a balloon following a given trajectory.
     *
     * @param trajectory the path the balloon must follow
     */
    public  Balloon(List<Cell> trajectory){
        this.trajectory = trajectory;
        this.currentIndex= 0;
        this.currentWaitingTime=0;
        this.speed= this.getSpeed();
        this.life= this.getInitialLife();
        
    }
    /** << GETTERS>> */

    /**
     * Returns the current cell of the balloon.
     *
     * @return the cell where the balloon is currently located
     */
    public Cell getCurrentCell() {
        return this.trajectory.get(currentIndex);
    }

    /**
     * Returns the current life of the balloon.
     *
     * @return the life points
     */
    public int getLife() {
        return this.life;
    }

    /**
     * Returns the speed of the balloon.
     *
     * @return the speed in cells per tick
     */
    public double getSpeed() {
        return this.speed;
    }
    /**
     * gets the effect being applied on the ballon
     * @return effect 
     */
    public Effect getEffect(){
        return this.effect;
    }

    /**
     * Checks whether the balloon is dead.
     *
     * @return true if life is less than or equal to zero
     */
    public boolean isDead() {
        return life <= 0;
    }

    /**
     * Checks whether the balloon has reached the end of its trajectory.
     *
     * @return true if the balloon is at the last cell of the path
     */
    public boolean isFinishedPath() {
        return currentIndex >= trajectory.size() - 1;
    }


    /** << OUTILS  */


    /**
     * applies the effect on the ballons
     * @param effect the effect we want to apply
     */

    protected void applyEffect(Effect effect){
        this.effect = effect;
        this.effectDuration = effect.getDuration();
    }

    /** << METHODS */
    
    /**
     * method that updates the cell for ballons, so it move the ballons from one cell to another
     */

    protected void update(){
        if (this.isDead() || this.isFinishedPath()) return;
        if (this.effectDuration > 0){
            this.effectDuration = this.effectDuration - 1;
        } else if (this.effectDuration == 0){
            this.effect = Effect.NONE;
        }
        
        // fraction de la case ou le ballons arrive donc 0.5 pour la motie de la case
        double distanceToCover = 0;

        if (this.effect == Effect.FREEZE) {
            distanceToCover = 0; 
        } else if (this.effect == Effect.SLOWED) {
            distanceToCover = this.getSpeed() * this.effect.getSpeedEffect() ; 
        } else {
            distanceToCover = this.getSpeed(); 
        }

        this.currentWaitingTime += distanceToCover;

        if (this.currentWaitingTime >= WAITINGTIME) {
            this.currentIndex++;
            this.currentWaitingTime = 0; 
        }
    }
        
    

    /**
     * Returns the initial life of the balloon.
     * Implemented by subclasses.
     *
     * @return the initial life value
     */
    protected abstract int getInitialLife();


  
}