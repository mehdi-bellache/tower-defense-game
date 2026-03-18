package towerdefense.towers.towerwitheffect;


import java.util.List;

import towerdefense.balloons.Balloon;
import towerdefense.strategy.Strategy;
import towerdefense.towers.Tower;
import towerdefense.util.Effect;
import towerdefense.util.Position;

/**
 * class for EffectTower that extends from Tower
 * 
 * @see Tower
 */
public abstract class EffectTower extends Tower {

    // peut etre effect on le fait comme final pourquoi pas

    /** EFFECT the effect of tower on balloons */
    private final Effect EFFECT;

    /***
     * building a EffectTower object with cost, range, cadence, position, strategy
     * and effect
     * 
     * @param cost     the cost of EffectTower object
     * @param range    the range of EffectTower object
     * @param cadence  the cande of EffectTower object
     * @param position the position of EffectTower object
     * @param strategy the strategy that is used to select the balloons to shoot
     * @param effect   the effect that is used on balloons like freezing them of
     *                 slowing them
     */
    public EffectTower(int cost, int range, int cadence, Position position, Strategy strategy, Effect effect) {
        super(cost, range, cadence, position, strategy);
        this.EFFECT = effect;
    }

    /**
     * return effect the effect of EffectTower on Balloons
     * 
     * @return effect the effect of EffectTower on Balloons
     */
    public Effect getEffect() {
        return this.EFFECT;
    }

    /**
     * Apply effect to a list of balloons
     */
    protected void applyEffect() {
        List<Balloon> balloons = this.getTargets();
        double damageToDeal = (double) this.getDamage();
        for (Balloon balloon : balloons) {
            balloon.applyEffect(this.getEffect());
            if (damageToDeal > 0) {
                balloon.shoot(damageToDeal);
            }
        }
    }

    /**
     * Apply damage to balloons if the tower can shoot
     * 
     * @see Tower#act
     */
    @Override
    public void act(int currentTick) {
        if (this.canShoot(currentTick)) {
            this.setLastShootTime(currentTick);
            this.applyEffect();
        }
    }

}