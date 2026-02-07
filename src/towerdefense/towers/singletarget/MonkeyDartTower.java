package towerdefense.towers.singletarget ;


import towerdefense.balloons.* ;
// import towerdefense.projectiles.*;
// import towerdefense.strategy.*;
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

    /** strategy of MonkeyDartTower of selecting balloons */
    // private Strategy strategy ; 

    /*** building a MonkeyDartTower object with cost, range, cadence and position */
    public MonkeyDartTower(Position position){
        super(200, 100, 1000, position);
        // this.dart = new Dart(); 
        // this.strategy = new Strategy() ;
    }

    /**
     * return the projectile of MonkeyDartTower 
     * 
     * @return dart the projectile of MonkeyDartTower
     */
    // public Dart getDart(){
    //     return this.dart ;
    // }


    /**
     * return the strategy of MonkeyDartTower
     * 
     * @return strategy the strategy of MonkeyDartTower object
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