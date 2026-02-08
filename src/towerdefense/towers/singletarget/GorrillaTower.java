package towerdefense.towers.singletarget ;


import towerdefense.balloons.* ;
// import towerdefense.projectiles.*;
import towerdefense.strategy.*;
import towerdefense.towers.*;
import towerdefense.util.*; 


/**
 * class for GorrillaTower that extends from Tower
 * 
 * @see Tower
 */
public class GorrillaTower extends Tower{

    /** dart the projectile of GorrillaTower object that represent the weapon to shoot the balloons */
    // private Dart dart ; 

    /*** building a GorrillaTower object with cost, range, cadence, position and strategy
     * 
     * @param position the position of GorrillaTower object
     * @param strategy the strategy that is used to select the balloons to shoot
     */
    public GorrillaTower(Position position, Strategy strategy){
        super(1200, 200, 300, position, strategy);
        // this.dart = new Dart(); 
    }

    /**
     * return the projectile of GorrillaTower 
     * 
     * @return dart the projectile of GorrillaTower
     */
    // public Dart getDart(){
    //     return this.dart ;
    // }

    @Override 
    public void shoot(Balloon target, int currentTick){};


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