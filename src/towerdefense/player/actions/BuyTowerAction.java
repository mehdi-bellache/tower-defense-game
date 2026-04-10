package towerdefense.player.actions;

import java.util.List ;

import towerdefense.boards.Board;
import towerdefense.player.Player;
import towerdefense.towers.Tower;
import towerdefense.towers.specs.TowerSpec;
import towerdefense.towers.tools.TowerManager;
import towerdefense.towers.tools.generator.TowerGenerator;
import towerdefense.util.Wrapper;
import towerdefense.util.listchooser.Input;
import towerdefense.util.listchooser.InteractiveListChooser;
import towerdefense.util.listchooser.ListChooser;
import towerdefense.util.listchooser.RandomListChooser;


/**
 *  class for BuyTowerAction that implements PlayerAction
 * 
 * @see PlayerAction
 */
public class BuyTowerAction implements PlayerAction {

    /** Stores the recipes of all towers that the player can buy. */
    private TowerManager towerManager ;

    /**
     * The ListChooser used to select a towerSpec from a list. It can be interactive (user chooses) or  random  
     */
    private ListChooser<TowerSpec> towerSpecLC ;

    /** isRandomMode indicates how the BuyTowerAction is performed(bot Mode - User Mode) */
    private boolean isRandomMode ;



    /** 
     *  Constructor that builds a BuyTowerAction object and initializes the list of available the towerManager and towerSpecLC. 
     * 
     * @param towerManager that stores all the recipes that the player can afford
     * @param towerSpecLC a listChooser that used to choose a towerSpec from a list
     * @param isRandomMode indicates how the action is performed:
     *        - true: the action is executed automatically (bot mode), using random choices
     *        - false: the action is interactive, requiring user input
     */
    public BuyTowerAction(TowerManager towerManager, ListChooser<TowerSpec> towerSpecLC, boolean isRandomMode){
        this.towerManager = towerManager;
        this.towerSpecLC = towerSpecLC ;
        this.isRandomMode = isRandomMode ;
    }



    /**
     * Action that allows a player to buy and place a tower on the board, The player selects coordinates and chooses a tower type by index.
     * 
     * @param player The player who spends money or gains money.
     * @param board The board where we add or remove towers.
     */
    @Override
    public void action(Player player, Board board){
        Input input = new Input() ;
        Integer x = null, y = null ; 
        boolean purchaseSuccessful = false ; 

        TowerSpec towerSpec = this.towerSpecLC.choose("Choose a tower to Buy:", this.towerManager.getAvailableSpecs());

        while(towerSpec != null && !purchaseSuccessful ){
            System.out.println("enter the coordinates x-axis and y-axis.");
            System.out.println("x-axis = ");

            while(x == null ){
                try{
                    if(isRandomMode){
                        x = Wrapper.getRandomInt(board.getRows()) ;
                    } 
                    else{
                        x = input.readInt() ; 
                    }
                    System.out.println();
                }

                catch(java.io.IOException e){
                    System.out.println("you should enter an Integer.");
                }
            }

            System.out.println("y-axis = ");
            while(y == null){
                try{
                    if(isRandomMode){
                        y = Wrapper.getRandomInt(board.getColumns()) ;
                    } 
                    else{
                        y = input.readInt() ; 
                    } 
                    System.out.println();
                }

                catch(java.io.IOException e){
                    System.out.println("you should enter an Integer.");
                }
            }

            if(towerManager.buyTower(x, y, towerSpec)){
                purchaseSuccessful = true ;
            }
        }
        return ;
    }

    @Override
    public String toString(){
        return "Tower Bought";
    }
}