package towerdefense.player.actions ;

import java.util.List;

import towerdefense.boards.Board;
import towerdefense.listchooser.InteractiveListChooser;
import towerdefense.listchooser.ListChooser;
import towerdefense.player.Player ;
import  towerdefense.towers.Tower;

/** class for SellTowerAction that implements PlayerAction
 * 
 * @see PlayerAction
 */
public class SellTowerAction implements PlayerAction {


    /***
     * Constructor to define which tower to sell.
     * 
     */
    public SellTowerAction(){};

    /**
     * This method starts the action.
     * 
     * @param player The player who spends money or gains money.
     * @param board  The board where we add or remove towers.
     * @return boolean depending on the action to stay in the menu or not
     */
    @Override
    public boolean action(Player player, Board board){

        List<Tower> towers = board.getAllActiveTowers();
        ListChooser<Tower> chooser = new InteractiveListChooser<>();
        Tower selected = chooser.choose("Select a tower to sell:", towers);
        if (selected != null) {
            int refund = (int) (selected.getCost() * 0.5);
            player.gainMoney(refund);
            board.getAllActiveTowers().remove(selected);
            System.out.println("Sale successful : +" + refund + " gold.");
        
        }
        return true;
}
    
}
