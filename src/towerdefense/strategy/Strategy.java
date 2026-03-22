package towerdefense.strategy;

import java.util.List;

import towerdefense.balloons.Balloon;
import towerdefense.towers.Tower ;

/**
 * Strategy used by a tower to select a target balloon.
 */
public interface Strategy {


    /**
     * set a new tower for the Strategy object.
     * 
     * @param tower the new tower for the Strategy object.
     */
    public void setTower(Tower tower);

    /**
     * Selects a balloon among all active balloons.
     * 
     * @return the selected balloon or null if none available
     */
    List<Balloon> selectTarget();

    /**
     * Get the balloon that's closest to the exit of its path
     * @return the balloon that's closest to the exit of its path
     */
    Balloon getFurtherBalloon();
}
