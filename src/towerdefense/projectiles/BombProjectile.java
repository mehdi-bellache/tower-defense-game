package towerdefense.projectiles;

import towerdefense.game.GameConstants;

/**
 *  This class generates bomb-type projectiles; by definition, its purpose is to hit multiple balloons at once.
 */
public class BombProjectile extends Projectile {
    /** Default damage constant for balloons in this area */
    private static final int DEFAULT_DAMAGE_ZONE = GameConstants.BOMB_DAMAGE_ZONE;
    /** constant of the default Damage */
    private static final int DEFAULT_DAMAGE = GameConstants.BOMB_DAMAGE;
    /** damage zone by the bomb */
    protected int damageZone;

    /**
     * constructor for the BombProjectile class
     */
    public BombProjectile() {
        super(DEFAULT_DAMAGE);
        this.damageZone = DEFAULT_DAMAGE_ZONE;
    }

    /**
     * getter for the damage zone
     * 
     * @return the damage zone
     */
    public int damageZone() {
        return this.damageZone;
    }

}