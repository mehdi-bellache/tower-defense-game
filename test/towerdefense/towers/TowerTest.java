package towerdefense.towers;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.*;

import towerdefense.boards.*;
import towerdefense.strategy.*;
import towerdefense.towers.singletarget.MonkeyDartTower;
import towerdefense.util.Position;

public class TowerTest {
    private Position pos;
    private MonkeyDartTower tower;
    private Strategy strategy;
    private Board board;

    @BeforeEach
    void before() {
        pos = new Position(2, 2);
        board = new ClassicalBoard(8, 10);
        tower = new MonkeyDartTower(pos, null);
        strategy = new FirstOutStrategy(tower, board);
        tower.setStrategy(strategy);
    }

    @Test
    void testTowerCreation() {
        assertEquals(200, tower.getCost());
        assertEquals(100, tower.getRange());
        assertEquals(pos, tower.getPosition());
    }

    @Test
    void testCanShoot() {

        assertFalse(tower.canShoot(0));
        assertTrue(tower.canShoot(1000));
    }

    @Test
    void testHasInfiniteRangeFalse() {
        assertFalse(tower.hasInfiniteRange());
    }
    

}