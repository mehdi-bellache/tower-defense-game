package towerdefense.player.actions ;

import towerdefense.boards.Board;
import towerdefense.player.Player ;

/**
 * This interface is for actions in the game.
 * It helps to buy, sell, or upgrade towers.
 * 
 */
public interface PlayerAction {

    /**
     * This method starts the action.
     * 
     * @param player The player who spends money or gains money.
     * @param board  The board where we add or remove towers.
     * @return boolean depending on the action to stay in the menu or not
     */
    public boolean action(Player player, Board board);
    
}
