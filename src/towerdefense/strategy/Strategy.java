package towerdefense.strategy;


import java.util.List;
import towerdefense.boards.*;
import towerdefense.balloons.Balloon;


/**
 * Strategy used by a tower to select a target balloon.
 */
public interface Strategy {

    /**
     * Selects a balloon among all active balloons.
     * @return the selected balloon or null if none available
     */
    List<Balloon> selectTarget();

    Balloon getFurtherBalloon();
}

