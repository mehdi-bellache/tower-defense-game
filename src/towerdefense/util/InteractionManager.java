package towerdefense.util;

import java.util.*;

import towerdefense.boards.Board;
import towerdefense.player.Player;
import towerdefense.player.actions.*;
import towerdefense.towers.tools.TowerManager;
import towerdefense.towers.tools.generator.TowerGenerator;
import towerdefense.util.listchooser.ListChooser;


public class InteractionManager {
    /* attribut for the list chooser with the actions */
    private ListChooser<PlayerAction> chooser;
    /* attribut for the list to initialise player actions */
    private List<PlayerAction> availableActions;
    /** Stores the recipes of all towers that the player can buy. */
    private TowerManager towerManager ;

    /**
     * constructor with the actions
     * @param chooser the ListChooser we want to use to manager player choices
     */

    /**
     * constructor with the actions
     * @param chooser the ListChooser we want to use to manager player choices
     * @param board the game board
     * @param player the player who is interacting
     * @param generator the tower generator used for this game
     */
    public InteractionManager(ListChooser<PlayerAction> chooser,Board board, Player player, TowerGenerator generator){
        this.chooser = chooser;
        this.towerManager = new TowerManager(generator, player, board);

        this.availableActions = new ArrayList<>();
        this.availableActions.add(new BuyTowerAction(this.towerManager));
        this.availableActions.add(new BuyUpgradeAction(board));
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
        //boolean inMenu = true;
        /* 
        while (inMenu) {
            board.visualDisplay(); 

            List<PlayerAction> availableActions = new ArrayList<>(List.of(
                new BuyUpgradeAction(),
                new SellTowerAction(),
                new SellUpgradeAction()
            ));

            // Should be uncommented after adding the classes(BuyFreezeTowerAction ...) 

            // List<PlayerAction> filteredBuyTowerActions  = this.buyTowerFilter.filter(player.getMoney(), buyTowerActionsPool  );

            // if( filteredBuyTowerActions != null){
            //     availableActions.addAll(filteredBuyTowerActions) ;
            // }

            PlayerAction choice = chooser.choose("Action ?", availableActions);
            //inMenu = choice.action(player, board);
        }*/
    }
}