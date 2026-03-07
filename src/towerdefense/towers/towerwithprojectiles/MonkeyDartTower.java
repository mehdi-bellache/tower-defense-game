<<<<<<<< HEAD:src/towerdefense/towers/withprojectile/MonkeyDartTower.java
package towerdefense.towers.withprojectile;
========
package towerdefense.towers.towerwithprojectiles;
>>>>>>>> dev:src/towerdefense/towers/towerwithprojectiles/MonkeyDartTower.java

import towerdefense.projectiles.DartProjectile;
import towerdefense.strategy.Strategy;
import towerdefense.towers.Tower;
import towerdefense.util.Position;

/**
 * class for MonkeyDartTower that extends from ProjectileTower
 * 
 * @see ProjectileTower
 */
public class MonkeyDartTower extends ProjectileTower {

    /***
     * building a MonkeyDartTower object with cost, range, cadence, position and strategy
     * 
     * @param position the position of MonkeyDartTower object
     * @param strategy the strategy that is used to select the balloons to shoot
     */
    public MonkeyDartTower(Position position, Strategy strategy) {
        super(200, 100, 5, position, strategy, new DartProjectile());
    }

     /**
     * @see Tower#getSymbol()
     */
    @Override
    public String getSymbol() {
        return "🐒";
    }

}