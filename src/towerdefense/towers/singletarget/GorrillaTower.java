package towerdefense.towers.singletarget;

import towerdefense.projectiles.SharpDartProjectile;
import towerdefense.strategy.Strategy;
import towerdefense.towers.Tower;
import towerdefense.util.Position;

/**
 * class for GorrillaTower that extends from SingleTargetTower
 * 
 * @see SingleTargetTower
 */
public class GorrillaTower extends SingleTargetTower {

    /***
     * building a GorrillaTower object with cost, range, cadence, position and
     * strategy.
     * 
     * @param position the position of GorrillaTower object
     * @param strategy the strategy that is used to select the balloons to shoot
     */
    public GorrillaTower(Position position, Strategy strategy) {
        super(1200, 200, 300, position, strategy, new SharpDartProjectile());
    }

     /**
     * @see Tower#getSymbol()
     */
    @Override
    public String getSymbol() {
        return "🦍";
    }

}