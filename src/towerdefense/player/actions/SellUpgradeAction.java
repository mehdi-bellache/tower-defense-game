package towerdefense.player.actions ;

import java.util.List;

import towerdefense.boards.Board;
import towerdefense.listchooser.InteractiveListChooser;
import towerdefense.listchooser.ListChooser;
import towerdefense.player.Player ;
import towerdefense.towers.tools.evolutions.Upgradeable;
import towerdefense.towers.tools.evolutions.statmodifier.StatModifier;

/** class for SellUpgradeAction that implements PlayerAction
 * 
 * @see PlayerAction
 */
public class SellUpgradeAction implements PlayerAction {

    /**
     * Constructor for selling an upgrade.
     * 
     */
    public SellUpgradeAction() {};

    /**
     * This method starts the action.
     * 
     * @param player The player who spends money or gains money.
     * @param board  The board where we add or remove towers.
     * @return boolean depending on the action to stay in the menu or not
     */
    @Override
    public boolean action(Player player, Board board){
        List<Upgradeable> upgradableTowers = board.getActiveUpgradableTowers();
        if (upgradableTowers.isEmpty()) {
            System.out.println("No upgradable towers on the board!");
            return true;
        }
        ListChooser<Upgradeable> towerChooser = new InteractiveListChooser<>();
        Upgradeable selectedTower = towerChooser.choose("From which tower do you want to sell an upgrade?", upgradableTowers);
        if (selectedTower == null) return true;
        List<StatModifier> upgrades = selectedTower.getActiveUpgrades();
        if (upgrades.isEmpty()) {
            System.out.println("This tower has no upgrades to sell!");
            return true; 
        }
        ListChooser<StatModifier> upgradeChooser = new InteractiveListChooser<>();
        StatModifier choice = upgradeChooser.choose("Which upgrade to sell?", upgrades);
        if (choice != null) {
            int moneyBack = (int) (choice.getCost() * 0.5);
            selectedTower.removeUpgrade(choice);
            player.gainMoney(moneyBack);
            System.out.println("Upgrade removed. You got " + moneyBack + "$ back.");
        }
        return true;
    }
    
}
