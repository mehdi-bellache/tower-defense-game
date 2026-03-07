<<<<<<<< HEAD:src/towerdefense/towers/witheffect/SlowTower.java
package towerdefense.towers.witheffect;
========
package towerdefense.towers.towerwitheffect;
>>>>>>>> dev:src/towerdefense/towers/towerwitheffect/SlowTower.java

import towerdefense.strategy.Strategy;
import towerdefense.towers.Tower;
import towerdefense.util.*;

/**
 * class for SlowTower that extends from EffectTower
 * 
 * @see EffectTower
 */
public class SlowTower extends EffectTower {

    /***
     * building a SlowTower object with cost, range, cadence, position and strategy
     * 
     * @param position the position of SlowTower object
     * @param strategy the strategy that is used to select the balloons to shoot
     */
    public SlowTower(Position position, Strategy strategy) {
        super(500, 100, 15, position, strategy, Effect.SLOWED);
    }

    /**
     * @see Tower#getSymbol()
     */
    @Override
    public String getSymbol() {
        return "🐌";
    }
}