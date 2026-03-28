package towerdefense.towers.towerwithprojectiles;

import towerdefense.projectiles.Projectile;
import towerdefense.towers.Tower;

public interface ProjectileTower {
    
    /**
     * return the projectile of ProjectileTower
     * 
     * @return projectile the projectile of ProjectileTower
     */
    public Projectile getProjectile();

    /**
     * applies the damage on the target
     */
    public void applyDamage();

    /**
     * Apply damage to balloons if the tower can shoot
     * 
     * @see Tower#act
     */
    public void act(int currentTick);

}
