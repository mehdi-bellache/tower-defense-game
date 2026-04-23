package towerdefense.projectiles;

import towerdefense.game.GameConstants;

/**
 * This class generates extra bombs; by definition, the projectile will hit
 * multiple targets in an area. The extra bomb is a more powerful version of the
 * bomb.
 */
public class ExtraBombProjectile extends BombProjectile {

    /** Default damage constant for balloons in this area */
    private static final int DEFAULT_DAMAGE_ZONE = GameConstants.EXTRA_BOMB_DAMAGE_ZONE;
    /** Default damage constant for balloons in this area */
    private static final int DEFAULT_DAMAGE = GameConstants.EXTRA_BOMB_DAMAGE;

    /**
     * constructor for the ExtraBombProjectile class
     */
    public ExtraBombProjectile() {
        super();
        this.damage = DEFAULT_DAMAGE;
        this.damageZone = DEFAULT_DAMAGE_ZONE;
    }

    @Override
    public String toString() {
        return this.getClass().getName();
    }

}
