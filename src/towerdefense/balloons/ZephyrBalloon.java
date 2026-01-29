package towerdefense.balloons;

import java.util.List;

import towerdefense.cell.Cell;


/**
 * Representate a "ZephyrBalloon" in Bloons Tower Defense
 * Can be considered as the light balloon, faster but weaker than the standard model
 */
public class ZephyrBalloon extends Balloon{
    

    /**
     * Construct a ZephyrBalloon following a path / trajectory
     * @param trajectory the path the balloon will follow
     */
    public ZephyrBalloon(List<Cell> trajectory){
        super(trajectory);
    }

    /**
     * The ZephyrBalloon has <strong>0.8 hit point.</strong>
     * @see Balloon#getLife()
     */
    @Override
    public double getLife(){
        return 0.8;
    }

    /**
     * The ZephyrBalloon has a <strong> speed of 1.5.</strong>
     * @see Balloon#getSpeed()
     */
    @Override
    public double getSpeed(){
        return 1.5;
    }
}
