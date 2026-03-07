<<<<<<<< HEAD:src/towerdefense/towers/withprojectile/NeedleTower.java
package towerdefense.towers.withprojectile;
========
package towerdefense.towers.towerwithprojectiles;
>>>>>>>> dev:src/towerdefense/towers/towerwithprojectiles/NeedleTower.java

import towerdefense.projectiles.NeedleProjectile;
import towerdefense.strategy.Strategy;
import towerdefense.towers.Tower;
import towerdefense.util.Position;

/**
 * class for NeedleTower that extends from ProjectileTower
 * 
 * @see ProjectileTower
 */
public class NeedleTower extends ProjectileTower {

    /**
     * building a NeedleTower object with cost, range, cadence, position and strategy
     * 
     * @param position the position of NeedleTower object
     * @param strategy the strategy that is used to select the balloons to shoot
     * 
     */
    public NeedleTower(Position position, Strategy strategy) {
        super(350, 80, 7, position, strategy, new NeedleProjectile());
    }

    /**
     * @see Tower#getSymbol()
     */
    @Override
    public String getSymbol() {
        return "🪡";
    }

}