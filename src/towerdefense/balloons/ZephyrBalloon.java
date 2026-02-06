package towerdefense.balloons;

import java.util.List;

import towerdefense.cell.Cell;


/**
 * Representate a "ZephyrBalloon" in Bloons Tower Defense
 * Can be considered as the light balloon, faster but weaker than the standard model
 */
public class ZephyrBalloon extends Balloon{
    
    private static final double DEFAULT_LIFE = 0.8;
    private static final double DEFAULT_SPEED = 1.5;

    
    /**
     * Construct a ZephyrBalloon following a path / trajectory
     * @param trajectory the path the balloon will follow
     */
    public ZephyrBalloon(List<Cell> trajectory){
        super(trajectory);
    }

    /**
     * The ZephyrBalloon has <strong>0.8 hit point.</strong>
     * @see Balloon#getDefaultLife()
     */
    @Override
    public double getDefaultLife(){
        return DEFAULT_LIFE;
    }

    /**
     * The ZephyrBalloon has a <strong> speed of 1.5.</strong>
     * @see Balloon#getDefaultSpeed()
     */
    @Override
    public double getDefaultSpeed(){
        return DEFAULT_SPEED;
    }
}

