package towerdefense.towers.tools.generator;

import java.util.*;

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
     * @param board the board on which the towers will be placed
     */
    public TowerGenerator(Board board) {
        this.board = board;

        // Associate a position to a tower (p -> Tower)
        this.towersReceipes = new ArrayList<>(List.of(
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
        ));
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
    public List<TowerFactory> getTowersRecipes() {
        return towersReceipes;
    }

    /**
     * Get the TowerFactory instance corresponding to the given index.
     * Display an error message if the index is not between 0 and the list size (non include).
     * @param index the desired TowerFactory instance index
     * @return the TowerFactory instance corresponding to the given index.
     */
    public TowerFactory getRecipe(int index){
        if(index < 0 || index >= this.towersReceipes.size()){
            System.out.println("Sorry, The index indicated is not part of the list of recipes");
            return null;
        }
        return this.towersReceipes.get(index);
    }


    /**
     * Set the list of recipes for the towers using {@link TowerFactory}
     * Note: A list is already configured by default.
     * @param towersReceipes the list of recipes for the towers
     */
    public void setTowersRecipes(List<TowerFactory> towersReceipes) {
        this.towersReceipes = new ArrayList<TowerFactory>(towersReceipes); // Deep copy
    }

    /**
     * Checks if the recipe is in the list; <code>True</code> if it is, <code>False</code> otherwise
     * @param receipe The recipe to check
     * @return true if the recipe is in the list, false otherwise
     */
    public boolean containsRecipe(TowerFactory receipe){
        return this.towersReceipes.contains(receipe);
    }

    /**
     * DEV USAGE
     * Adds a recipe to the existing list
     * @param receipe the recipe to be added
     */
    public void addRecipe(TowerFactory receipe){
        this.towersReceipes.add(receipe);
    }

    /**
     * DEV USAGE
     * Removes a recipe from the list if it is contained in; otherwise, displays an error.
     * @param i the index of the recipe to be removed
     */
    public void removeRecipe(int i){
        if(i >= 0 && i < this.towersReceipes.size()){
            this.towersReceipes.remove(i);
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

        if (!this.containsRecipe(recipe)) {
            System.out.println("Sorry, either you don't have this recipe or it doesn't exist.");
            return;
        }

        // NOTE : Double security with the buyTower method of the Player class
        if(!board.getAllowTowersOnPath() && board.getCell(coordinates).isOnPath()){
            System.out.println("Sorry, you cannot place the tower on this coordinates : " + coordinates);
            return;
        }

        Tower tower = recipe.create(coordinates);
        tower.addToBoard(this.board);  

    }
}
