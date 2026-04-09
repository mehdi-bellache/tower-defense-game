package towerdefense.player.actions ;

import java.util.List;
import towerdefense.boards.Board;
import towerdefense.listchooser.InteractiveListChooser;
import towerdefense.listchooser.ListChooser;
import towerdefense.listchooser.RandomListChooser;
import towerdefense.player.Player ;
import towerdefense.towers.tools.evolutions.Upgradeable;
import towerdefense.towers.tools.evolutions.statmodifier.StatModifier;

/** class for SellUpgradeAction that implements PlayerAction
 * 
 * @see PlayerAction
 */
public class SellUpgradeAction implements PlayerAction {

    /**
     * The ListChooser used to select an upgradeable tower from a list. It can be interactive (user chooses) or  random  
     */
    private ListChooser<Upgradeable> upgradeableChooser ; 

    /**
     * The ListChooser used to select an upgrade from a list. It can be interactive (user chooses) or  random  
     */
    private ListChooser<StatModifier> statModifierChooser ; 


    /**
     * Constructor for selling an upgrade.
     * 
     * @param upgradeableChooser the ListChooser used to choose which tower that has an upgrade 
     * @param statModifierChooser the ListChooser used to choose which upgrade to sell 
     */
    public SellUpgradeAction(ListChooser<Upgradeable> upgradeableChooser, ListChooser<StatModifier> statModifierChooser){
        this.upgradeableChooser = upgradeableChooser ; 
        this.statModifierChooser = statModifierChooser ; 
    };

    /**
     * This method starts the action.
     * 
     * @param player The player who spends money or gains money.
     * @param board  The board where we add or remove towers.
     */
    @Override
    public void action(Player player, Board board){
        List<Upgradeable> upgradableTowers = board.getActiveUpgradableTowers();
        if (upgradableTowers.isEmpty()) {
            System.out.println("No upgradable towers on the board!");
            return;
        }
        Upgradeable selectedTower = this.upgradeableChooser.choose("From which tower do you want to sell an upgrade?", upgradableTowers);
        if (selectedTower == null) return;
        List<StatModifier> upgrades = selectedTower.getActiveUpgrades();
        if (upgrades.isEmpty()) {
            System.out.println("This tower has no upgrades to sell!");
            return;
        }
        StatModifier choice = statModifierChooser.choose("Which upgrade to sell?", upgrades);
        if (choice != null) {
            player.sellUpgrade(selectedTower, choice);
        }
    }
    
}
