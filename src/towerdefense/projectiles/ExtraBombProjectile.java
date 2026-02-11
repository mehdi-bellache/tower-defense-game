package towerdefense.projectiles;

import towerdefense.towers.Tower;
public class ExtraBombProjectile extends Projectile {
    private static final int DEFAULT_DAMAGE = 2;

    /**
     * constructor for the arrowProjectile class
     * @param damage the damage of the projectile
     * @param tower the position of the projectile
     */
    public ExtraBombProjectile(Tower tower){
        super(DEFAULT_DAMAGE,tower);
    }
    

}
