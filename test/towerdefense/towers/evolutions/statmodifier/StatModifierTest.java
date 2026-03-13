package towerdefense.towers.evolutions.statmodifier;



import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;


public class StatModifierTest {

    private StatModifier rangeStatModifier ; 
    private StatModifier powerStatModifier ; 
    private StatModifier cadenceStatModifier ; 


    @BeforeEach
    public void before(){
        this.rangeStatModifier = new RangeStatModifier("range", 25, false, 100) ;
        this.powerStatModifier = new PowerStatModifier("power", 1, false, 250) ;
        this.cadenceStatModifier = new CadenceStatModifier("cadence", 25, false, 150) ;
    }

    @Test
    public void testGetStatName() {
        assertEquals("range", this.rangeStatModifier.getStatName());
        assertEquals("power", this.powerStatModifier.getStatName());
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


    @Test
    public void testGetType() {
        assertEquals("Range", this.rangeStatModifier.getType());
        assertEquals("Power", this.powerStatModifier.getType());
        assertEquals("Cadence", this.cadenceStatModifier.getType());
    }
}
