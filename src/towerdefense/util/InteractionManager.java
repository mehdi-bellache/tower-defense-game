package towerdefense.util;

import java.util.ArrayList;
import java.util.List;

import towerdefense.boards.Board;
import towerdefense.filters.BuyTowerFilter ;
import towerdefense.filters.BuyUpgradeFilter ;
import towerdefense.listchooser.ListChooser;
import towerdefense.player.Player;
import towerdefense.player.actions.BuyTowerAction;
import towerdefense.player.actions.BuyUpgradeAction;
import towerdefense.player.actions.PlayerAction;
import towerdefense.player.actions.QuitAction;
import towerdefense.player.actions.SellTowerAction;
import towerdefense.player.actions.SellUpgradeAction;


public class InteractionManager {
    /* attribut for the list chooser with the actions */
    private ListChooser<PlayerAction> chooser;
    /** All buy tower actions before filtering by player state. */ 
    private List<PlayerAction> buyTowerActionsPool;
    /** Filter used to keep only the tower actions the player can afford */
    private BuyTowerFilter buyTowerFilter ;

    /**
     * constructor with the actions
     * @param chooser the ListChooser we want to use to manager player choices
     */
    public InteractionManager(ListChooser<PlayerAction> chooser){
        this.chooser = chooser;

        // Should be uncommented after adding the classes(BuyFreezeTowerAction ...) 

        this.buyTowerActionsPool = new ArrayList<>() ;
        // this.buyTowerActionsPool.add(new BuyFreezeTowerAction());
        // this.buyTowerActionsPool.add(new BuySlowTowerAction());
        // this.buyTowerActionsPool.add(new BuyBombTowerAction());
        // this.buyTowerActionsPool.add(new BuyGorrillaTowerAction());
        // this.buyTowerActionsPool.add(new BuyMonkeyDartTowerAction());
        // this.buyTowerActionsPool.add(new BuyNeedleTowerAction());
        // this.buyTowerActionsPool.add(new BuySniperMonkeyTowerAction());

        this.buyTowerFilter = new BuyTowerFilter() ;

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

            List<PlayerAction> availableActions = new ArrayList<>(List.of(
                new BuyUpgradeAction(),
                new SellTowerAction(),
                new SellUpgradeAction(),
                new QuitAction() 
            ));

            // Should be uncommented after adding the classes(BuyFreezeTowerAction ...) 

            // List<PlayerAction> filteredBuyTowerActions  = this.buyTowerFilter.filter(player.getMoney(), buyTowerActionsPool  );

            // if( filteredBuyTowerActions != null){
            //     availableActions.addAll(filteredBuyTowerActions) ;
            // }

            PlayerAction choice = chooser.choose("Action ?", availableActions);
            inMenu = choice.action(player, board);
        }
    }
}