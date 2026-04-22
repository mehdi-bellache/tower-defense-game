package towerdefense.strategy;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import towerdefense.balloons.Balloon;
import towerdefense.balloons.CumulusBalloon;
import towerdefense.boards.ClassicalBoard;
import towerdefense.towers.towerwithprojectiles.BombTower;
import towerdefense.util.Position;
import towerdefense.path.Path;
import towerdefense.cell.Cell;

import java.util.List;
import java.util.ArrayList;

public class BombStrategyTest {

    private BombStrategy strategy;
    private ClassicalBoard board;
    private BombTower tower;

    @BeforeEach
    void before() {
        board = new ClassicalBoard(10, 10);
        tower = new BombTower(new Position(5, 5), null); 
        strategy = new BombStrategy(tower, board);
    }

    @Test
    void testGetFurtherBalloon() {
        List<Cell> cells = new ArrayList<>();
        cells.add(new Cell(new Position(0, 0)));
        cells.add(new Cell(new Position(0, 1)));
        Path myPath = new Path(cells);
        
        Balloon b1 = new CumulusBalloon(myPath);
        board.getActiveBalloons().add(b1);

        assertDoesNotThrow(() -> strategy.getFurtherBalloon());
    }

    @Test
    void testSelectTargetNoCrash() {
        List<Cell> cells = new ArrayList<>();
        cells.add(new Cell(new Position(0, 0)));
        Path myPath = new Path(cells);
        
        Balloon b1 = new CumulusBalloon(myPath);
        board.getActiveBalloons().add(b1);

        List<Balloon> targets = strategy.selectTarget();
        assertNotNull(targets);
    }

    @Test
    void testEmptyBoard() {
        board.getActiveBalloons().clear();
        List<Balloon> targets = strategy.selectTarget();
        assertTrue(targets.isEmpty());
    }
}