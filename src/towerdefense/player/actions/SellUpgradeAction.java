package towerdefense.player.actions ;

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

    private Upgradeable tower;
    private ListChooser<StatModifier> chooser;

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
    public void action(Player player, Board board){};
    
}
