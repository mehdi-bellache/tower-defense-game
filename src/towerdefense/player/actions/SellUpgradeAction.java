package towerdefense.player.actions ;

import java.util.List;

import towerdefense.boards.Board;
import towerdefense.listchooser.ListChooser;
import towerdefense.player.Player ;
import towerdefense.towers.tools.evolutions.Upgradeable;
import towerdefense.towers.tools.evolutions.statmodifier.StatModifier;

/** class for SellUpgradeAction that implements PlayerAction
 * 
 * @see PlayerAction
 */
public class SellUpgradeAction implements PlayerAction {

    /**The tower from which we want to remove an upgrade. */
    private Upgradeable tower;
    /**The system used to let the player pick an upgrade. */
    private ListChooser<StatModifier> chooser;


    /**
     * Constructor for selling an upgrade.
     * @param tower The tower from which we want to remove an upgrade.
     * @param chooser The system used to let the player pick an upgrade.
     */
    public SellUpgradeAction(Upgradeable tower, ListChooser<StatModifier> chooser) {
        this.tower = tower;
        this.chooser = chooser;
    }

    /**
     * This method starts the action.
     * 
     * @param player The player who spends money or gains money.
     * @param board  The board where we add or remove towers.
     */
    @Override
    public void action(Player player, Board board){

        List<StatModifier> upgrades = tower.getActiveUpgrades();
        if (upgrades.isEmpty()) {
            System.out.println("This tower has no upgrades to sell!");
            return; 
        }
        StatModifier choice = this.chooser.choose("Which upgrade to sell?", upgrades);
        if (choice != null) {
            int moneyBack = (int) (choice.getCost() * 0.5);
            tower.removeUpgrade(choice);
            player.gainMoney(moneyBack);
            System.out.println("Upgrade removed. You got " + moneyBack + "$ back.");
        }
    };
    
}
