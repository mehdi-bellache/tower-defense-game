package towerdefense.balloons;

import java.util.List;

import towerdefense.cell.Cell;

public class ZephyrBalloon extends Balloon{
    

    public ZephyrBalloon(List<Cell> trajectory){
        super(trajectory);
    }

    @Override
    public double getLife(){
        return 0.8;
    }

    @Override
    public double getSpeed(){
        return 1.5;
    }
}
