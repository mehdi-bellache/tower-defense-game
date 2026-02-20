package towerdefense.towers.multitarget ;


import towerdefense.balloons.* ;
import towerdefense.projectiles.*;
import towerdefense.strategy.*;
import towerdefense.towers.*;
import towerdefense.util.*; 

import java.util.List ; 
import java.util.ArrayList ; 

/**
 * class for SlowTower that extends from EffectTower
 * 
 * @see EffectTower
 */
public class SlowTower extends EffectTower{


    /*** building a SlowTower object with cost, range, cadence, position and strategy
     * 
     * @param position the position of SlowTower object
     * @param strategy the strategy that is used to select the balloons to shoot
     */
    public SlowTower(Position position, Strategy strategy){
        super(500, 100, 1500, position, strategy, Effect.SLOWED);
    }

    @Override
    public void applyEffect(List<Balloon> balloons){
        for(Balloon b : balloons){
            b.applyEffect(this.getEffect());
        }
    }
}