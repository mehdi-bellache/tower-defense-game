package towerdefense.projectiles;

import towerdefense.towers.*;
public class SharpDartProjectile extends Projectile {
    private static final int DEFAULT_DAMAGE = 2;

    /**
     * constructor for the arrowProjectile class
     * @param damage the damage of the projectile
     * @param tower the tower that uses the projectile
     */
    public SharpDartProjectile( Tower tower){
        super(DEFAULT_DAMAGE, tower);
    }
    
    
}
