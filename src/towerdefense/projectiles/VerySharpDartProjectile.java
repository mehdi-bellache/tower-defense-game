package towerdefense.projectiles;

/**
 * Generates a "very sharp dart"-type projectile, hits only one balloon, has no particular effect
 * This is an improved version of dart-type projectiles (UPGRADE LVL2)
 */
public class VerySharpDartProjectile extends Projectile {

    /** The default damage of this projectile */
    private static final int DEFAULT_DAMAGE = 4;

    /**
     * constructor for the VerySharpDartProjectile class
     */
    public VerySharpDartProjectile(){
        super(DEFAULT_DAMAGE);
    }
    

}
