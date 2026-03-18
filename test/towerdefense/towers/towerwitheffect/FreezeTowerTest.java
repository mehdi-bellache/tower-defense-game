package towerdefense.towers.towerwitheffect;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.*;

import towerdefense.balloons.*;
import towerdefense.boards.*;
import towerdefense.strategy.*;
import towerdefense.towers.evolutions.statmodifier.CadenceStatModifier;
import towerdefense.towers.evolutions.statmodifier.RangeStatModifier;
import towerdefense.util.*;

public class FreezeTowerTest {

    private FreezeTower freezeTower;
    private Position position;
    private Board board;
    private Strategy strategy;

    @BeforeEach
    public void before() {
        this.board = new DebugBoard();
        this.position = new Position(4, 0);
        this.freezeTower = new FreezeTower(this.position, null);
        this.strategy = new FirstOutStrategy(this.freezeTower, this.board);
        this.freezeTower.setStrategy(this.strategy);
    }

    @Test
    public void testGetCost() {
        assertEquals(400, this.freezeTower.getCost());
    }

    @Test
    public void testGetRange() {
        assertEquals(100, this.freezeTower.getRange());
    }

    @Test
    public void testGetCadence() {
        assertEquals(12, this.freezeTower.getCadence());
    }

    @Test
    public void testGetLastShootTime() {
        assertEquals(0, this.freezeTower.getLastShootTime());
    }

    @Test
    public void testGetPosition() {
        assertEquals(this.position, this.freezeTower.getPosition());
    }

    @Test
    public void testGetStrategyReturnsStrategy() {
        assertEquals(this.strategy, this.freezeTower.getStrategy());
    }

    @Test
    public void testGetStrategyReturnsNullWhenThereIsNoStrategy() {
        this.freezeTower.setStrategy(null);
        assertNull(this.freezeTower.getStrategy());
    }

    @Test
    public void testGetEffect() {
        assertEquals(Effect.FREEZE, this.freezeTower.getEffect());
    }

    @Test
    public void testHasInfiniteRangeReturnsFalse() {
        assertFalse(this.freezeTower.hasInfiniteRange());
    }

    @Test
    public void testCanShootReturnsTrue() {
        assertTrue(this.freezeTower.canShoot(1600));
    }

    @Test
    public void testCanShootReturnsFalse() {
        assertFalse(this.freezeTower.canShoot(8));
    }

    @Test
    public void testApplyEffectOnCumulusBalloons() {
        Balloon balloon = new CumulusBalloon(this.board.getPathOfIndex(0));
        this.board.getActiveBalloons().add(balloon);
        
        this.freezeTower.act(1600);

        assertEquals(Effect.FREEZE, balloon.getEffect());
    }

    @Test
    public void testApplyEffectOnStratusBalloons() {
        Balloon balloon = new StratusBalloon(this.board.getPathOfIndex(0));
        this.board.getActiveBalloons().add(balloon);

        this.freezeTower.act(1600);

        assertEquals(Effect.FREEZE, balloon.getEffect());
    }

    @Test
    public void testApplyEffectOnZephyrBalloons() {
        Balloon balloon = new ZephyrBalloon(this.board.getPathOfIndex(0));
        this.board.getActiveBalloons().add(balloon);

        this.freezeTower.act(1600);

        assertEquals(Effect.FREEZE, balloon.getEffect());
    }
    @Test
    public void testEvolutionRange() {
        double initialRange = this.freezeTower.getRange();

        RangeStatModifier upgrade = new RangeStatModifier("Range", 50, false, 100);
        
        this.freezeTower.addAllowedUpgrade(upgrade);
        this.freezeTower.addUpgrade(upgrade);

        assertEquals(initialRange + 50, this.freezeTower.getRange());
    }

    @Test
    public void testEvolutionCadence() {
        int initialCadence = this.freezeTower.getCadence();
        CadenceStatModifier upgrade = new CadenceStatModifier("cadence", -4, false, 50);
        
        this.freezeTower.addAllowedUpgrade(upgrade);
        this.freezeTower.addUpgrade(upgrade);

        assertEquals(initialCadence - 4, this.freezeTower.getCadence());
    }

   @Test
    public void testMultipleUpgrades() {
        int initialRange = this.freezeTower.getRange();
        
        RangeStatModifier up1 = new RangeStatModifier("range", 10, false, 0);
        RangeStatModifier up2 = new RangeStatModifier("range", 20, false, 0);
        
        this.freezeTower.addAllowedUpgrade(up1);
        this.freezeTower.addAllowedUpgrade(up2);
        this.freezeTower.addUpgrade(up1);
        this.freezeTower.addUpgrade(up2);
    
        int expected = initialRange + 30;
        int actual = this.freezeTower.getRange();
        
        assertEquals(expected, actual);
}
}