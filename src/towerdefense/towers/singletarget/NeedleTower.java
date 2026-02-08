package towerdefense.towers.singletarget ;


import towerdefense.balloons.* ;
import towerdefense.towers.* ; 
// import towerdefense.projectiles.* ;
import towerdefense.strategy.*;
import towerdefense.util.*; 


/**
 * class for NeedleTower that extends from Tower
 * 
 * @see Tower
 */
public class NeedleTower extends Tower{

    /** dart the projectile of NeedleTower object that represent the weapon to shoot the balloons */
    // private Dart dart ; 


    /*** building a NeedleTower object with cost, range, cadence and position */
    public NeedleTower(Position position, Strategy strategy){
        super(350, 80, 1200, position, strategy);
        // this.dart = new Dart(); 
    }

    /**
     * return the projectile of NeedleTower 
     * 
     * @return dart the projectile of NeedleTower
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