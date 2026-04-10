package towerdefense.towers.specs;

import towerdefense.boards.Board;
import towerdefense.strategy.*;
import towerdefense.towers.Tower;
import towerdefense.towers.towerwithprojectiles.*;
import towerdefense.util.Position;

public class BombSpec implements TowerSpec {

    /**
     * Get cost of a Bomb Tower
     * @return the cost of a Bomb Tower
     */
    @Override
    public int getCost() {
        return 600;
    }

    /**
     * Create an instance of a Bomb Tower
     * @param pos the position on which the tower will be placed
     * @param board the board on which the game is
     * @return an instance of a Bomb Tower
     */
    @Override
    public Tower create(Position pos, Board board) {
        Tower t = new BombTower(pos, null);
        t.setStrategy(new BombStrategy(t, board));
        return t;
    }
    
}
