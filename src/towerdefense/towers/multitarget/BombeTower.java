package towerdefense.towers.singletarget ;


import towerdefense.balloons.* ;
import towerdefense.projectiles.*;
import towerdefense.strategy.*;
import towerdefense.towers.*;
import towerdefense.util.*; 


/**
 * class for BombeTower that extends from Tower
 * 
 * @see Tower
 */
public class BombeTower extends Tower{

    private Projectile projectile ; 


    /**
     * building a BombeTower object with cost, range, cadence, position and strategy
     * 
     * @param position the position of BombeTower object
     * @param strategy the strategy that is used to select the balloons to shoot
     */
    public BombeTower(Position position, Strategy strategy){
        super(600, 150, 1800, position, strategy);
        this.projectile = new BombProjectile() ;
    }

    /**
     * return the projectile of BombeTower 
     * 
     * @return projectile the projectile of BombeTower
     */
    public Projectile getProjectile(){
        return this.projectile ;
    }

    // @Override 
    // public void shoot(Balloon target, int currentTick){};


    // @Override 
    // public void shoot(Balloon target, int currentTick){
    //     if (this.isInRange(target) && this.canShoot(currentTick)) {
    //         if( this.projectile.getDamage() >= target.getLife()){
    //             target.setLife(0.0) ;
    //         }
    //         else{
    //             double newLife = target.getLife() - this.projectile.getDamage() ; 
    //             target.setLife(newLife) ;
    //         }
    //     }
    // }

    
}