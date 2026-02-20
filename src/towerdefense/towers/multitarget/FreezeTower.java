package towerdefense.towers.multitarget;

import java.util.List;

import towerdefense.balloons.Balloon;
import towerdefense.strategy.Strategy;
import towerdefense.util.Effect;
import towerdefense.util.Position;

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
        super(400, 100, 1500, position, strategy, Effect.FREEZE);
    }

    @Override
    public void applyEffect(List<Balloon> balloons) {
        for (Balloon balloon : balloons) {
            balloon.applyEffect(this.getEffect());
        }

    }

}