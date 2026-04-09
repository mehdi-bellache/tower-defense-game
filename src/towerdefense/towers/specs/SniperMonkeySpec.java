package towerdefense.towers.specs;

import towerdefense.boards.Board;
import towerdefense.strategy.FirstOutStrategy;
import towerdefense.towers.Tower;
import towerdefense.towers.towerwithprojectiles.SniperMonkeyTower;
import towerdefense.util.Position;

public class SniperMonkeySpec implements TowerSpec {

    /**
     * Get cost of a SniperMonkey Tower
     * @return the cost of a SniperMonkey Tower
     */
    @Override
    public int getCost() {
        return 500;
    }

    /**
     * Create an instance of a SniperMonkey Tower
     * @param pos the position on which the tower will be placed
     * @param board the board on which the game is
     * @return an instance of a SniperMonkey Tower
     */
    @Override
    public Tower create(Position pos, Board board) {
        Tower t = new SniperMonkeyTower(pos, null);
        t.setStrategy(new FirstOutStrategy(t, board));
        return t;
    }
    
}
