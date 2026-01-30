package towerdefense.balloons;

import java.util.List;

import towerdefense.cell.Cell;

/**
 * Representate a "CumulusBalloon" in Bloons Tower Defense
 * Can be considered as the standard balloon
 */
public class CumulusBalloon extends Balloon{
    
    private static final double DEFAULT_LIFE = 1.0;
    private static final double DEFAULT_SPEED = 1.0;



    /**
     * Construct a CumulusBallon following a path / trajectory
     * @param trajectory the path the balloon will follow
     */
    public CumulusBalloon(List<Cell> trajectory){
        super(trajectory);
    }

    /**
     * The CumulusBalloon has <strong>1 hit point.</strong>
     * @see Balloon#getDefaultLife()
     */
    @Override
    public double getDefaultLife(){
        return DEFAULT_LIFE;
    }

    /**
     * The CumulusBalloon has a <strong> speed of 1.</strong>
     * @see Balloon#getDefaultSpeed()
     */
    @Override
    public double getDefaultSpeed(){
        return DEFAULT_SPEED;
    }
}
