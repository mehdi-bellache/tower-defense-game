package towerdefense.towers.multitarget ;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

import java.util.List ; 
import java.util.ArrayList ; 

import towerdefense.balloons.* ;
import towerdefense.boards.* ;
import towerdefense.projectiles.*;
import towerdefense.strategy.*;
import towerdefense.towers.*;
import towerdefense.util.*; 




public class FreezeTowerTest{ 

    private FreezeTower freezeTower ;
    private Position position ;
    private Board board ; 
    private Strategy strategy ; 


    @BeforeEach
    public void before(){
        this.board = new ClassicalBoard(14, 7) ;
        this.position = new Position(3, 3) ;
        this.freezeTower = new FreezeTower(this.position, null);
        this.strategy = new FirstOutStrategy(this.freezeTower, this.board) ;
        this.freezeTower.setStrategy(this.strategy);
    }


    @Test
    public void testGetCost(){
        assertEquals(400, this.freezeTower.getCost());
    }

    @Test
    public void testGetRange(){
        assertEquals(100, this.freezeTower.getRange());
    }

    @Test
    public void testGetCadence(){
        assertEquals(1500, this.freezeTower.getCadence());
    }

    @Test
    public void testGetLastShootTime(){
        assertEquals(0, this.freezeTower.getLastShootTime());
    }

    @Test
    public void testGetPosition(){
        assertEquals(this.position, this.freezeTower.getPosition());
    }

    @Test
    public void testGetStrategyReturnsStrategy(){
        assertEquals(this.strategy, this.freezeTower.getStrategy());
    }

    @Test
    public void testGetStrategyReturnsNullWhenThereIsNoStrategy(){
        this.freezeTower.setStrategy(null);
        assertNull(this.freezeTower.getStrategy());
    }


    @Test
    public void testGetEffect(){
        assertEquals(Effect.FREEZE, this.freezeTower.getEffect());
    }



    @Test
    public void testHasInfiniteRangeReturnsFalse(){
        assertFalse(this.freezeTower.hasInfiniteRange()) ;
    }


    @Test
    public void testCanShootReturnsTrue(){
        assertTrue(this.freezeTower.canShoot(1600)) ;
    }


    @Test
    public void testCanShootReturnsFalse(){
        assertFalse(this.freezeTower.canShoot(200)) ;
    }


    @Test
    public void testApplyEffectOnCumulusBalloons(){

        Balloon balloon = new CumulusBalloon(this.board.getPathOfIndex(0));

        List<Balloon> balloons = new ArrayList <>() ;
        balloons.add(balloon) ;

        this.freezeTower.applyEffect(balloons);

        assertEquals(Effect.FREEZE, balloon.getEffect()) ;
    }



    @Test
    public void testApplyEffectOnStratusBalloons(){

        Balloon balloon = new StratusBalloon(this.board.getPathOfIndex(0));

        List<Balloon> balloons = new ArrayList <>() ;
        balloons.add(balloon) ;

        this.freezeTower.applyEffect(balloons);

        assertEquals(Effect.FREEZE, balloon.getEffect()) ;
    }



    @Test
    public void testApplyEffectOnZephyrBalloons(){

        Balloon balloon = new ZephyrBalloon(this.board.getPathOfIndex(0));

        List<Balloon> balloons = new ArrayList <>() ;
        balloons.add(balloon) ;

        this.freezeTower.applyEffect(balloons);

        assertEquals(Effect.FREEZE, balloon.getEffect()) ;
    }



  
    
}