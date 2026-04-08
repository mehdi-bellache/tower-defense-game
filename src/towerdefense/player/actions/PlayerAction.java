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
     */
    public void action(Player player, Board board);
    
}
