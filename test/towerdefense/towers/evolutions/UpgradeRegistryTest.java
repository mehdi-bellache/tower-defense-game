package towerdefense.towers.evolutions;


import java.util.Map ;
import java.util.HashMap ;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;


public class UpgradeRegistryTest {

    private StatModifier statModifier ;
    private UpgradeRegistry upgradeRegistry ;




    @BeforeEach
    public void before(){
        this.statModifier = new StatModifier("range", 25, false, 100) ;
        this.upgradeRegistry = new UpgradeRegistry() ;
        this.upgradeRegistry.register("range-NeedleTower", statModifier) ;
    }

    @Test
    public void testGetMod() {
        assertEquals(statModifier, this.upgradeRegistry.getMod("range-NeedleTower"));
    }

}