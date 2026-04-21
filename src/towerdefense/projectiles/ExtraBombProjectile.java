package towerdefense.projectiles;

/**
 * This class generates extra bombs; by definition, the projectile will hit
 * multiple targets in an area. The extra bomb is a more powerful version of the
 * bomb.
 */
public class ExtraBombProjectile extends Projectile {

    /** Default damage constant for balloons in this area */
    private static final int DEFAULT_DAMAGE = 2;

    /**
     * constructor for the ExtraBombProjectile class
     */
    public ExtraBombProjectile() {
        super(DEFAULT_DAMAGE);
    }

    @Override
    public String toString() {
        return this.getClass().getName();
    }

}
