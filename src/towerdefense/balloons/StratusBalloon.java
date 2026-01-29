package towerdefense.balloons;

import java.util.List;

import towerdefense.cell.Cell;


/**
 * Representate a "StratusBalloon" in Bloons Tower Defense
 * Can be considered as the heavy balloon, is slower but more durable than the normal model
 */
public class StratusBalloon extends Balloon{
    

    /**
     * Construct a StratusBalloon following a path / trajectory
     * @param trajectory the path the balloon will follow
     */
    public StratusBalloon(List<Cell> trajectory){
        super(trajectory);
    }

    /**
     * The StratusBalloon has <strong>2 hit point.</strong>
     * @see Balloon#getLife()
     */
    @Override
    public double getLife(){
        return 2.0;
    }

    /**
     * The StratusBalloon has a <strong> speed of 0.5.</strong>
     * @see Balloon#getSpeed()
     */
    @Override
    public double getSpeed(){
        return 0.5;
    }
}
