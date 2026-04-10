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
     * @param player The player on whom the action will be played
     * @param board  The board on which the action will be played
     */
    public void action(Player player, Board board);

    /**
     * Checks if the action is feasible.
     * This method determines whether or not the action is displayed in the main menu.
     * @return <code>True</code> if the action is feasible given the game conditions, <code>False</code> otherwise
     */
    public boolean isFeasible(Player player, Board board);
    
}
