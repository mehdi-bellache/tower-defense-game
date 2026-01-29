package towerdefense;



import towerdefense.balloons.Balloon;
import towerdefense.boards.Board;

/**
 * Representate the Bloon Tower Defense Game
 */
public class BloonTowerDefenseGame {
    /**The game board  */
    private  Board board;

    /**
     * Run the Bloon Tower Defense game loop
     * @param board no args needed for the moment
     */
    public BloonTowerDefenseGame (Board board) {
        this.board = board;
        /* Generate Board */

        /* while life of player > 0 */
            /* Player choice : */
                /* Choose tower */
                /* Buy/Sell tower */
                /* Upgrade tower */
                /* See path */

        /* Start the round */
            /* Generate balloons */
            /* Balloons travels the path */
            /* Towers shooting on balloons */
        /* If a the end there is still balloon alive remove life and reset ListActiveBalloon */
        
    }
    /**
     * Advances the game by one tick.
     * - Moves all balloons
     * - Removes dead balloons
     * - Removes balloons that reached the end of their path
     */
    public void tick() {
        for (Balloon balloon : board.getActiveBalloons()) {
        balloon.update();
    }
    for (int i = 0; i < board.getActiveBalloons().size(); i++) {
        Balloon balloon = board.getActiveBalloons().get(i);

        if (balloon.isDead() || balloon.isFinishedPath()) {
            board.getActiveBalloons().remove(i);
            i--;
        }
    }
    }
}

    

