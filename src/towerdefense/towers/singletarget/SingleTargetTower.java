package towerdefense.towers.singletarget;

import java.util.List;

import towerdefense.balloons.Balloon;
import towerdefense.projectiles.Projectile;
import towerdefense.strategy.Strategy;
import towerdefense.towers.Tower;
import towerdefense.util.Position;

/**
 * class for SingleTargetTower that extends from Tower
 * 
 * @see Tower
 */
public abstract class SingleTargetTower extends Tower {

    /** projectile A projectile that represent the weapon to shoot the balloons */
    private Projectile projectile;

    /***
     * building a SingleTargetTower object with cost, range, cadence, position and
     * strategy
     * 
     * @param cost       the cost of SingleTargetTower object
     * @param range      the range of SingleTargetTower object
     * @param cadence    the cande of SingleTargetTower object
     * @param position   the position of SingleTargetTower object
     * @param strategy   the strategy that is used to select the balloons to shoot
     * @param projectile the projectile that is used to shoot balloons with
     */
    public SingleTargetTower(int cost, int range, int cadence, Position position, Strategy strategy,
            Projectile projectile) {
        super(cost, range, cadence, position, strategy);
        this.projectile = projectile;
    }

    /**
     * return the projectile of SingleTargetTower
     * 
     * @return projectile the projectile of SingleTargetTower
     */
    public Projectile getProjectile() {
        return this.projectile;
    }

    /**
     * applies the damage on the target
     */
    protected void applyDamage() {
        List<Balloon> balloons = this.getTargets();
        for (Balloon balloon : balloons) {
            balloon.shoot(this.projectile.getDamage());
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
            this.applyDamage();
        }
    }

    /**
     * shoot on target
     * 
     * @param target the balloon to shoot on
     */
    public void shoot(Balloon target) {
        this.projectile.hit(target);
    }

}