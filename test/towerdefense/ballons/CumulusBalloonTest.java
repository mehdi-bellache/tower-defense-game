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
public class CumulusBalloonTest {
    private CumulusBalloon balloon;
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

        balloon = new CumulusBalloon(trajectory);
    }

    @Test
    public void testInitialLife() {
        assertEquals(1.0,  balloon.getLife());
    }
    @Test
    public  void testSpeed(){
        assertEquals(1.0, balloon.getSpeed());
    }
    
}
