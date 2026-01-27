package towerdefense.ballons;

import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

import towerdefense.balloons.*;
import towerdefense.cell.*;
import towerdefense.util.*;
;

/**Test class for Balloon */
public class  BalloonTest{

    private  Balloon balloon;
    private List<Cell> trajectory;

    /**
     * Initializes a simple trajectory and a balloon before each test.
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
    public void testInitialCell() {
        assertEquals(trajectory.get(0), balloon.getCurrentCell());
    }

    @Test
    public void testNotDeadInitially() {
        assertFalse(balloon.isDead());
    }

    @Test
    public void testNotFinishedInitially() {
        assertFalse(balloon.isFinishedPath());
    }

    @Test
    public void testBalloonMoves() {
        balloon.update();
        assertEquals(trajectory.get(1), balloon.getCurrentCell());
    }

    @Test
    public void testFreezeEffectStopsMovement() {
        balloon.applyEffect(Effect.FREEZE);
        balloon.update();
        assertEquals(trajectory.get(0), balloon.getCurrentCell());
    }

    @Test
    public void testFinishPath() {
        balloon.update();
        balloon.update();
        assertTrue(balloon.isFinishedPath());
    }


}


