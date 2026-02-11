package towerdefense.projectiles;
import java.util.List;

import towerdefense.balloons.Balloon;
import towerdefense.towers.*;
public  abstract class Projectile {
    /** damage of the projectile */
    protected double damage;
    /** Tower of the projectile */
    protected Tower tower;
    /** boolean to inform us if the projectile is active */
    protected boolean active;
    /**
     * constructor of abstract Class Projectilee
     * @param damage damage of the projectile
     * @param tower the tower that host the projectile  
     */
    public Projectile (double damage,Tower tower){
        this.damage = damage;
        this.tower = tower;
        this.active = false;
    }

    // ### GETTERS ###


    /**
     * returns the positions of projectile
     * @return the position
     */

    public Tower getTower(){
        return this.tower;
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
     * activates the projectile
     */

    public void activate(){
        this.active = true;
    }

    /**
     * applies the damage on the target
     */

    public void applyDamage(){
        List<Balloon> balloons = this.tower.getTargets();
        for (Balloon balloon : balloons){
            balloon.shoot(this.damage);
        } 
    }
    
    /**
     * increase the damage of the projectile
     */

    public void increaseDamage(double increase){
        this.damage += (this.damage * increase);
    }
    
    
}
