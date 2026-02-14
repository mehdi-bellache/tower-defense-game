package towerdefense.towers.singletarget ;


import towerdefense.balloons.* ;
import towerdefense.towers.* ; 
import towerdefense.projectiles.* ;
import towerdefense.strategy.*;
import towerdefense.util.*; 


/**
 * class for NeedleTower that extends from SingleTargetTower
 * 
 * @see SingleTargetTower
 */
public class NeedleTower extends SingleTargetTower{


    /** 
     * building a NeedleTower object with cost, range, cadence and position
     * 
     * @param position the position of NeedleTower object
     * @param strategy the strategy that is used to select the balloons to shoot
     * 
     */
    public NeedleTower(Position position, Strategy strategy){
        super(350, 80, 1200, position, strategy, new NeedleProjectile()); 
    }
    
}