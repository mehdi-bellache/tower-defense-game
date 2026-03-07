<<<<<<<< HEAD:src/towerdefense/towers/withprojectile/BombTower.java
package towerdefense.towers.withprojectile;
========
package towerdefense.towers.towerwithprojectiles;
>>>>>>>> dev:src/towerdefense/towers/towerwithprojectiles/BombTower.java

import towerdefense.projectiles.BombProjectile;
import towerdefense.strategy.Strategy;
import towerdefense.towers.Tower;
import towerdefense.util.Position;

/**
 * class for BombeTower that extends from ProjectileTower
 * 
 * @see ProjectileTower
 */
public class BombTower extends ProjectileTower {

    /**
     * building a BombeTower object with cost, range, cadence, position and strategy
     * 
     * @param position the position of BombeTower object
     * @param strategy the strategy that is used to select the balloons to shoot
     */
    public BombTower(Position position, Strategy strategy) {
        super(600, 150, 16, position, strategy, new BombProjectile());
    }

    /**
     * @see Tower#getSymbol()
     */
    @Override
    public String getSymbol() {
        return "💣";
    }

}