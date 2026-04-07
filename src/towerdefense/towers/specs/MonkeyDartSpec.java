package towerdefense.towers.specs;

import towerdefense.boards.Board;
import towerdefense.strategy.FirstOutStrategy;
import towerdefense.towers.Tower;
import towerdefense.towers.towerwithprojectiles.MonkeyDartTower;
import towerdefense.util.Position;

public class MonkeyDartSpec implements TowerSpec {

    /**
     * Get cost of a MonkeyDart Tower
     * @return the cost of a MonkeyDart Tower
     */
    @Override
    public int getCost() {
        return 200;
    }

    /**
     * Create an instance of a MonkeyDart Tower
     * @param pos the position on which the tower will be placed
     * @param board the board on which the game is
     * @return an instance of a MonkeyDart Tower
     */
    @Override
    public Tower create(Position pos, Board board) {
        Tower t = new MonkeyDartTower(pos, null);
        t.setStrategy(new FirstOutStrategy(t, board));
        return t;
    }
    
}
