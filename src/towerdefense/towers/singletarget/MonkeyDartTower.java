package towerdefense.towers.singletarget;

import towerdefense.projectiles.DartProjectile;
import towerdefense.strategy.Strategy;
import towerdefense.towers.Tower;
import towerdefense.util.Position;

/**
 * class for MonkeyDartTower that extends from SingleTargetTower
 * 
 * @see SingleTargetTower
 */
public class MonkeyDartTower extends SingleTargetTower {

    /***
     * building a MonkeyDartTower object with cost, range, cadence, position and
     * strategy
     * 
     * @param position the position of MonkeyDartTower object
     * @param strategy the strategy that is used to select the balloons to shoot
     */
    public MonkeyDartTower(Position position, Strategy strategy) {
        super(200, 100, 1000, position, strategy, new DartProjectile());
    }

     /**
     * @see Tower#getSymbol()
     */
    @Override
    public String getSymbol() {
        return "🐒";
    }

}