package towerdefense.filter ;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;

import towerdefense.towers.tools.evolutions.statmodifier.* ;

import java.util.List;
import java.util.ArrayList;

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