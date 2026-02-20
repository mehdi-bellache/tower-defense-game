package towerdefense.towers.singletarget ;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

import towerdefense.balloons.* ;
import towerdefense.boards.* ;
import towerdefense.projectiles.*;
import towerdefense.strategy.*;
import towerdefense.towers.*;
import towerdefense.util.*; 


public class NeedleTowerTest{ 
    private NeedleTower needleTower ;
    private Position position ;
    private Board board ; 
    private Strategy strategy ; 


    @BeforeEach
    public void before(){
        this.board = new ClassicalBoard(14, 7) ;
        this.position = new Position(3, 3) ;
        this.needleTower = new NeedleTower(this.position, null);
        this.strategy = new FirstOutStrategy(this.needleTower, this.board) ;
        this.needleTower.setStrategy(this.strategy);
    }


    @Test
    public void testGetCost(){
        assertEquals(350, this.needleTower.getCost());
    }

    @Test
    public void testGetRange(){
        assertEquals(80, this.needleTower.getRange());
    }

    @Test
    public void testGetCadence(){
        assertEquals(1200, this.needleTower.getCadence());
    }

    @Test
    public void testGetLastShootTime(){
        assertEquals(0, this.needleTower.getLastShootTime());
    }

    @Test
    public void testGetPosition(){
        assertEquals(this.position, this.needleTower.getPosition());
    }

    @Test
    public void testGetStrategyReturnsStrategy(){
        assertEquals(this.strategy, this.needleTower.getStrategy());
    }

    @Test
    public void testGetStrategyReturnsNullWhenThereIsNoStrategy(){
        this.needleTower.setStrategy(null);
        assertNull(this.needleTower.getStrategy());
    }


    @Test
    public void testGetProjectileReturnsProjectile(){
        assertTrue(this.needleTower.getProjectile() instanceof NeedleProjectile );
    }

    @Test
    public void testHasInfiniteRangeReturnsFalse(){
        assertFalse(this.needleTower.hasInfiniteRange()) ;
    }


    @Test
    public void testCanShootReturnsTrue(){
        assertTrue(this.needleTower.canShoot(1300)) ;
    }


    @Test
    public void testCanShootReturnsFalse(){
        assertFalse(this.needleTower.canShoot(200)) ;
    }


    @Test
    public void testShootOnCumulusBalloon(){

        Balloon balloon = new CumulusBalloon(this.board.getPathOfIndex(0));
        this.needleTower.shoot(balloon);
        assertEquals(balloon.getDefaultLife() - this.needleTower.getProjectile().getDamage(), balloon.getLife()) ;
    }


    @Test
    public void testShootOnStratusBalloon(){
    
        Balloon balloon = new StratusBalloon(this.board.getPathOfIndex(0));
        this.needleTower.shoot(balloon);
        assertEquals(balloon.getDefaultLife() - this.needleTower.getProjectile().getDamage(), balloon.getLife()) ;
    }


    @Test
    public void testShootOnZephyrBalloon(){
        
        Balloon balloon = new ZephyrBalloon(this.board.getPathOfIndex(0));
        this.needleTower.shoot(balloon);
        assertEquals(balloon.getDefaultLife() - this.needleTower.getProjectile().getDamage(), balloon.getLife()) ;
    }

    
}