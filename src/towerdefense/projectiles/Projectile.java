package towerdefense.projectiles;
import towerdefense.balloons.Balloon;
import towerdefense.util.*;
public  abstract class Projectile {
    /** damage of the projectile */
    protected double damage;
    /** position of the projectile */
    protected Position position;
    /** the target (balloon) of the projectile */
    protected Balloon target;
    /** boolean to inform us if the projectile is active */
    protected boolean active;
    /**
     * constructor of abstract Class Projectilee
     * @param damage damage of the projectile
     * @param target the balloon the projectile is targeting
     * @param position the position of the projectile 
     */
    public Projectile (double damage, Balloon target, Position position){
        this.damage = damage;
        this.target = target;
        this.position = position;
        this.active = false;
    }

    // ### GETTERS ###

    /**
     * returns the target
     * @return target, the balloon
     */
    public Balloon getTarget(){
        return this.target;
    }

    /**
     * returns the positions of projectile
     * @return the position
     */

    public Position gePosition(){
        return this.position;
    }

    /**
     * returns the damage of the projectile
     * @return the damage the projectile gives
     */

    public double getDamage(){
        return this.damage;
    }

    // TOOLS

    /**
     * (peut etre dans tours )
     * return true if the target is hit
     * @return true if balloon is hit
     */

    //public boolean hasHitTarget(){
        //return ;
    //}

    /**
     * applies the damage on the target
     */

    public void applyDamage(){
        if (this.active){
            this.target.shoot(damage);
        }
        
    }
    /**
     * (A quoi sert applyEffect ?))
     * abstract method to apply the effect on the target
     */
    protected abstract void applyEffect();


    
}
