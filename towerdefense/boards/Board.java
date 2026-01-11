package towerdefense.boards;

import java.util.*;

import towerdefense.cells.*;
import towerdefense.balloons.*;
import towerdefense.towers.*;

public abstract class Board {

    protected Cell[][] grid;
    
    protected int rows;
    protected int columns;
    protected Cell spawnCell;
    protected Cell endCell;

    protected List<Balloon> activeBalloonsList;
    protected List<Tower> activeTowersList;

    public Board(int rows, int columns){}

    public int getRows(){}

    public int getColums(){}

    public Cell getSpawnCell(){}

    public Cell getEndCell(){}
    
    public Cell[][] getGrid(){}

    public List<Balloon> getActiveBalloons(){}

    public List<Tower> getActiveTowers(){}
}