package towerdefense.towers.towerwithprojectiles;

import java.util.List;

import towerdefense.balloons.Balloon;
import towerdefense.projectiles.Projectile;
import towerdefense.towers.Tower;

/**
 * class for ProjectileTower that extends from Tower
 * 
 * @see Tower
 */
public class ProjectileTowerLogic {

    /**  A projectile that represent the weapon to shoot the balloons */
    private Projectile projectile;

    /***
     * Building a ProjectileTower object with the projectile that is used by the tower
     *
     * @param projectile the projectile that is used to shoot balloons with
     */
    public ProjectileTowerLogic(Projectile projectile) {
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
     * get the base damage of the tower
     * 
     * @return the base damage of the tower
     */
    public double getDamage() {
        return this.projectile.getDamage();
    }

    /**
     * applies the damage on the target
     */
    protected void applyDamage(List<Balloon> targets) {
        for (Balloon balloon : targets) {
            balloon.shoot(this.getDamage());
        }
    }

    /**
     * Apply damage to balloons if the tower can shoot
     * 
     * @see Tower#act
     */
    public void act(List<Balloon> targets, boolean canShoot,int damage) {
        if (canShoot && (!targets.isEmpty())) {            
            applyDamage(targets);
        }
    }

    // /**              REMOVE ?
    //  * shoot on target
    //  * 
    //  * @param target the balloon to shoot on
    //  */
    // protected void shoot(Balloon target) {
    //     this.projectile.hit(target);
    // }

}