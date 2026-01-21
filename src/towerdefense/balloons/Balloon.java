package towerdefense.balloons ;

import java.util.List;

import towerdefense.cell.Cell;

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

    /**
     * Returns the current cell of the balloon.
     *
     * @return the cell where the balloon is currently located
     */
    public Cell getCurrentCell() {
        return trajectory.get(currentIndex);
    }

    /**
     * Returns the current life of the balloon.
     *
     * @return the life points
     */
    public int getLife() {
        return life;
    }

    /**
     * Returns the speed of the balloon.
     *
     * @return the speed in cells per tick
     */
    public double getSpeed() {
        return speed;
    }

    /**
     * Returns the initial life of the balloon.
     * Implemented by subclasses.
     *
     * @return the initial life value
     */
    protected abstract int getInitialLife();


  
}