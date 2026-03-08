package towerdefense.towers.towerwithprojectiles;

import towerdefense.projectiles.VerySharpDartProjectile;
import towerdefense.strategy.Strategy;
import towerdefense.towers.Tower ;
import towerdefense.util.Position;

/**
 * class for SniperMonkeyTower that extends from ProjectileTower
 * 
 * @see ProjectileTower
 */
public class SniperMonkeyTower extends ProjectileTower {

    /**
     * building a SniperMonkeyTower object with cost, range, cadence, position and strategy
     * 
     * @param position the position of SniperMonkeyTower object
     * @param strategy the strategy that is used to select the balloons to shoot
     */
    public SniperMonkeyTower(Position position, Strategy strategy) {
        super(500, -1, 10, position, strategy, new VerySharpDartProjectile());
    }

    /**
     * @see Tower#getSymbol()
     */
    @Override
    public String getSymbol() {
        return "🎯";
    }

}