package towerdefense.towers.specs;

import towerdefense.boards.Board;
import towerdefense.strategy.FirstOutStrategy;
import towerdefense.towers.Tower;
import towerdefense.towers.towerwithprojectiles.NeedleTower;
import towerdefense.util.Position;

public class NeedleSpec implements TowerSpec {

    /**
     * Get cost of a Needle Tower
     * @return the cost of a Needle Tower
     */
    @Override
    public int getCost() {
        return 350;
    }

    /**
     * Create an instance of a Needle Tower
     * @param pos the position on which the tower will be placed
     * @param board the board on which the game is
     * @return an instance of a Needle Tower
     */
    @Override
    public Tower create(Position pos, Board board) {
        Tower t = new NeedleTower(pos, null);
        t.setStrategy(new FirstOutStrategy(t, board));
        return t;
    }
    
}
