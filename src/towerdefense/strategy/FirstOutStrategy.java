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
     * Sélectionne le ballon le plus avancé sur son chemin parmi ceux à portée.
     * * @return une liste contenant le ballon cible (ou vide si aucun ballon n'est à portée)
     */
    @Override
    public List<Balloon> selectTarget() {
        List<Balloon> targets = new ArrayList<Balloon>();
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
        if (furthestBalloon != null) {
            targets.add(furthestBalloon);
        }
        return targets;
    }
}
