package towerdefense.filters ;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.*;

import towerdefense.towers.tools.evolutions.statmodifier.* ;

public class BuyUpgradeFilterTest {

    private BuyUpgradeFilter filter;
    private List<StatModifier> upgrades;

    @BeforeEach
    public void before() {
        filter = new BuyUpgradeFilter();

        upgrades = List.of(
            new CadenceStatModifier("cadence1", 2.5 , true, 20),
            new CadenceStatModifier("cadence2", 2.5 , true, 200),
            new CadenceStatModifier("cadence3", 2.5 , true, 60)
        );
    }

    @Test
    void testNoAffordableUpgrades() {
        List<StatModifier> result = filter.filter(10, upgrades);
        assertTrue(result.isEmpty());
    }

    @Test
    void testAllUpgradesAffordable() {
        List<StatModifier> result = filter.filter(300, upgrades);
        assertEquals(3, result.size());
    }

    @Test
    void testMixedUpgrades() {
        List<StatModifier> result = filter.filter(100, upgrades);
        assertEquals(2, result.size());
    }
}