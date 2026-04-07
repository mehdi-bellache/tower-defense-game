package towerdefense.player.actions;

import java.util.List;

import towerdefense.boards.Board;
import towerdefense.filters.StillUpgreadableTowerFilter;
import towerdefense.player.Player;
import towerdefense.towers.tools.evolutions.Upgradeable;
import towerdefense.towers.tools.evolutions.statmodifier.StatModifier;
import towerdefense.util.listchooser.InteractiveListChooser;

/** class for BuyUpgradeAction that implements PlayerAction
 * 
 * @see PlayerAction
 */
public class BuyUpgradeAction implements PlayerAction {

    private final InteractiveListChooser<Upgradeable> towerILC = new InteractiveListChooser<>();
    private final InteractiveListChooser<StatModifier> upgradeILC = new InteractiveListChooser<>();
    private final StillUpgreadableTowerFilter upgreadableTowerFilter = new StillUpgreadableTowerFilter();
    private Board board;

    public BuyUpgradeAction(Board board){
        this.board = board;
    }

    /**
     * This method starts the Interactive action.                // NOTE: We need to have mb 2 types of actions : interactiveAction and randomAction
     * 
     * @param player The player who spends money or gains money.
     * @param board  The board where we add or remove towers. // CAN BE REMOVED ? 
     * @return boolean depending on the action to stay in the menu or not
     */
    @Override
    public boolean action(Player player, Board board){
        
        Upgradeable selectedTower = null;
        StatModifier selectedUpgrade = null;

        List<Upgradeable> upgradeableTowers = upgreadableTowerFilter.filter(this.board.getActiveUpgradableTowers());
        for(Upgradeable tower: upgradeableTowers){
            
        }

        while(selectedUpgrade == null){

            // Select a tower
            if(!this.board.getActiveUpgradableTowers().isEmpty()){
                selectedTower = towerILC.choose("Choose a tower to upgrade:", upgradeableTowers);
                if(selectedTower == null){
                    // Back to main menu
                    return true;
                }
            }
            
            List<StatModifier> purchasableUpgrade = selectedTower.getPurchasableUpgrades();

            // Select an upgrade
            if(!purchasableUpgrade.isEmpty()){
                selectedUpgrade = upgradeILC.choose("Choose an upgrade for this tower :", purchasableUpgrade);
            }
            else{ // Double security
                System.out.println("This tower can't be upgrade, all the upgrades were purchased.");
            }
            
        }
        return true;
    }
    
    
}
