package towerdefense.projectiles;

import towerdefense.towers.Tower;
public class VerySharpDartProjectile extends Projectile {
    private static final int DEFAULT_DAMAGE = 4;

    /**
     * constructor for the arrowProjectile class
     * @param damage the damage of the projectile
     * @param tower the position of the projectile
     */
    public VerySharpDartProjectile(Tower tower){
        super(DEFAULT_DAMAGE,tower);
    }
    

}
