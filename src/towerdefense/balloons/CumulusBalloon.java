package towerdefense.balloons;

import java.util.List;

import towerdefense.cell.Cell;

/**
 * Representate a "CumulusBalloon" in Bloons Tower Defense
 * Can be considered as the standard balloon
 */
public class CumulusBalloon extends Balloon{
    

    /**
     * Construct a CumulusBallon following a path / trajectory
     * @param trajectory the path the balloon will follow
     */
    public CumulusBalloon(List<Cell> trajectory){
        super(trajectory);
    }

    /**
     * The CumulusBalloon has <strong>1 hit point.</strong>
     * @see Balloon#getLife()
     */
    @Override
    public double getLife(){
        return 1.0;
    }

    /**
     * The CumulusBalloon has a <strong> speed of 1.</strong>
     * @see Balloon#getSpeed()
     */
    @Override
    public double getSpeed(){
        return 1.0;
    }
}
