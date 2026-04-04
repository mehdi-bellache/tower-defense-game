package towerdefense.filter ; 

import java.util.List ;
import java.util.ArrayList ;

import towerdefense.player.actions.* ;
import towerdefense.towers.tools.evolutions.statmodifier.* ;

/** Filter used to keep only upgrades the player can afford. */
public class BuyUpgradeFilter {

    /** A contructor that Creates a new BuyUpgradeFilter Object. */
    public BuyUpgradeFilter(){};

    /**
     * Returns only the upgrades that cost less or equal to the player's money.
     *
     * @param availableMoney player's money
     * @param availableUpgrades list of upgrades
     * 
     * @return list of affordable upgrades
     */
    public List<StatModifier> filter(double availableMoney, List<StatModifier> availableUpgrades) {

        List<StatModifier> affordableUpgrades = new ArrayList<>();

        for (StatModifier upgrade : availableUpgrades) {
            if (upgrade.getCost() <= availableMoney) {
                affordableUpgrades.add(upgrade);
            }
        }

        return affordableUpgrades;
    }
}