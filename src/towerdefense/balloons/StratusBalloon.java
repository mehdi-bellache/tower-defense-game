package towerdefense.balloons;

import java.util.List;

import towerdefense.cell.Cell;


/**
 * Representate a "StratusBalloon" in Bloons Tower Defense
 * Can be considered as the heavy balloon, is slower but more durable than the normal model
 */
public class StratusBalloon extends Balloon{
    
    private static final double DEFAULT_LIFE = 2.0;
    private static final double DEFAULT_SPEED = 0.5;


    /**
     * Construct a StratusBalloon following a path / trajectory
     * @param trajectory the path the balloon will follow
     */
    public StratusBalloon(List<Cell> trajectory){
        super(trajectory);
    }

    /**
     * The StratusBalloon has <strong>2 hit point.</strong>
     * @see Balloon#getDefaultLife()
     */
    @Override
    public double getDefaultLife(){
        return DEFAULT_LIFE;
    }

    /**
     * The StratusBalloon has a <strong> speed of 0.5.</strong>
     * @see Balloon#getDefaultSpeed()
     */
    @Override
    public double getDefaultSpeed(){
        return DEFAULT_SPEED;
    }
}
