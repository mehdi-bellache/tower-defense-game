<<<<<<<< HEAD:src/towerdefense/towers/witheffect/FreezeTower.java
package towerdefense.towers.witheffect;
========
package towerdefense.towers.towerwitheffect;
>>>>>>>> dev:src/towerdefense/towers/towerwitheffect/FreezeTower.java

import towerdefense.strategy.Strategy;
import towerdefense.towers.Tower;
import towerdefense.util.*;

/**
 * class for FreezeTower that extends from EffectTower
 * 
 * @see EffectTower
 */
public class FreezeTower extends EffectTower {

    /***
     * building a FreezeTower object with cost, range, cadence, position and
     * strategy
     * 
     * @param position the position of FreezeTower object
     * @param strategy the strategy that is used to select the balloons to shoot
     */
    public FreezeTower(Position position, Strategy strategy) {
        super(400, 100, 12, position, strategy, Effect.FREEZE);
    }

    /**
     * @see Tower#getSymbol()
     */
    @Override
    public String getSymbol() {
        return "🧊";
    }

}