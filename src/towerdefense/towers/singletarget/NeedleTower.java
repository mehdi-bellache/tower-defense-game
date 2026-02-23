package towerdefense.towers.singletarget;

import towerdefense.projectiles.NeedleProjectile;
import towerdefense.strategy.Strategy;
import towerdefense.towers.Tower;
import towerdefense.util.Position;

/**
 * class for NeedleTower that extends from SingleTargetTower
 * 
 * @see SingleTargetTower
 */
public class NeedleTower extends SingleTargetTower {

    /**
     * building a NeedleTower object with cost, range, cadence and position
     * 
     * @param position the position of NeedleTower object
     * @param strategy the strategy that is used to select the balloons to shoot
     * 
     */
    public NeedleTower(Position position, Strategy strategy) {
        super(350, 80, 1200, position, strategy, new NeedleProjectile());
    }

    /**
     * @see Tower#getSymbol()
     */
    @Override
    public String getSymbol() {
        return "🪡";
    }

}