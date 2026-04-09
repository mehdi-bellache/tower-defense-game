package towerdefense.player.actions;

import java.util.List;

import towerdefense.boards.Board;
import towerdefense.player.Player;
import towerdefense.towers.tools.evolutions.Upgradeable;
import towerdefense.towers.tools.evolutions.statmodifier.StatModifier;
import towerdefense.util.listchooser.ListChooser;

/** class for BuyUpgradeAction that implements PlayerAction
 * 
 * @see PlayerAction
 */
public class BuyUpgradeAction implements PlayerAction {

    /**
     * The ListChooser used to select a tower from a list. It can be interactive (user chooses) or  random  
     */
    private ListChooser<Upgradeable> towerLC ;

    /**
     * The ListChooser used to select an upgrade from a list. It can be interactive (user chooses)or random  
     */
    private ListChooser<StatModifier> upgradeLC ;


    /***
     * Constructor to define which tower to sell.
     * 
     * @param towerLC the ListChooser used to choose which tower to sell 
     * @param upgradeLC the ListChooser used to choose which tower to sell 
     */
    public BuyUpgradeAction(ListChooser<Upgradeable> towerLC, ListChooser<StatModifier> upgradeLC){
        this.towerLC = towerLC ;
        this.upgradeLC = upgradeLC ;
    }

    /**
     * This method starts the Interactive action.                // NOTE: We need to have mb 2 types of actions : interactiveAction and randomAction
     * 
     * @param player The player who spends money or gains money.
     * @param board  The board where we add or remove towers.
     */
    @Override
    public void action(Player player, Board board){
        
        Upgradeable selectedTower = null;
        StatModifier selectedUpgrade = null;


        while(selectedUpgrade == null){

            // Select a tower
            if(!board.getActiveUpgradableTowers().isEmpty()){
                selectedTower = this.towerLC.choose("Choose a tower to upgrade:", board.getActiveUpgradableTowers()); // Need to select only towers who can still be upgrade
                if(selectedTower == null){
                    // Back to main menu
                    return ;
                }
            }
            
            List<StatModifier> purchasableUpgrade = selectedTower.getPurchasableUpgrades();

            // Select an upgrade
            if(!purchasableUpgrade.isEmpty()){
                selectedUpgrade = this.upgradeLC.choose("Choose an upgrade for this tower :", purchasableUpgrade);
            }
            else{ // Double security
                System.out.println("This tower can't be upgrade, all the upgrades were purchased.");
            }
            
        }
        // return to main menu
        return ;
    }
    
    @Override
    public String toString(){
        return "Upgrade Bought";
    }
}
