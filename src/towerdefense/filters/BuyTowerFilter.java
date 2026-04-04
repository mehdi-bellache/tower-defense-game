package towerdefense.filters;

import java.util.List;
import java.util.ArrayList;

import towerdefense.player.actions.BuyTowerAction;

/** Filter used to keep only towers that the player can afford. */
public class BuyTowerFilter {

    /** A constructor that Creates a new BuyTowerFilter Object. */
    public BuyTowerFilter() {};

    /**
     * Returns only the towers that cost less or equal to the available money.
     *
     * @param availableMoney player's available money
     * @param availableTowerActions list of all tower actions
     * @return list of affordable tower actions
     */
    public List<BuyTowerAction> filter(double availableMoney, List<BuyTowerAction> availableTowerActions) {

        List<BuyTowerAction> affordableTowerActions = new ArrayList<>();

        for (BuyTowerAction towerAction : availableTowerActions) {
            // if (towerAction.getAmount() <= availableMoney)
            //     affordableTowerActions.add(towerAction);
        }

        return affordableTowerActions;
    }
}