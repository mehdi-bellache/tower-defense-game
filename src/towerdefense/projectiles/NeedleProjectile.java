package towerdefense.projectiles;


/**
 * Generates a needle-type projectile, hits only one balloon, has no particular effect
 */
public class NeedleProjectile extends Projectile {

    /** The default damage of this projectile */
    private static final int DEFAULT_DAMAGE = 1;

    /**
     * constructor for the NeedleProjectile class
     */
    public NeedleProjectile(){
        super(DEFAULT_DAMAGE);
    }
    

}
