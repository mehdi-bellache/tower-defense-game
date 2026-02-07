package towerdefense.strategy;


import java.util.List;
import towerdefense.balloons.Balloon;
import towerdefense.towers.Tower;

/**
 * Strategy used by a tower to select a target balloon.
 */
public interface TargetStrategy {

    /**
     * Selects a balloon among all active balloons.
     *
     * @param tower the tower using this strategy
     * @param balloons list of active balloons
     * @return the selected balloon or null if none available
     */
    Balloon selectTarget(Tower tower, List<Balloon> balloons);
}

