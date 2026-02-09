package towerdefense.strategy;
import java.util.ArrayList;
import java.util.List;

import towerdefense.balloons.Balloon;
import towerdefense.towers.*;
public class FirstOutStrategy implements Strategy {
    /** the hos tower */
    private Tower tower;
    /**
     * constructor of the Tower
     * @param tower the strategie the tower uses
     */
    public FirstOutStrategy(Tower tower){
        this.tower = tower;
    }
   
    /**
     * Selects a balloon among all active balloons.
     *
     * @param tower the tower using this strategy
     * @param balloons list of active balloons
     * @return the selected balloon or null if none available
     */
    List<Balloon> selectTarget(Tower tower){
        List<Balloon> balloons = new ArrayList<Balloon>();
        
    }
}
