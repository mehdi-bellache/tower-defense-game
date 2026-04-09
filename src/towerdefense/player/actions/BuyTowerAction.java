package towerdefense.player.actions;

import java.util.List ;

import towerdefense.boards.Board;
import towerdefense.player.Player;
import towerdefense.towers.Tower;
import towerdefense.towers.tools.TowerManager;
import towerdefense.towers.tools.generator.TowerGenerator;
import towerdefense.util.listchooser.Input;


/**
 *  class for BuyTowerAction that implements PlayerAction
 * 
 * @see PlayerAction
 */
public class BuyTowerAction implements PlayerAction {

    // Suppression de la liste de AllTowers
    // je doit utiliser un attribut 
    // je ne doit pas utiliser  le break


    /** Stores the recipes of all towers that the player can buy. */
    private TowerManager towerManager ;

    /** 
     *  Constructor that builds a BuyTowerAction object and initializes the list of available tower names. 
     */
    public BuyTowerAction(TowerManager towerManager){
        this.towerManager = towerManager;
    };



    /**
     * Action that allows a player to buy and place a tower on the board, The player selects coordinates and chooses a tower type by index.
     * 
     * @param player The player who spends money or gains money.
     * @param board  The board where we add or remove towers.
     */
    @Override
    public void action(Player player, Board board){
        Input input = new Input() ;
        int choice ;
        double x, y ;
        while(true){    
            System.out.println("enter the coordinates x-axis and y-axis.");

            System.out.println("x-axis = ");
            while(true){
                try{ 
                    x = input.readDouble() ; 
                    System.out.println();
                    break ; 
                }

                catch(java.io.IOException e){
                    System.out.println("you should enter a double.");
                }
            }

            System.out.println("y-axis = ");
            while(true){
                try{ 
                    y = input.readDouble() ; 
                    System.out.println();
                    break ; 
                }

                catch(java.io.IOException e){
                    System.out.println("you should enter a Double.");
                }
            }

            System.out.println("here is the list of all towers : " + this.allTowers);

            System.out.println("enter the index of the tower you want to buy(start from 0):");

            System.out.println("choice =  ");

            while(true){
                try{ 
                    choice = input.readInt() ; 
                    System.out.println();
                    break ; 
                }

                catch(java.io.IOException e){
                    System.out.println("you should enter an integer.");
                }
            } 
            if(towerManager.buyTower(x, y, choice)){
                break ;
            }
        }
    
    }

    @Override
    public String toString(){
        return "Tower Bought";
    }
}