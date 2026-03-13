/*package towerdefense.towers.evolutions.statmodifier;



import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;


public class StatModifierTest {

    private StatModifier statModifier ; 


    @BeforeEach
    public void before(){
        this.rangeStatModifier = new RangeStatModifier("range", 25, false, 100) ;
        this.powerStatModifier = new PowerStatModifier("power", 1, false, 250) ;
        this.cadenceAtatModifier = new CadenceStatModifier("cadence", 25, false, 150) ;
    }

    @Test
    public void testGetStatName() {
        assertEquals("range", this.rangestatModifier.getStatName());
        assertEquals("power", this.powerstatModifier.getStatName());
        assertEquals("cadence", this.cadenceStatModifier.getStatName());
    }

    @Test
    public void testGetValue() {
        assertEquals(25, this.rangeStatModifier.getValue());
        assertEquals(1, this.powerStatModifier.getValue());
        assertEquals(25, this.cadenceStatModifier.getValue());
    }

    @Test
    public void testIsMultiplierReturnsFalse() {
        assertFalse(this.rangeStatModifier.isMultiplier());
        assertFalse(this.powerStatModifier.isMultiplier());
        assertFalse(this.cadenceStatModifier.isMultiplier());
    }

    @Test
    public void testGetCost() {
        assertEquals(100, this.rangeStatModifier.getCost());
        assertEquals(250, this.powerStatModifier.getCost());
        assertEquals(150, this.cadenceStatModifier.getCost());
    }
}*/