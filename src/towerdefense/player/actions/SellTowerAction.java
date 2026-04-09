package towerdefense.player.actions ;

import java.util.List;
import towerdefense.boards.Board;
import towerdefense.listchooser.InteractiveListChooser;
import towerdefense.listchooser.ListChooser;
import towerdefense.listchooser.RandomListChooser;
import towerdefense.player.Player ;
import  towerdefense.towers.Tower;

/** class for SellTowerAction that implements PlayerAction
 * 
 * @see PlayerAction
 */
public class SellTowerAction implements PlayerAction {


    /**
     * The ListChooser used to select a tower from a list. It can be interactive (user chooses) or  random  
     */
    private ListChooser<Tower> towerListChooser ; 


    /***
     * Constructor to define which tower to sell.
     * 
     * @param listChooser the ListChooser used to choose which tower to sell 
     */
    public SellTowerAction(ListChooser<Tower> listChooser){
        this.towerListChooser = listChooser ; 
    }

    /**
     * This method starts the action.
     * 
     * @param player The player who spends money or gains money.
     * @param board  The board where we add or remove towers.
     */
    @Override
    public void action(Player player, Board board){

        List<Tower> towers = board.getAllActiveTowers();
        Tower selected = this.towerListChooser.choose("Select a tower to sell:", towers);
        if (selected != null) {
            player.sellTower(board, selected);
        }
}
    
}
