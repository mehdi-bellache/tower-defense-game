package towerdefense.towers.generator;

import java.util.List;

import towerdefense.boards.Board;
import towerdefense.strategy.*;
import towerdefense.towers.Tower;
import towerdefense.towers.towerwitheffect.*;
import towerdefense.towers.towerwithprojectiles.*;
import towerdefense.util.Position;

/**
 * Generates Towers instances of the selected type
 */
public class TowerGenerator {

    /** List of recipes for all towers, allowing the generation of Tower-type instances */
    protected List<TowerFactory> towersReceipes;

    /** The board on which the towers will be placed */
    protected Board board;

    /**
     * Generates towers for every type on the board
     */
    public TowerGenerator(Board board) {
        this.board = board;

        // Associate a position to a tower (p -> Tower)
        this.towersReceipes = List.of(
            // Single Target Towers
            p -> {
                Tower t = new BombTower(p, null);
                t.setStrategy(new BombStrategy(t, board));
                return t;
            },

            p -> {
                Tower t = new GorrillaTower(p, null);
                t.setStrategy(new FirstOutStrategy(t, board));
                return t;
            },

            p -> {
                Tower t = new MonkeyDartTower(p, null);
                t.setStrategy(new FirstOutStrategy(t, board));
                return t;
            },

            p -> {
                Tower t = new NeedleTower(p, null);
                t.setStrategy(new FirstOutStrategy(t, board));
                return t;
            },

            p -> {
                Tower t = new SniperMonkeyTower(p, null);
                t.setStrategy(new FirstOutStrategy(t, board));
                return t;
            },

            // Multi-Target Tower

            p -> {
                Tower t = new FreezeTower(p, null);
                t.setStrategy(new FirstOutStrategy(t, board));
                return t;
            },

            p -> {
                Tower t = new SlowTower(p, null);
                t.setStrategy(new FirstOutStrategy(t, board));
                return t;
            }
        );
    }

    /**
     * Get the Board used by this
     * @return the Board used by this
     */
    public Board getBoard() {
        return board;
    }

    /**
     * Get all the recipes for the towers 
     * @return all the recipes for the towers 
     */
    public List<TowerFactory> getTowersReceipes() {
        return towersReceipes;
    }

    /**
     * Set the list of recipes for the towers using {@link TowerFactory}
     * Note: A list is already configured by default.
     * @param towersReceipes the list of recipes for the towers
     */
    public void setTowersReceipes(List<TowerFactory> towersReceipes) {
        this.towersReceipes = towersReceipes;
    }

    /**
     * Checks if the recipe is in the list; <code>True</code> if it is, <code>False</code> otherwise
     * @param receipe The recipe to check
     * @return true if the recipe is in the list, false otherwise
     */
    public boolean containsReceipe(TowerFactory receipe){
        return this.towersReceipes.contains(receipe);
    }

    /**
     * DEV USAGE
     * Adds a recipe to the existing list
     * @param receipe the recipe to be added
     */
    public void addReceipe(TowerFactory receipe){
        this.towersReceipes.add(receipe);
    }

    /**
     * DEV USAGE
     * Removes a recipe from the list if it is contained therein; otherwise, displays an error.
     * @param receipe the recipe to be removed
     */
    public void removeReceipe(TowerFactory receipe){
        if(this.containsReceipe(receipe)){
            this.towersReceipes.remove(receipe);
        } else {
            System.out.println("DEV ERROR :  Please specify a recipe from the recipe list \n" + 
            "Hint : Use the getter to get information about the current status of the list");
        }
    }

    /**
     * Create a tower instance and place it on the board if possible.
     * @param recipe The recipe that will be transformed into a tower
     * @param coordinates The coordinates on which the tower will be placed
     */
    public void placeTower(TowerFactory recipe,Position coordinates){

        if (!this.containsReceipe(recipe)) {
            System.out.println("Sorry, either you don't have this recipe or it doesn't exist.");
            return;
        }

        // NOTE : Double security with the buyTower method of the Player class
        if(board.getAllowTowersOnPath() && board.getCell(coordinates).isOnPath()){
            Tower tower = recipe.create(coordinates);
            tower.addToBoard(this.board);
        } else {
            System.out.println("Sorry, you cannot place the tower on this coordinates : " + coordinates);
        }
        return;
        
    }

    

    
}
