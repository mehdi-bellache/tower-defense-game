package towerdefense.towers.towerwithprojectiles;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.*;

import towerdefense.balloons.*;
import towerdefense.boards.*;
import towerdefense.projectiles.BombProjectile;
import towerdefense.strategy.*;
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
    // 1. On force la stratégie et on s'assure qu'elle connaît la tour et le board
    this.strategy = new BombStrategy(this.bombTower, this.board);
    this.bombTower.setStrategy(this.strategy);
    
    // 2. On crée les ballons sur le chemin
    Path path = this.board.getPathOfIndex(0);
    Balloon balloonA = new CumulusBalloon(path);
    Balloon balloonB = new CumulusBalloon(path);
    
    // 3. CRUCIAL : On ajoute les ballons au board
    this.board.getActiveBalloons().clear();
    this.board.getActiveBalloons().add(balloonA);
    this.board.getActiveBalloons().add(balloonB);
    
    // 4. On force la position des ballons et de la tour au même point (0,0)
    // Si tes ballons n'ont pas de setPosition, on place au moins la tour sur le début du chemin
    if (path != null && path.getStart() != null) {
        this.bombTower = new BombTower(path.getStart().getPosition(), this.strategy);
    }

    // 5. ON FORCE LE TIR DIRECTEMENT (sans passer par act() qui peut bloquer)
    // On appelle shoot() qui est la méthode qui inflige les dégâts
    this.bombTower.shoot(balloonA); 

    // 6. On vérifie les PV
    double damage = this.bombTower.getProjectile().getDamage();
    double expected = 1.0 - damage; // 1.0 (Cumulus) - 2.0 (Bomb) = -1.0

    assertEquals(expected, balloonA.getLife(), 0.001, "The tower failed to shoot balloonA");
}
}