package towerdefense.towers.towerwithprojectiles;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.*;

import towerdefense.balloons.*;
import towerdefense.boards.*;
import towerdefense.projectiles.BombProjectile;
import towerdefense.strategy.*;
import towerdefense.towers.evolutions.statmodifier.CadenceStatModifier;
import towerdefense.towers.evolutions.statmodifier.PowerStatModifier;
import towerdefense.towers.evolutions.statmodifier.RangeStatModifier;
import towerdefense.util.Position;
import towerdefense.path.Path;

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
        Path path = this.board.getPathOfIndex(0);
        Balloon balloonA = new CumulusBalloon(path);
        Balloon balloonB = new CumulusBalloon(path);
        this.board.getActiveBalloons().clear();
        this.board.getActiveBalloons().add(balloonA);
        this.board.getActiveBalloons().add(balloonB);
        if (path != null && path.getStart() != null) {
            this.bombTower = new BombTower(path.getStart().getPosition(), this.strategy);
        }
        this.bombTower.shoot(balloonA); 
        double damage = this.bombTower.getProjectile().getDamage();
        double expected = 1.0 - damage; 
    
        assertEquals(expected, balloonA.getLife(), 0.001, "The tower failed to shoot balloonA");
    }
    @Test
    public void testEvolutionRange() {
        int initialRange = this.bombTower.getRange();
        RangeStatModifier upgrade = new RangeStatModifier("range", 50, false, 100);
        
        this.bombTower.addAllowedUpgrade(upgrade);
        this.bombTower.addUpgrade(upgrade);

        assertEquals(initialRange + 50, this.bombTower.getRange());
    }

    @Test
    public void testEvolutionDamage() {
        int initialDamage = this.bombTower.getDamage();
        // On ajoute 2 aux dégâts de base
        PowerStatModifier upgrade = new PowerStatModifier("damage", 2.0, false, 150);
        
        this.bombTower.addAllowedUpgrade(upgrade);
        this.bombTower.addUpgrade(upgrade);

        assertEquals(initialDamage + 2, this.bombTower.getDamage(), "Les dégâts devraient augmenter de 2");
    }

    @Test
    public void testEvolutionCadenceMultiplier() {
        int initialCadence = this.bombTower.getCadence(); // 16
        // Test d'un multiplicateur (ex: x0.5 pour tirer 2x plus vite)
        CadenceStatModifier upgrade = new CadenceStatModifier("cadence", 0.5, true, 200);
        
        this.bombTower.addAllowedUpgrade(upgrade);
        this.bombTower.addUpgrade(upgrade);

        // 16 * 0.5 = 8
        assertEquals(8, this.bombTower.getCadence());
    }
}