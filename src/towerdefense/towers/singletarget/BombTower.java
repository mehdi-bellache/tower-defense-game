package towerdefense.towers.singletarget;

import towerdefense.projectiles.BombProjectile;
import towerdefense.strategy.Strategy;
import towerdefense.towers.Tower;
import towerdefense.util.Position;

/**
 * class for BombeTower that extends from SingleTargetTower
 * 
 * @see SingleTargetTower
 */
public class BombTower extends SingleTargetTower {

    /**
     * building a BombeTower object with cost, range, cadence, position and strategy
     * 
     * @param position the position of BombeTower object
     * @param strategy the strategy that is used to select the balloons to shoot
     */
    public BombTower(Position position, Strategy strategy) {
        super(600, 150, 1800, position, strategy, new BombProjectile());
    }

    /**
     * @see Tower#getSymbol()
     */
    @Override
    public String getSymbol() {
        return "💣";
    }

}