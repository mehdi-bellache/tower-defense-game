package towerdefense.towers.singletarget ;


import towerdefense.balloons.* ;
import towerdefense.strategy.Strategy;
// import towerdefense.projectiles.*;
// import towerdefense.strategy.*;
import towerdefense.towers.*;
import towerdefense.util.*; 


/**
 * class for SniperMonkeyTower that extends from Tower
 * 
 * @see Tower
 */
public class SniperMonkeyTower extends Tower{

    /** dart the projectile of SniperMonkeyTower object that represent the weapon to shoot the balloons */
    // private Dart dart ; 

    /** strategy of SniperMonkeyTower of selecting balloons */
    // private Strategy strategy ; 

    /*** building a SniperMonkeyTower object with cost, range, cadence and position */
    public SniperMonkeyTower(Position position){
        super(200, 100, 1000, position);
        // this.dart = new Dart(); 
        // this.strategy = new Strategy() ;
    }

    /**
     * return the projectile of SniperMonkeyTower 
     * 
     * @return dart the projectile of SniperMonkeyTower
     */
    // public Dart getDart(){
    //     return this.dart ;
    // }


    /**
     * return the strategy of SniperMonkeyTower
     * 
     * @return strategy the strategy of SniperMonkeyTower object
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