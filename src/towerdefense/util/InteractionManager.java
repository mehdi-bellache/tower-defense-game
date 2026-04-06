package towerdefense.util;

import java.util.ArrayList;
import java.util.List;

import towerdefense.boards.Board;
import towerdefense.player.Player;
import towerdefense.player.actions.BuyTowerAction;
import towerdefense.player.actions.BuyUpgradeAction;
import towerdefense.player.actions.PlayerAction;
import towerdefense.player.actions.QuitAction;
import towerdefense.player.actions.SellTowerAction;
import towerdefense.player.actions.SellUpgradeAction;
import towerdefense.util.listchooser.ListChooser;

public class InteractionManager {
    /* attribut for the list chooser with the actions */
    private ListChooser<PlayerAction> chooser;
    /* attribut for the list to initialise player actions */
    private List<PlayerAction> availableActions;

    /**
     * constructor with the actions
     * @param chooser the ListChooser we want to use to manager player choices
     */

    public InteractionManager(ListChooser<PlayerAction> chooser){
        this.chooser = chooser;
        this.availableActions = new ArrayList<>();
        this.availableActions.add(new BuyTowerAction());
        this.availableActions.add(new BuyUpgradeAction());
        this.availableActions.add(new SellTowerAction());
        this.availableActions.add(new SellUpgradeAction());
        this.availableActions.add(new QuitAction());
    }

    /**
     * manages the phase of interaction before each round
     * @param player the current player
     * @param board the current board being played on
     */
    public void managePreparationPhase(Player player, Board board) {
        boolean inMenu = true;

        while (inMenu) {
            board.visualDisplay(); 
            PlayerAction choice = chooser.choose("Action ?", availableActions);
            inMenu = choice.action(player, board);
        }
    }
}
