package towerdefense.player;

import towerdefense.BloonTowerDefenseGame;
import towerdefense.boards.Board ;
import towerdefense.towers.Tower ;
import towerdefense.towers.specs.TowerSpec;
import towerdefense.towers.tools.evolutions.Upgradeable;
import towerdefense.towers.tools.evolutions.statmodifier.StatModifier ;
import towerdefense.towers.tools.generator.TowerGenerator;
import towerdefense.util.Position;
/**
 * Represents a player in the Bloon Tower Defense game
 */
public class Player {
    
    /** Default health points of a player */
    private static final int DEFAULT_LIFE = 20;
    /** Default money given to the player */
    private static final int DEFAULT_MONEY = 2500;

    /** Health points of a player */
    private int life;
    /** Money of the player */
    private int money;
    /** The game in which the player will evolve */
    private BloonTowerDefenseGame game;
    /** The board on which the game will be played */
    private Board board;

    /**
     * Constructs a player without parameters, and therefore uses default values
     * @param game the game in which the player will evolve
     */
    public Player(BloonTowerDefenseGame game){
        this.life = DEFAULT_LIFE;
        this.money = DEFAULT_MONEY;
        this.game = game;
        this.board = game.getBoard();
    }


    /**
     * Creates a player based on the given parameters.
     * @param life the desired life for the player
     * @param money the desired money available for the player
     * @param game the game in which the player will evolve
     */
    public Player(int life, int money,BloonTowerDefenseGame game){
        this.life = life;
        this.money = money;
        this.game = game;
        this.board = game.getBoard();
    }

    /**
     * Get the current life of the player
     * @return the current life of the player
     */
    public int getLife() {
        return this.life;
    }

    /**
     * Get the current money of the player
     * @return the current money of the player
     */
    public int getMoney() {
        return this.money;
    }


    /**
     * Set the life of the player, can be used to remove or add life
     * Use it for player initialization. 
     * It is preferable to use the methods {@link #dealDamage(int)} and {@link #restoreHealth(int)} during gameplay.
     * @param life the number of "life points" given
     */
    public void setLife(int life) {
        this.life = life;
    }

    /**
     * Set the money of the player, can be used to remove or add money
     * Use it for player initialization. 
     * It is preferable to use the methods {@link #gainMoney(int)} and {@link #spendMoney(int)} during gameplay.
     * @param money the amount of money given
     */
    public void setMoney(int money) {
        this.money = money;
    }

    
    /**
     * Removes a certain amount of health from the player
     * @param amount the amount of life to be deducted from the player
     */
    public void dealDamage(int amount) {
        this.life -= amount;
    }

    /**
     * Add a certain amount of health to the player
     * @param amount the amount of life to add to the player
     */
    public void restoreHealth(int amount) {
        this.life += amount;
    }

    /**
     * Removes a certain amount of money from the player
     * @param amount the amount of money to be deducted from the player
     */
    public void spendMoney(int amount) {
        this.money -= amount;
    }

    /**
     * Add a certain amount of money to the player
     * @param amount the amount of money to add to the player
     */
    public void gainMoney(int amount) {
        this.money += amount;
    }


    /**
     * Buys and places a tower on the board at the given position.
     *
     * Checks if the tower type exists, the position is valid, and the player
     * has enough money. If all checks pass, the tower is created, the cost
     * is deducted, and the tower is added to the board.
     *
     * @param x x coordinate for the tower
     * @param y y coordinate for the tower
     * @param choice index of the tower type to buy
     * 
     * @return <code>true</code> if the buying of tower went succesfully, <code>false</code> otherwise.
     */
    public boolean buyTower(double x, double y, int choice){

        TowerGenerator towerGenerator = new TowerGenerator(this.board) ; 
        TowerSpec towerFactory = towerGenerator.getRecipe(choice) ;

        if( towerFactory == null){
            System.out.println("Sorry, The index indicated is not part of the list of recipes.");
            return false ; 
        }

        if( ! this.board.inBounds(x, y)){
            System.out.println("the position entered is out the board bounds.");
            return false ;
        }

        Position position = new Position(x, y);

        if(!this.board.getAllowTowersOnPath() && this.board.getCell(position).isOnPath()){
            System.out.println("the position entered is a path position.");
            return false ;
        }

        Tower tower = towerFactory.create(position,this.board) ;

        if(tower.getCost() > this.getMoney()){
            System.out.println("Sorry, You don't have enough money to buy the tower.");
            return false ;
        }

        System.out.println("The buying of the tower went succesfully !");
        this.spendMoney(tower.getCost());
        tower.addToBoard(this.board); 
        return  true ;
        }

    /**
    * Sells a tower, refunds the player and removes it from the board.
    * @param board The board where the tower is located
    * @param tower The tower to be sold
    */
    public void sellTower(Board board, Tower tower) {
    if (tower == null || board == null) {
        return;
    }
    int refund = (int) (tower.sell());
    this.gainMoney(refund);
    board.getAllActiveTowers().remove(tower);
    System.out.println("Tower sold for " + refund + ". New balance: " + this.getMoney());
}

/**
 * Sells a specific upgrade from an upgradeable tower and refunds the player.
 * @param tower The tower owning the upgrade
 * @param upgrade The stat modifier to remove
 */
public void sellUpgrade(Upgradeable tower, StatModifier upgrade) {
    if (tower == null || upgrade == null) return;

    int moneyBack = (int) (upgrade.getCost() * 0.5);
    
    tower.removeUpgrade(upgrade);
    this.gainMoney(moneyBack);    
    
    System.out.println("Upgrade " + upgrade.getStatName() + " sold. Refund: " + moneyBack);
}
    

}