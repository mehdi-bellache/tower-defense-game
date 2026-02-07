package towerdefense.towers.singletarget ;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

import towerdefense.balloons.* ;
// import towerdefense.projectiles.*;
// import towerdefense.strategy.*;
import towerdefense.towers.*;
import towerdefense.util.*; 


public class MonkeyNeedleTowerTest{
    private MonkeyNeedleTower MonkeyNeedleTower ;
    private Position position ;


    @BeforeEach
    public void before(){
        this.position = new Position(3, 3) ;
        this.MonkeyNeedleTower = new MonkeyNeedleTower(this.position);
    }

    @Test
    public void testGetCost(){
        assertEquals(350, this.MonkeyNeedleTower.getCost());
    }

    @Test
    public void testGetRange(){
        assertEquals(80, this.MonkeyNeedleTower.getRange());
    }

    @Test
    public void testGetCadence(){
        assertEquals(1200, this.MonkeyNeedleTower.getCadence());
    }

    @Test
    public void testGetLastShootTime(){
        assertEquals(0, this.MonkeyNeedleTower.getLastShootTime());
    }

    @Test
    public void testGetPosition(){
        assertEquals(this.position, this.MonkeyNeedleTower.getPosition());
    }

}