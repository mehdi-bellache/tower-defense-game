package towerdefense.towers.towerwithprojectiles;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.*;

import towerdefense.balloons.*;
import towerdefense.boards.*;
import towerdefense.projectiles.SharpDartProjectile;
import towerdefense.strategy.*;
import towerdefense.util.Position;

public class GorrillaTowerTest {
    private GorrillaTower gorrillaTower;
    private Position position;
    private Board board;
    private Strategy strategy;

    @BeforeEach
    public void before() {
        this.board = new ClassicalBoard(14, 7);
        this.position = new Position(3, 3);
        this.gorrillaTower = new GorrillaTower(this.position, null);
        this.strategy = new FirstOutStrategy(this.gorrillaTower, this.board);
        this.gorrillaTower.setStrategy(this.strategy);
    }

    @Test
    public void testGetCost() {
        assertEquals(1200, this.gorrillaTower.getCost());
    }

    @Test
    public void testGetRange() {
        assertEquals(200, this.gorrillaTower.getRange());
    }

    @Test
    public void testGetCadence() {
        assertEquals(10, this.gorrillaTower.getCadence());
    }

    @Test
    public void testGetLastShootTime() {
        assertEquals(0, this.gorrillaTower.getLastShootTime());
    }

    @Test
    public void testGetPosition() {
        assertEquals(this.position, this.gorrillaTower.getPosition());
    }

    @Test
    public void testGetStrategyReturnsStrategy() {
        assertEquals(this.strategy, this.gorrillaTower.getStrategy());
    }

    @Test
    public void testGetStrategyReturnsNullWhenThereIsNoStrategy() {
        this.gorrillaTower.setStrategy(null);
        assertNull(this.gorrillaTower.getStrategy());
    }

    @Test
    public void testGetProjectileReturnsProjectile() {
        assertTrue(this.gorrillaTower.getProjectile() instanceof SharpDartProjectile);
    }

    @Test
    public void testHasInfiniteRangeReturnsFalse() {
        assertFalse(this.gorrillaTower.hasInfiniteRange());
    }

    @Test
    public void testCanShootReturnsTrue() {
        assertTrue(this.gorrillaTower.canShoot(300));
    }

    @Test
    public void testCanShootReturnsFalse() {
        assertFalse(this.gorrillaTower.canShoot(3));
    }

    @Test
    public void testShootOnCumulusBalloon() {

        Balloon balloon = new CumulusBalloon(this.board.getPathOfIndex(0));
        this.gorrillaTower.shoot(balloon);
        assertEquals(balloon.getDefaultLife() - this.gorrillaTower.getProjectile().getDamage(), balloon.getLife());
    }

    @Test
    public void testShootOnStratusBalloon() {

        Balloon balloon = new StratusBalloon(this.board.getPathOfIndex(0));
        this.gorrillaTower.shoot(balloon);
        assertEquals(balloon.getDefaultLife() - this.gorrillaTower.getProjectile().getDamage(), balloon.getLife());
    }

    @Test
    public void testShootOnZephyrBalloon() {

        Balloon balloon = new ZephyrBalloon(this.board.getPathOfIndex(0));
        this.gorrillaTower.shoot(balloon);
        assertEquals(balloon.getDefaultLife() - this.gorrillaTower.getProjectile().getDamage(), balloon.getLife());
    }

}