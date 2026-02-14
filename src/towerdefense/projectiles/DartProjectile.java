package towerdefense.projectiles;

import towerdefense.towers.Tower;


public class DartProjectile extends Projectile {


    private static final int DEFAULT_DAMAGE = 1;

    /**
     * constructor for the arrowProjectile class
     * @param damage the damage of the projectile
     */
    public DartProjectile(){
        super(DEFAULT_DAMAGE);
    }
    

}