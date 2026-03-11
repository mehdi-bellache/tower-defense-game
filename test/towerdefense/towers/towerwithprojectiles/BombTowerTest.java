package towerdefense.towers.towerwithprojectiles;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.*;

import towerdefense.balloons.*;
import towerdefense.boards.*;
import towerdefense.projectiles.BombProjectile;
import towerdefense.strategy.*;
import towerdefense.util.Position;

public class BombTowerTest {
    private BombTower bombTower;
    private Position position;
    private Board board;
    private Strategy strategy;

    @BeforeEach
    public void before() {
        this.board = new ClassicalBoard(14, 7);
        this.position = new Position(3, 3);
        this.bombTower = new BombTower(this.position, null);
        this.strategy = new FirstOutStrategy(this.bombTower, this.board);
        this.bombTower.setStrategy(this.strategy);
    }

    @Test
    public void testGetCost() {
        assertEquals(600, this.bombTower.getCost());
    }

    @Test
    public void testGetRange() {
        assertEquals(150, this.bombTower.getRange());
    }

    @Test
    public void testGetCadence() {
        assertEquals(16, this.bombTower.getCadence());
    }

    @Test
    public void testGetLastShootTime() {
        assertEquals(0, this.bombTower.getLastShootTime());
    }

    @Test
    public void testGetPosition() {
        assertEquals(this.position, this.bombTower.getPosition());
    }

    @Test
    public void testGetStrategyReturnsStrategy() {
        assertEquals(this.strategy, this.bombTower.getStrategy());
    }

    @Test
    public void testGetStrategyReturnsNullWhenThereIsNoStrategy() {
        this.bombTower.setStrategy(null);
        assertNull(this.bombTower.getStrategy());
    }

    @Test
    public void testGetProjectileReturnsProjectile() {
        assertTrue(this.bombTower.getProjectile() instanceof BombProjectile);
    }

    @Test
    public void testHasInfiniteRangeReturnsFalse() {
        assertFalse(this.bombTower.hasInfiniteRange());
    }

    @Test
    public void testCanShootReturnsTrue() {
        assertTrue(this.bombTower.canShoot(2000));
    }

    @Test
    public void testCanShootReturnsFalse() {
        assertFalse(this.bombTower.canShoot(9));
    }

    @Test
    public void testShootOnCumulusBalloon() {

        Balloon balloon = new CumulusBalloon(this.board.getPathOfIndex(0));
        this.bombTower.shoot(balloon);
        assertEquals(balloon.getDefaultLife() - this.bombTower.getProjectile().getDamage(), balloon.getLife());
    }

    @Test
    public void testShootOnStratusBalloon() {

        Balloon balloon = new StratusBalloon(this.board.getPathOfIndex(0));
        this.bombTower.shoot(balloon);
        assertEquals(balloon.getDefaultLife() - this.bombTower.getProjectile().getDamage(), balloon.getLife());
    }

    @Test
    public void testShootOnZephyrBalloon() {

        Balloon balloon = new ZephyrBalloon(this.board.getPathOfIndex(0));
        this.bombTower.shoot(balloon);
        assertEquals(balloon.getDefaultLife() - this.bombTower.getProjectile().getDamage(), balloon.getLife());
    }

    @Test
    public void testBombTowerDamageAOE() {
        this.strategy = new BombStrategy(this.bombTower, this.board);
        this.bombTower.setStrategy(this.strategy);
        Balloon balloonA = new CumulusBalloon(this.board.getPathOfIndex(0));
        balloonA.update();
        balloonA.update(); 
        Balloon balloonB = new CumulusBalloon(this.board.getPathOfIndex(0));
        balloonB.update(); 
        this.board.getActiveBalloons().add(balloonA);
        this.board.getActiveBalloons().add(balloonB);
        double initialLifeA = balloonA.getLife();
        double initialLifeB = balloonB.getLife();
        double damage = this.bombTower.getProjectile().getDamage();
        this.bombTower.act(2000); 
        assertEquals(initialLifeA - damage, balloonA.getLife(), "Le ballon principal doit recevoir des dégâts.");
        assertEquals(initialLifeB - damage, balloonB.getLife(), "Le ballon dans la zone AOE doit aussi recevoir des dégâts.");
    }

}