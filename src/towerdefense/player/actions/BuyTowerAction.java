package towerdefense.player.actions;

import java.util.List ;
import java.util.ArrayList ;

import towerdefense.boards.Board;
import towerdefense.listchooser.util.Input;
import towerdefense.listchooser.InteractiveListChooser;
import towerdefense.listchooser.ListChooser;
import towerdefense.listchooser.RandomListChooser;
import towerdefense.player.Player;


/**
 *  class for BuyTowerAction that implements PlayerAction
 * 
 * @see PlayerAction
 */
public class BuyTowerAction implements PlayerAction {


    private ListChooser<> LC ;

    // Suppression de la liste de AllTowers.
    // je doit utiliser un attribut listChooser.
    // je ne doit pas utiliser le break.


    /** Stores the names of all towers that the player can buy. */
    private List<String> allTowers ;

    /** 
     *  Constructor that builds a BuyTowerAction object and initializes the list of available tower names. 
     * 
     * @param 
     */
    public BuyTowerAction(ListChooser<> ){
        this.
    }



    /**
     * Action that allows a player to buy and place a tower on the board, The player selects coordinates and chooses a tower type by index.
     * 
     * @param player The player who spends money or gains money.
     * @param board  The board where we add or remove towers.
     */
    @Override
    public void action(Player player, Board board){
        Input input = new Input() ;
        int x, y ;

        while(true){    
            System.out.println("enter the coordinates x-axis and y-axis.");
            System.out.println("x-axis = ");

            while(quelque chose est different de null ){
                try{ 
                    x = input.readInt() ; 
                    System.out.println();
                    break ; 
                }

                catch(java.io.IOException e){
                    System.out.println("you should enter an Integer.");
                }
            }

            System.out.println("y-axis = ");
            while(true){
                try{ 
                    y = input.readInt() ; 
                    System.out.println();
                    break ; 
                }

                catch(java.io.IOException e){
                    System.out.println("you should enter an Integer.");
                }
            }

            System.out.println("here is the list of all towers : " + this.allTowers);

            System.out.println("enter the index of the tower you want to buy(start from 0):");

            System.out.println("choice =  ");

            if(player.buyTower(x, y, choice)){
                break ;
            }
        }
    
    }
}