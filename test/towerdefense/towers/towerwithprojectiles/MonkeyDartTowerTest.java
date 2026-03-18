package towerdefense.towers.towerwithprojectiles;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.*;

import towerdefense.balloons.*;
import towerdefense.boards.*;
import towerdefense.projectiles.DartProjectile;
import towerdefense.strategy.*;
import towerdefense.towers.evolutions.statmodifier.CadenceStatModifier;
import towerdefense.towers.evolutions.statmodifier.PowerStatModifier;
import towerdefense.towers.evolutions.statmodifier.RangeStatModifier;
import towerdefense.util.Position;

public class MonkeyDartTowerTest {
    private MonkeyDartTower monkeyDartTower;
    private Position position;
    private Board board;
    private Strategy strategy;

    @BeforeEach
    public void before() {
        this.board = new ClassicalBoard(14, 7);
        this.position = new Position(3, 3);
        this.monkeyDartTower = new MonkeyDartTower(this.position, null);
        this.strategy = new FirstOutStrategy(this.monkeyDartTower, this.board);
        this.monkeyDartTower.setStrategy(this.strategy);
    }

    @Test
    public void testGetCost() {
        assertEquals(200, this.monkeyDartTower.getCost());
    }

    @Test
    public void testGetRange() {
        assertEquals(100, this.monkeyDartTower.getRange());
    }

    @Test
    public void testGetCadence() {
        assertEquals(5, this.monkeyDartTower.getCadence());
    }

    @Test
    public void testGetLastShootTime() {
        assertEquals(0, this.monkeyDartTower.getLastShootTime());
    }

    @Test
    public void testGetPosition() {
        assertEquals(this.position, this.monkeyDartTower.getPosition());
    }

    @Test
    public void testGetStrategyReturnsStrategy() {
        assertEquals(this.strategy, this.monkeyDartTower.getStrategy());
    }

    @Test
    public void testGetStrategyReturnsNullWhenThereIsNoStrategy() {
        this.monkeyDartTower.setStrategy(null);
        assertNull(this.monkeyDartTower.getStrategy());
    }

    @Test
    public void testGetProjectileReturnsProjectile() {
        assertTrue(this.monkeyDartTower.getProjectile() instanceof DartProjectile);
    }

    @Test
    public void testHasInfiniteRangeReturnsFalse() {
        assertFalse(this.monkeyDartTower.hasInfiniteRange());
    }

    @Test
    public void testCanShootReturnsTrue() {
        assertTrue(this.monkeyDartTower.canShoot(1300));
    }

    @Test
    public void testCanShootReturnsFalse() {
        assertFalse(this.monkeyDartTower.canShoot(2));
    }

    @Test
    public void testShootOnCumulusBalloon() {

        Balloon balloon = new CumulusBalloon(this.board.getPathOfIndex(0));
        this.monkeyDartTower.shoot(balloon);
        assertEquals(balloon.getDefaultLife() - this.monkeyDartTower.getProjectile().getDamage(), balloon.getLife());
    }

    @Test
    public void testShootOnStratusBalloon() {

        Balloon balloon = new StratusBalloon(this.board.getPathOfIndex(0));
        this.monkeyDartTower.shoot(balloon);
        assertEquals(balloon.getDefaultLife() - this.monkeyDartTower.getProjectile().getDamage(), balloon.getLife());
    }

    @Test
    public void testShootOnZephyrBalloon() {

        Balloon balloon = new ZephyrBalloon(this.board.getPathOfIndex(0));
        this.monkeyDartTower.shoot(balloon);
        assertEquals(balloon.getDefaultLife() - this.monkeyDartTower.getProjectile().getDamage(), balloon.getLife());
    }
    @Test
    public void testEvolutionRange() {
        int initialRange = this.monkeyDartTower.getRange();
        
        RangeStatModifier upgrade = new RangeStatModifier("range", 25, false, 50);
        
        this.monkeyDartTower.addAllowedUpgrade(upgrade);
        this.monkeyDartTower.addUpgrade(upgrade);

        assertEquals(initialRange + 25, this.monkeyDartTower.getRange());
    }

    @Test
    public void testEvolutionDamage() {
        int initialDamage = this.monkeyDartTower.getDamage();
        
        PowerStatModifier upgrade = new PowerStatModifier("damage", 1.0, false, 100);
        
        this.monkeyDartTower.addAllowedUpgrade(upgrade);
        this.monkeyDartTower.addUpgrade(upgrade);

        assertEquals(initialDamage + 1, this.monkeyDartTower.getDamage());
    }

    @Test
    public void testEvolutionCadenceMultiplier() {
        int initialCadence = this.monkeyDartTower.getCadence();

        CadenceStatModifier upgrade = new CadenceStatModifier("cadence", 0.5, true, 150);
        
        this.monkeyDartTower.addAllowedUpgrade(upgrade);
        this.monkeyDartTower.addUpgrade(upgrade);

        assertEquals(Math.round(initialCadence * 0.5), this.monkeyDartTower.getCadence());
    } 
    @Test
    public void testRangeUpgradeImpact() {
        
        RangeStatModifier rangeUp = new RangeStatModifier("range", 50.0, false, 50);
        this.monkeyDartTower.addAllowedUpgrade(rangeUp);
        this.monkeyDartTower.addUpgrade(rangeUp);

        assertEquals(150, this.monkeyDartTower.getRange());
    }


}