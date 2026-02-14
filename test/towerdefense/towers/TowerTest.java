package towerdefense.towers;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.List;

import towerdefense.balloons.Balloon;
import towerdefense.towers.singletarget.MonkeyDartTower; 
import towerdefense.util.Position;
import towerdefense.cell.Cell;

public class TowerTest {

    @Test
    void testTowerCreation() {
        Position pos = new Position(2, 2);
        MonkeyDartTower tower = new MonkeyDartTower(pos);

        assertEquals(200, tower.getCost());
        assertEquals(100, tower.getRange());
        assertEquals(pos, tower.getPosition());
    }

    @Test
    void testCanShoot() {
        Position pos = new Position(0, 0);
        MonkeyDartTower tower = new MonkeyDartTower(pos);

        assertFalse(tower.canShoot(0));
        assertTrue(tower.canShoot(1000)); 
    }

    @Test
    void testIsInRange() {
        Position towerPos = new Position(0, 0);
        MonkeyDartTower tower = new MonkeyDartTower(towerPos);

        
        List<Cell> path = new ArrayList<>();
        path.add(new Cell(new Position(10, 0)));

        Balloon balloon = new CumulusBalloon(path);

        assertTrue(tower.isInRange(balloon));
    }
}
