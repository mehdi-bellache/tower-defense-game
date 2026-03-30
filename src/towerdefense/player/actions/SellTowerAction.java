package towerdefense.player.actions ;

import towerdefense.boards.Board;
import towerdefense.player.Player ;
import  towerdefense.towers.Tower;

/** class for SellTowerAction that implements PlayerAction
 * 
 * @see PlayerAction
 */
public class SellTowerAction implements PlayerAction {
    
    /**The tower selected by the player*/
    private Tower tower;

    /***
     * Constructor to define which tower to sell.
     * @param tower The tower selected by the player.
     */
    public SellTowerAction(Tower tower){
        this.tower = tower;
    }

    /**
     * This method starts the action.
     * 
     * @param player The player who spends money or gains money.
     * @param board  The board where we add or remove towers.
     */
    @Override
    public void action(Player player, Board board){
        if (this.tower == null) return;
        int refund = (int) (this.tower.getCost() * 0.5);
        player.gainMoney(refund);
        board.getAllActiveTowers().remove(this.tower);
        System.out.println("Sale successful : +" + refund + " gold.");

    }
    
}
