package towerdefense.towers.singletarget ;


import towerdefense.balloons.* ;
import towerdefense.strategy.Strategy;
import towerdefense.projectiles.*;
import towerdefense.strategy.*;
import towerdefense.towers.*;
import towerdefense.util.*; 


/**
 * class for SniperMonkeyTower that extends from SingleTargetTower
 * 
 * @see SingleTargetTower
 */
public class SniperMonkeyTower extends SingleTargetTower{

    /** 
     * building a SniperMonkeyTower object with cost, range, cadence and position
     * 
     * @param position the position of NeedleTower object
     * @param strategy the strategy that is used to select the balloons to shoot
     */
    public SniperMonkeyTower(Position position, Strategy strategy){
        super(500, INFINITE_RANGE, 2000, position, strategy, new VerySharpDartProjectile());
    }


}