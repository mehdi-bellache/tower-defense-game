package towerdefense.player.actions ;

import towerdefense.boards.Board;
import towerdefense.player.Player ;

/** class for SellTowerAction that implements PlayerAction
 * 
 * @see PlayerAction
 */
public class SellTowerAction implements PlayerAction {

    /**
     * This method starts the action.
     * 
     * @param player The player who spends money or gains money.
     * @param board  The board where we add or remove towers.
     */
    @Override
    public void action(Player player, Board board){
        if (this.towerToSell == null) return;
        int refund = (int) (this.towerToSell.getCost() * 0.5);
        player.gainMoney(refund);
        board.getActiveUpgradableTowers().remove(this.towerToSell);
        System.out.println("Sale successful : +" + refund + " gold.");

    }
    
}
