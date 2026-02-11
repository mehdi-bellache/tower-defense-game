package towerdefense.towers ; 

import org.junit.jupiter.api.*;
import towerdefense.strategy.Strategy;
import towerdefense.towers.singletarget.MonkeyNeedleTower;
import static org.junit.jupiter.api.Assertions.*;

/**tests the tower class */
public class TowerTest {

    privatre Tower tower;
    private Strategy strategy;
    private Position position ;

    /**
     * Test if the number of rows is correctly initialized
     */
    @BeforeEach
    public void before(){
        this.position = new Position(3, 3) ;
        this.tower =  new MonkeyNeedleTower(this.position);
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
