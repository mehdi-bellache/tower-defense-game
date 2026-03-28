package towerdefense.towers.towerwithprojectiles;

import java.util.List;

import towerdefense.balloons.Balloon;
import towerdefense.projectiles.Projectile;
import towerdefense.strategy.Strategy;
import towerdefense.towers.Tower;
import towerdefense.util.Position;

/**
 * class for ProjectileTower that extends from Tower
 * 
 * @see Tower
 */
public abstract class ProjectileTowerLogic extends Tower {

    /** projectile A projectile that represent the weapon to shoot the balloons */
    private Projectile projectile;

    /***
     * building a ProjectileTower object with cost, range, cadence, position and strategy
     * 
     * @param cost the cost of ProjectileTower object
     * @param range the range of ProjectileTower object
     * @param cadence the cande of ProjectileTower object
     * @param position the position of ProjectileTower object
     * @param strategy the strategy that is used to select the balloons to shoot
     * @param projectile the projectile that is used to shoot balloons with
     */
    public ProjectileTowerLogic(int cost, int range, int cadence, Position position, Strategy strategy,
            Projectile projectile) {
        super(cost, range, cadence, position, strategy);
        this.projectile = projectile;
    }

    /**
     * return the projectile of ProjectileTower
     * 
     * @return projectile the projectile of ProjectileTower
     */
    public Projectile getProjectile() {
        return this.projectile;
    }

    /**
     * applies the damage on the target
     */
    protected void applyDamage() {
        List<Balloon> balloons = this.getTargets();
        double damageToApply = (double) this.getDamage();
        for (Balloon balloon : balloons) {
            balloon.shoot(damageToApply);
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
            List<Balloon> targets = this.getTargets();
            
            if (!targets.isEmpty()) {
                Balloon prBalloon = targets.get(0);
                this.shoot(prBalloon);
                this.setLastShootTime(currentTick);
            }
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