package towerdefense.towers.evolutions;



import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;


public class StatModifierTest {

    private StatModifier statModifier ; 


    @BeforeEach
    public void before(){
        this.statModifier = new StatModifier("range", 25, true, 100) ;
    }

    @Test
    public void testGetStatName() {
        assertEquals("range", this.statModifier.getStatName());
    }

    @Test
    public void testGetValue() {
        assertEquals(25, this.statModifier.getValue());
    }

    @Test
    public void testIsMultiplierReturnsTrue() {
        assertTrue(this.statModifier.isMultiplier());
    }

    @Test
    public void testGetCost() {
        assertEquals(100, this.statModifier.getCost());
    }
}