package towerdefense.towers.singletarget ;


import towerdefense.balloons.* ;
import towerdefense.projectiles.*;
import towerdefense.strategy.*;
import towerdefense.towers.*;
import towerdefense.util.*; 
import java.util.*;
import towerdefense.boards.*;

/**
 * class for BombeTower that extends from SingleTargetTower
 * 
 * @see SingleTargetTower
 */
public class BombTower extends SingleTargetTower{


    /**
     * building a BombeTower object with cost, range, cadence, position and strategy
     * 
     * @param position the position of BombeTower object
     * @param strategy the strategy that is used to select the balloons to shoot
     */
    public BombTower(Position position, Strategy strategy){
        super(600, 150, 1800, position, strategy, new BombProjectile());
    }
    
}