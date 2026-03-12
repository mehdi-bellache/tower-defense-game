package towerdefense;

/**
 * Represents a player in the Bloon Tower Defense game
 */
public class Player {
    
    /** Default health points of a player */
    private static final int DEFAULT_LIFE = 100;
    /** Default money given to the player */
    private static final int DEFAULT_MONEY = 2000;

    /** Health points of a player */
    private int life;
    /** Money of the player */
    private int money;


    /**
     * Constructs a player without parameters, and therefore uses default values
     */
    public Player(){
        this.life = DEFAULT_LIFE;
        this.money = DEFAULT_MONEY;
    }

    /**
     * Creates a player based on the given parameters.
     * @param life the desired life for the player
     * @param money the desired money available for the player
     */
    public Player(int life, int money){
        this.life = life;
        this.money = money;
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

}
