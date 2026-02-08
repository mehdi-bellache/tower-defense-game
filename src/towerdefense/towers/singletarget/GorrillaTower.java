package towerdefense.towers.singletarget ;


import towerdefense.balloons.* ;
// import towerdefense.projectiles.*;
// import towerdefense.strategy.*;
import towerdefense.towers.Tower;
import towerdefense.util.*; 


/**
 * class for GorrillaTower that extends from Tower
 * 
 * @see Tower
 */
public class GorrillaTower extends Tower{

    /** dart the projectile of GorrillaTower object that represent the weapon to shoot the balloons */
    // private Dart dart ; 

    /** strategy of GorrillaTower of selecting balloons */
    // private Strategy strategy ; 


    /*** building a GorrillaTower object with cost, range, cadence and position
     * 
     * @param position the position of GorrillaTower object
     */
    public GorrillaTower(Position position){
        super(200, 100, 1000, position);
        // this.dart = new Dart(); 
        // this.strategy = new Strategy() ;
    }

    /**
     * return the projectile of GorrillaTower 
     * 
     * @return dart the projectile of GorrillaTower
     */
    // public Dart getDart(){
    //     return this.dart ;
    // }


    /**
     * return the strategy of GorrillaTower
     * 
     * @return strategy the strategy of GorrillaTower object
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