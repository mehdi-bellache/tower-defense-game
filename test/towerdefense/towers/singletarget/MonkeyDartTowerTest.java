package towerdefense.towers.singletarget ;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

import towerdefense.balloons.* ;
import towerdefense.boards.* ;
import towerdefense.projectiles.*;
import towerdefense.strategy.*;
import towerdefense.towers.*;
import towerdefense.util.*; 


public class MonkeyDartTowerTest{ 
    private MonkeyDartTower monkeyDartTower ;
    private Position position ;
    private Board board ; 
    private Strategy strategy ; 


    @BeforeEach
    public void before(){
        this.board = new ClassicalBoard(14, 7) ;
        this.position = new Position(3, 3) ;
        this.monkeyDartTower = new MonkeyDartTower(this.position, null);
        this.strategy = new FirstOutStrategy(this.monkeyDartTower, this.board) ;
        this.monkeyDartTower.setStrategy(this.strategy);
    }


    @Test
    public void testGetCost(){
        assertEquals(200, this.monkeyDartTower.getCost());
    }

    @Test
    public void testGetRange(){
        assertEquals(100, this.monkeyDartTower.getRange());
    }

    @Test
    public void testGetCadence(){
        assertEquals(1000, this.monkeyDartTower.getCadence());
    }

    @Test
    public void testGetLastShootTime(){
        assertEquals(0, this.monkeyDartTower.getLastShootTime());
    }

    @Test
    public void testGetPosition(){
        assertEquals(this.position, this.monkeyDartTower.getPosition());
    }

    @Test
    public void testGetStrategyReturnsStrategy(){
        assertEquals(this.strategy, this.monkeyDartTower.getStrategy());
    }

    @Test
    public void testGetStrategyReturnsNullWhenThereIsNoStrategy(){
        this.monkeyDartTower.setStrategy(null);
        assertNull(this.monkeyDartTower.getStrategy());
    }


    @Test
    public void testGetProjectileReturnsProjectile(){
        assertTrue(this.monkeyDartTower.getProjectile() instanceof DartProjectile );
    }

    @Test
    public void testHasInfiniteRangeReturnsFalse(){
        assertFalse(this.monkeyDartTower.hasInfiniteRange()) ;
    }


    @Test
    public void testCanShootReturnsTrue(){
        assertTrue(this.monkeyDartTower.canShoot(1300)) ;
    }


    @Test
    public void testCanShootReturnsFalse(){
        assertFalse(this.monkeyDartTower.canShoot(200)) ;
    }


    @Test
    public void testShootOnCumulusBalloon(){

        Balloon balloon = new CumulusBalloon(this.board.getPathOfIndex(0));
        this.monkeyDartTower.shoot(balloon);
        assertEquals(balloon.getDefaultLife() - this.monkeyDartTower.getProjectile().getDamage(), balloon.getLife()) ;
    }


    @Test
    public void testShootOnStratusBalloon(){
    
        Balloon balloon = new StratusBalloon(this.board.getPathOfIndex(0));
        this.monkeyDartTower.shoot(balloon);
        assertEquals(balloon.getDefaultLife() - this.monkeyDartTower.getProjectile().getDamage(), balloon.getLife()) ;
    }


    @Test
    public void testShootOnZephyrBalloon(){
        
        Balloon balloon = new ZephyrBalloon(this.board.getPathOfIndex(0));
        this.monkeyDartTower.shoot(balloon);
        assertEquals(balloon.getDefaultLife() - this.monkeyDartTower.getProjectile().getDamage(), balloon.getLife()) ;
    }

    
}