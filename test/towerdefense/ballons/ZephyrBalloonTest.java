package towerdefense.ballons;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

import towerdefense.balloons.*;
import towerdefense.cell.*;
import towerdefense.util.*;

/**
 * Tests specific to the CumulusBalloon type.
 */
public class ZephyrBalloonTest {
    private ZephyrBalloon balloon;
    private  List<Cell> trajectory ;

    /**
     * Initializes a simple trajectory and a Cumulus balloon before each test.
     */
    @BeforeEach
    public void before(){
        trajectory = new ArrayList<>();
        trajectory.add(new Cell(new Position(0, 0)));
        trajectory.add(new Cell(new Position(0, 1)));
        trajectory.add(new Cell(new Position(0, 2)));

        balloon = new ZephyrBalloon(trajectory);
    }

    @Test
    public void testInitialLife() {
        assertEquals(0.8,  balloon.getLife());
    }
    @Test
    public  void testSpeed(){
        assertEquals(1.5, balloon.getSpeed());
    }
    
}


