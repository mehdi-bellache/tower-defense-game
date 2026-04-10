package towerdefense.filters;

import towerdefense.boards.Board;
import towerdefense.player.Player;
import towerdefense.player.actions.PlayerAction;

/**
 * Class allowing filtering of actions based on whether they are feasible for the player in the current state of the game or not.
 */
public class ActionsFilter extends FiltersTools<PlayerAction>{

    /** The board on which the action takes place */
    private Board board;

    /** 
     * A constructor that creates a new ActionsFilter Object. 
     * @param player the player whose information will affect the filter's response
     * @param board  the selected board on which the actions take place. (Note: This must be the same board as the one defined for the Interaction Manager)
    */
    public ActionsFilter(Player player,Board board){
        super(player);
        this.board = board;
    };

    /**
     * Returns only the towers that cost less or equal to the available money.
     *
     * @param tower the given tower to check with the player's wallet
     * 
     * @return True only if the given tower costs less or equal to the player's money.
     */
    @Override
    public boolean matches(PlayerAction action) {
        return action.isFeasible(this.player, this.board);
    }
}