package towerdefense.towers.singletarget ;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

import towerdefense.balloons.* ;
import towerdefense.boards.* ;
import towerdefense.projectiles.*;
import towerdefense.strategy.*;
import towerdefense.towers.*;
import towerdefense.util.*; 


public class BombTowerTest{ 
    private BombTower bombTower ;
    private Position position ;
    private Board board ; 
    private Strategy strategy ; 


    @BeforeEach
    public void before(){
        this.board = new ClassicalBoard(14, 7) ;
        this.position = new Position(3, 3) ;
        this.bombTower = new BombTower(this.position, null);
        this.strategy = new FirstOutStrategy(this.bombTower, this.board) ;
        this.bombTower.setStrategy(this.strategy);
    }


    @Test
    public void testGetCost(){
        assertEquals(600, this.bombTower.getCost());
    }

    @Test
    public void testGetRange(){
        assertEquals(150, this.bombTower.getRange());
    }

    @Test
    public void testGetCadence(){
        assertEquals(1800, this.bombTower.getCadence());
    }

    @Test
    public void testGetLastShootTime(){
        assertEquals(0, this.bombTower.getLastShootTime());
    }

    @Test
    public void testGetPosition(){
        assertEquals(this.position, this.bombTower.getPosition());
    }

    @Test
    public void testGetStrategyReturnsStrategy(){
        assertEquals(this.strategy, this.bombTower.getStrategy());
    }

    @Test
    public void testGetStrategyReturnsNullWhenThereIsNoStrategy(){
        this.bombTower.setStrategy(null);
        assertNull(this.bombTower.getStrategy());
    }

    @Test
    public void testGetProjectileReturnsProjectile(){
        assertTrue(this.bombTower.getProjectile() instanceof BombProjectile );
    }

    @Test
    public void testHasInfiniteRangeReturnsFalse(){
        assertFalse(this.bombTower.hasInfiniteRange()) ;
    }


    @Test
    public void testCanShootReturnsTrue(){
        assertTrue(this.bombTower.canShoot(2000)) ;
    }


    @Test
    public void testCanShootReturnsFalse(){
        assertFalse(this.bombTower.canShoot(200)) ;
    }


    @Test
    public void testShootOnCumulusBalloon(){

        Balloon balloon = new CumulusBalloon(this.board.getPathOfIndex(0));
        this.bombTower.shoot(balloon);
        assertEquals(balloon.getDefaultLife() - this.bombTower.getProjectile().getDamage(), balloon.getLife()) ;
    }


    @Test
    public void testShootOnStratusBalloon(){
    
        Balloon balloon = new StratusBalloon(this.board.getPathOfIndex(0));
        this.bombTower.shoot(balloon);
        assertEquals(balloon.getDefaultLife() - this.bombTower.getProjectile().getDamage(), balloon.getLife()) ;
    }


    @Test
    public void testShootOnZephyrBalloon(){
        
        Balloon balloon = new ZephyrBalloon(this.board.getPathOfIndex(0));
        this.bombTower.shoot(balloon);
        assertEquals(balloon.getDefaultLife() - this.bombTower.getProjectile().getDamage(), balloon.getLife()) ;
    }

    
}