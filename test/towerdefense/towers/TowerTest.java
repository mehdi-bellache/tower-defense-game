package towerdefense.towers;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.List;

import towerdefense.balloons.Balloon;
import towerdefense.balloons.CumulusBalloon;
import towerdefense.boards.Board;
import towerdefense.boards.ClassicalBoard;
import towerdefense.towers.singletarget.MonkeyDartTower; 
import towerdefense.util.Position;
import towerdefense.cell.Cell;
import towerdefense.strategy.FirstOutStrategy;
import towerdefense.strategy.Strategy;

public class TowerTest {
    private Position pos;
    private MonkeyDartTower tower;
    private Strategy strategy;
    private  Board board;
   
    @BeforeEach
    void before(){
        pos = new Position(2, 2);
        board = new ClassicalBoard(8, 10);
        tower = new MonkeyDartTower(pos,null);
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
