package towerdefense.player.actions ;

import towerdefense.boards.Board;
import towerdefense.player.Player ;

/** class for QuitAction that implements PlayerAction
 * 
 * @see PlayerAction
 */
public class QuitAction implements PlayerAction {

    /**
     * This method starts the action.
     * 
     * @param player The player who spends money or gains money.
     * @param board  The board where we add or remove towers.
     * @return boolean depending on the action to stay in the menu or not
     */
    @Override
    public boolean action(Player player, Board board){
        return false;
    };

    @Override 
    public String toString(){
        return "Round buy Finished";
    }
    
}
