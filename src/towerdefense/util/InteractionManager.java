package towerdefense.util;

import java.util.*;

import towerdefense.boards.Board;
import towerdefense.player.Player;
import towerdefense.player.actions.*;
import towerdefense.towers.Tower;
import towerdefense.towers.specs.TowerSpec;
import towerdefense.towers.tools.TowerManager;
import towerdefense.towers.tools.evolutions.Upgradeable;
import towerdefense.towers.tools.evolutions.statmodifier.StatModifier;
import towerdefense.towers.tools.generator.TowerGenerator;
import towerdefense.util.listchooser.*;

/**
 * The Interaction Manager manages the display of the "main menu" and calls up the "submenus," whether they are interactive or not.
 */
public class InteractionManager {
    /* attribut for the list to initialise player actions */
    private List<PlayerAction> availableActions;
    /** Stores the recipes of all towers that the player can buy. */
    private TowerManager towerManager ;


    /**
     * constructor with the actions
     * 
     * @param board the game board
     * @param player the player who is interacting
     * @param generator the tower generator used for this game
     * @param isRandom wether a bot who going to play or with user interactions. 
     */
    public InteractionManager(Board board, Player player, TowerGenerator generator, Boolean isRandom){
        this.towerManager = new TowerManager(generator, player, board);

        this.availableActions = new ArrayList<>();   
    }

    /**
     * Initialize the list of possible actions.
     * 
     * DEV PURPOSE : Can be overridden in a subclass to modify the list of possible actions.
     * 
     * @param isRandom make the decisions random or not. If isRandom is True, the choices will be random; otherwise, they will be interactive.
     */
    protected void initAvailableActions(boolean isRandom){
        // BuyTowerAction ListChooser
        ListChooser<TowerSpec> towerSpecLC ;
        boolean isRandomMode ;
        // BuyUpgrade / SellUpgrade ListChooser
        ListChooser<Upgradeable> upgradeableTowerLC;
        ListChooser<StatModifier> upgradeLC;
        //SellTower ListChooser
        ListChooser<Tower> towerLC; 

        if(isRandom){
            towerSpecLC = new RandomListChooser<>();
            upgradeableTowerLC = new RandomListChooser<>();
            upgradeLC = new RandomListChooser<>();
            towerLC = new RandomListChooser<>();
            isRandomMode = true ; 

        }
        else{
            towerSpecLC = new InteractiveListChooser<>();
            upgradeableTowerLC = new InteractiveListChooser<>();
            upgradeLC = new InteractiveListChooser<>();
            towerLC = new InteractiveListChooser<>();
            isRandomMode = false ; 
        }

        this.availableActions.add(new BuyTowerAction(this.towerManager, towerSpecLC, isRandomMode));
        this.availableActions.add(new BuyUpgradeAction(upgradeableTowerLC,upgradeLC));
        this.availableActions.add(new SellTowerAction(towerLC, this.towerManager));
        this.availableActions.add(new SellUpgradeAction(upgradeableTowerLC,upgradeLC, this.towerManager));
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