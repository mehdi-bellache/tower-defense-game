package towerdefense.towers.singletarget ;


import towerdefense.balloons.* ;
// import towerdefense.projectiles.*;
import towerdefense.strategy.*;
import towerdefense.towers.*;
import towerdefense.util.*; 


/**
 * class for MonkeyDartTower that extends from Tower
 * 
 * @see Tower
 */
public class MonkeyDartTower extends Tower{

    /** dart the projectile of MonkeyDartTower object that represent the weapon to shoot the balloons */
    // private Dart dart ; 

    /*** building a MonkeyDartTower object with cost, range, cadence and position */
    public MonkeyDartTower(Position position, Strategy strategy){
        super(200, 100, 1000, position, strategy);
        // this.dart = new Dart(); 
    }

    /**
     * return the projectile of MonkeyDartTower 
     * 
     * @return dart the projectile of MonkeyDartTower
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