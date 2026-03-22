package towerdefense.strategy;

import java.util.*;

import towerdefense.balloons.Balloon;
import towerdefense.boards.Board;
import towerdefense.towers.*;
import towerdefense.cell.Cell;


/**
 * This class offers a bomb strategy; in other words, it's the algorithm that allows attacking multiple balloons in a single attack.
 */
public class BombStrategy implements Strategy{
   /** the tower that use this fire Strategy */
    private Tower tower;
    /** attribut for the board  */
    private Board board;
    /**
     * constructor of the Tower
     * @param tower the strategy the tower uses
     * @param board the board where this projectile will be used
     */
    public BombStrategy(Tower tower,Board board){
        this.tower = tower;
        this.board = board;
    }

    /**
     * set a new tower for the BomStrategy object.
     * 
     * @param tower the new tower for the BomStrategy object.
     */
    @Override
    public void setTower(Tower tower){
        this.tower = tower ; 
    }

    
     /**
     * Return balloons that will be aimed at by the tower
     * * @return the balloons that will be aimed at by the tower in the range
     */
    @Override
    public List<Balloon> selectTarget(){
        List<Balloon> targets = new ArrayList<Balloon>();
        Balloon furthBalloon = this.getFurtherBalloon();
        if (furthBalloon != null){
            // voir ou le damage Zone, Faut-il que la strategie comme le projectile voir une maniere plus efficace de gerer ca
            Cell furthBalloonCell = furthBalloon.getCurrentCell();
            List<Cell> inDamageZoneCells = this.board.getAdjacentCells(furthBalloonCell, 1,true);
            for (Balloon b : board.getActiveBalloons()){
                if(inDamageZoneCells.contains(b.getCurrentCell())){
                    targets.add(b);
                }
            }
        }
        
        return targets;
    }




     /** 
     * give us the furthest balloons in the path
     * @see Strategy#getFurtherBalloon()
     * @return the furthest balloon in the path
     */
    @Override
    public Balloon getFurtherBalloon(){
        List<Cell> inRangeCells = this.tower.getCellsInRange(board);
        Balloon furthestBalloon = null;
        int maxIndex = -1;
        for (Balloon b : board.getActiveBalloons()) {
            if (inRangeCells.contains(b.getCurrentCell())) {
                if (b.getCurrentIndex() > maxIndex) {
                    maxIndex = b.getCurrentIndex();
                    furthestBalloon = b;
                }
            }
        }
        
        return furthestBalloon;
    }
}
