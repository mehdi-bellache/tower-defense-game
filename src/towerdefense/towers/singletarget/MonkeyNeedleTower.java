package towerdefense.towers.singletarget ;


import towerdefense.balloons.* ;
import towerdefense.towers.* ; 
//import towerdefense.projectiles.* ;
//import towerdefense.strategy.*;
import towerdefense.util.*; 


/**
 * class for MonkeyNeedleTower that extends from Tower
 * 
 * @see Tower
 */
public class MonkeyNeedleTower extends Tower{

    /** dart the projectile of MonkeyNeedleTower object that represent the weapon to shoot the balloons */
    // private Dart dart ; 

    /** strategy of MonkeyNeedleTower of selecting balloons */
    // private Strategy strategy ; 

    /*** building a MonkeyNeedleTower object with cost, range, cadence and position */
    public MonkeyNeedleTower(Position position){
        super(350, 80, 1200, position);
        // this.dart = new Dart(); 
        // this.strategy = new Strategy() ;
    }

    /**
     * return the projectile of MonkeyNeedleTower 
     * 
     * @return dart the projectile of MonkeyNeedleTower
     */
    // public Dart getDart(){
    //     return this.dart ;
    // }


    /**
     * return the strategy of MonkeyNeedleTower
     * 
     * @return strategy the strategy of MonkeyNeedleTower object
     */
    // public Strategy getStrategy(){
    //     return this.strategy ;
    // }

    /**
     * change the strategy of selecting balloons before shooting them
     * 
     * @param strategy the new strategy
     */
    // public void setStrategy(Strategy strategy){
    //     return this.strategy = strategy ;
    // }

    @Override 
    public void shoot(Balloon target){};
    
}