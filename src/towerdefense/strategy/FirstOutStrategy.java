package towerdefense.strategy;

import java.util.ArrayList;
import java.util.List;

import towerdefense.balloons.Balloon;
import towerdefense.towers.*;
import towerdefense.boards.*;
import towerdefense.cell.*;


public class FirstOutStrategy implements Strategy {
    
    /** the tower that use this fire Strategy */
    private Tower tower;
    /** attribut for the board  */
    private Board board;
    /**
     * constructor of the Tower
     * @param tower the strategie the tower uses
     */
    public FirstOutStrategy(Tower tower,Board board){
        this.tower = tower;
        this.board = board;
    }

    /**
     * getter for the board
     * @return the board
     */
    public Board getBoard(){
        return this.board;
    }
   
    /**
     * Sélectionne le ballon le plus avancé sur son chemin parmi ceux à portée.
     * * @return une liste contenant le ballon cible (ou vide si aucun ballon n'est à portée)
     */
    @Override
    public List<Balloon> selectTarget() {
        List<Balloon> targets = new ArrayList<Balloon>();
        Balloon balloon = this.getFurtherBalloon();
        if (balloon != null){
            targets.add(balloon);
        }
        return targets;
    }

    /** 
     * give us the furthest balloons in the path
     * @return the furthest balloon in the path
     */

    public Balloon getFurtherBalloon(){
        Cell towerCell = board.getCell(this.tower.getPosition());
        List<Cell> inRangeCells = this.board.getAdjacentCells(towerCell, this.tower.getRange());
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
