package towerdefense.balloons;

import java.util.List;

import towerdefense.cell.Cell;

public class CumulusBalloon extends Balloon{
    

    public CumulusBalloon(List<Cell> trajectory){
        super(trajectory);
    }

    @Override
    public double getLife(){
        return 1;
    }

    @Override
    public double getSpeed(){
        return 1;
    }
}
