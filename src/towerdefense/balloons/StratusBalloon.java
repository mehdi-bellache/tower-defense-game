package towerdefense.balloons;

import java.util.List;

import towerdefense.cell.Cell;

public class StratusBalloon extends Balloon{
    

    public StratusBalloon(List<Cell> trajectory){
        super(trajectory);
    }

    @Override
    public double getLife(){
        return 2.0;
    }

    @Override
    public double getSpeed(){
        return 0.5;
    }
}
