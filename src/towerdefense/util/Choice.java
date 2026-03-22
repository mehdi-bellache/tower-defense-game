package towerdefense.util ;

/** Represente The Player Choice in Bloon Tower Defense Game. */
public enum Choice {

    BUY_TOWER(1), SELL_TOWER(2), BUY_UPGRADE(3), SELL_UPGRADE(4), QUIT(0);


    /** value value that represents the player choice */
    private int value ;


    /**
     * building a Choice object with value.
     * 
     * @param value value represents the player choice. 
     */
    Choice(int value){
        this.value = value ;
    }

    /**
     * return the value of the player choice.
     * 
     * @return value the value of the player choice.
     */
    public int getValue(){
        return this.value ;
    }

}