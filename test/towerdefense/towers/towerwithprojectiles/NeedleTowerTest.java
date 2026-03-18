package towerdefense.towers.towerwithprojectiles;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.*;

import towerdefense.balloons.*;
import towerdefense.boards.*;
import towerdefense.projectiles.NeedleProjectile;
import towerdefense.strategy.*;
import towerdefense.towers.evolutions.statmodifier.CadenceStatModifier;
import towerdefense.towers.evolutions.statmodifier.PowerStatModifier;
import towerdefense.towers.evolutions.statmodifier.RangeStatModifier;
import towerdefense.util.Position;

public class NeedleTowerTest {
    private NeedleTower needleTower;
    private Position position;
    private Board board;
    private Strategy strategy;

    @BeforeEach
    public void before() {
        this.board = new ClassicalBoard(14, 7);
        this.position = new Position(3, 3);
        this.needleTower = new NeedleTower(this.position, null);
        this.strategy = new FirstOutStrategy(this.needleTower, this.board);
        this.needleTower.setStrategy(this.strategy);
    }

    @Test
    public void testGetCost() {
        assertEquals(350, this.needleTower.getCost());
    }

    @Test
    public void testGetRange() {
        assertEquals(80, this.needleTower.getRange());
    }

    @Test
    public void testGetCadence() {
        assertEquals(7, this.needleTower.getCadence());
    }

    @Test
    public void testGetLastShootTime() {
        assertEquals(0, this.needleTower.getLastShootTime());
    }

    @Test
    public void testGetPosition() {
        assertEquals(this.position, this.needleTower.getPosition());
    }

    @Test
    public void testGetStrategyReturnsStrategy() {
        assertEquals(this.strategy, this.needleTower.getStrategy());
    }

    @Test
    public void testGetStrategyReturnsNullWhenThereIsNoStrategy() {
        this.needleTower.setStrategy(null);
        assertNull(this.needleTower.getStrategy());
    }

    @Test
    public void testGetProjectileReturnsProjectile() {
        assertTrue(this.needleTower.getProjectile() instanceof NeedleProjectile);
    }

    @Test
    public void testHasInfiniteRangeReturnsFalse() {
        assertFalse(this.needleTower.hasInfiniteRange());
    }

    @Test
    public void testCanShootReturnsTrue() {
        assertTrue(this.needleTower.canShoot(1300));
    }

    @Test
    public void testCanShootReturnsFalse() {
        assertFalse(this.needleTower.canShoot(5));
    }

    @Test
    public void testShootOnCumulusBalloon() {

        Balloon balloon = new CumulusBalloon(this.board.getPathOfIndex(0));
        this.needleTower.shoot(balloon);
        assertEquals(balloon.getDefaultLife() - this.needleTower.getProjectile().getDamage(), balloon.getLife());
    }

    @Test
    public void testShootOnStratusBalloon() {

        Balloon balloon = new StratusBalloon(this.board.getPathOfIndex(0));
        this.needleTower.shoot(balloon);
        assertEquals(balloon.getDefaultLife() - this.needleTower.getProjectile().getDamage(), balloon.getLife());
    }

    @Test
    public void testShootOnZephyrBalloon() {

        Balloon balloon = new ZephyrBalloon(this.board.getPathOfIndex(0));
        this.needleTower.shoot(balloon);
        assertEquals(balloon.getDefaultLife() - this.needleTower.getProjectile().getDamage(), balloon.getLife());
    }
    @Test
    public void testEvolutionRange() {
        int initialRange = this.needleTower.getRange();
        
        RangeStatModifier upgrade = new RangeStatModifier("range", 40, false, 80);
        
        this.needleTower.addAllowedUpgrade(upgrade);
        this.needleTower.addUpgrade(upgrade);

        assertEquals(initialRange + 40, this.needleTower.getRange());
    }

    @Test
    public void testEvolutionDamage() {
        int initialDamage = this.needleTower.getDamage();
    
        PowerStatModifier upgrade = new PowerStatModifier("damage", 1.0, false, 120);
        
        this.needleTower.addAllowedUpgrade(upgrade);
        this.needleTower.addUpgrade(upgrade);

        assertEquals(initialDamage + 1, this.needleTower.getDamage());
    }

    @Test
    public void testMultipleUpgradesCadence() {
        int initialCadence = this.needleTower.getCadence();
        
        CadenceStatModifier upgrade = new CadenceStatModifier("cadence", -2, false, 60);
        
        this.needleTower.addAllowedUpgrade(upgrade);
        this.needleTower.addUpgrade(upgrade);

        assertEquals(initialCadence - 2, this.needleTower.getCadence());
    }
  
}