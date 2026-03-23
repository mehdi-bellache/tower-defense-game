package towerdefense.player;

import towerdefense.boards.Board;

/**
 * This interface is for actions in the game.
 * It helps to buy, sell, or upgrade towers.
 * 
 */
public interface  PlayerAction {

    void action(Player player, Board board);
    
}
