package towerdefense;

import java.util.List;

import towerdefense.boards.Board;
import towerdefense.player.Player;
import towerdefense.listchooser.ListChooser;
import towerdefense.listchooser.RandomListChooser;
import towerdefense.player.actions.PlayerAction;
import towerdefense.player.actions.BuyTowerAction;
import towerdefense.player.actions.SellTowerAction;
import towerdefense.player.actions.BuyUpgradeAction;
import towerdefense.player.actions.SellUpgradeAction;

/**
 * Wrapper class for managing bot interactions
 */
public class Wrapper {
    
    /* attribut for the list chooser with all the player actions */
    private ListChooser<PlayerAction> actionChooser;
    
    /* attribut for the possible actions by the player */
    private List<PlayerAction> possibleActions;



    /**
     * Constructor for simulation bot actions
     */
    public Wrapper() {
        this.actionChooser = new RandomListChooser<>();
        this.initActions();
    }

    /**
     * Initialize all of the possible actions by the bot
     */
    private void initActions() {
        this.possibleActions = List.of(
            new BuyTowerAction(),
            new SellTowerAction(),
            new BuyUpgradeAction(),
            new SellUpgradeAction()
        );
    }

    /**
     * Simulate bot actions
     * @param player the bot or (could be player if the actionChooser is different)
     * @param board the board being played on
     */
    public void simulateAction(Player player, Board board) {
        PlayerAction chosenAction = actionChooser.choose("--- BOT CHOICE : ? ---", possibleActions);
        if (chosenAction != null) {
            chosenAction.action(player, board);
        } else {
            System.out.println("End of the Round (No possible actions).");
        }
    }
}