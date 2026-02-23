package towerdefense.towers.singletarget;

import towerdefense.projectiles.VerySharpDartProjectile;
import towerdefense.strategy.Strategy;
import towerdefense.util.Position;

/**
 * class for SniperMonkeyTower that extends from SingleTargetTower
 * 
 * @see SingleTargetTower
 */
public class SniperMonkeyTower extends SingleTargetTower {

    /**
     * building a SniperMonkeyTower object with cost, range, cadence and position
     * 
     * @param position the position of SniperMonkeyTower object
     * @param strategy the strategy that is used to select the balloons to shoot
     */
    public SniperMonkeyTower(Position position, Strategy strategy) {
        super(500, -1, 2000, position, strategy, new VerySharpDartProjectile());
    }

    /**
     * @see Tower#getSymbol()
     */
    @Override
    public String getSymbol() {
        return "🎯";
    }

}