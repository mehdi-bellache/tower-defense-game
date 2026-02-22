package towerdefense;

import java.util.*;

import towerdefense.balloons.Balloon;
import towerdefense.balloons.generator.RandomBalloonGenerator;
import towerdefense.boards.Board;
import towerdefense.towers.Tower;
import towerdefense.towers.multitarget.EffectTower;
import towerdefense.towers.singletarget.SingleTargetTower;

/**
 * Representate the Bloon Tower Defense Game
 */
public class BloonTowerDefenseGame {
    /** The game board */
    private Board board;
    /** Does debug is needed */
    private boolean debug;
    /** Current round of the game */
    private int currentRound;
    /** Current time / "tick" of the game */
    private int currentTick;
    /** Player's life */
    private int playerLife;
    /** TEMPORARY: Number of balloons required (Deliverable2) */
    private int balloonNumber;
    /** */
    private List<Tower> towers = new ArrayList<>();

    /**
     * Initialize the Bloon Tower Defense game
     * 
     * @param board         the board on which we play
     * @param debug         if debug = <code>True</code> then debug information will
     *                      be displayed
     * @param balloonNumber the desired number of balloons
     */
    public BloonTowerDefenseGame(Board board, boolean debug, int balloonNumber) {
        this.board = board;
        this.debug = debug;
        this.currentRound = 0;
        this.currentTick = 0;
        this.playerLife = 100; /* Temporary default value */
        this.balloonNumber = balloonNumber; /* Temporary for Deliverable2 */
    }

    /**
     * Run the Bloon Tower Defense game loop
     */
    public void play() {

        /* Tools generation */
        RandomBalloonGenerator balloonRandomGenerator = new RandomBalloonGenerator();

        while (playerLife > 0) {
            /* Player choice : */
            /* Choose tower */
            /* Buy/Sell tower */
            /* Upgrade tower */
            /* See path */

            /* Start the round */
            this.currentRound += 1;
            /* Generate balloons */
            balloonRandomGenerator.generateBalloons(this.balloonNumber, board); // <- In board.activeBalloonsList

            /* ------- INITIAL BOARD ------- */
            System.out.println(board.getTextualRepresentation());
            if (this.debug) {
                System.out.println(allInformationsDebug());
            }
            board.display();

            /* Balloons travels the path */
            while (!(board.getActiveBalloons().isEmpty())) {

                tick();
                /* Debug ? */
                if (this.debug) {
                    System.out.println(allInformationsDebug());
                }
                board.display();
                this.clearUnusedBalloons();
                /* Towers shooting on balloons */
            }

            playerTakeDamages(100); /* To be consistent with deliverable 2 (will be modified later) */

            /*
             * If a the end there is still balloon alive remove life and reset
             * ListActiveBalloon
             */
        }

        System.out.println("The game is finished ! You have reached round n°" + this.getCurrentRound());

    }

    /**
     * Adding the selected tower to the list of towers
     * 
     * @param tower the selected tower
     */
    public void addTower(Tower tower) {
        this.towers.add(tower);
    }

    /**
     * Advances the game by one tick.
     * - Moves all balloons
     * - Removes dead balloons
     * - Removes balloons that reached the end of their path
     */
    public void tick() {
        for (Tower t : towers) {
            if (t.canShoot(this.currentTick)) {
                if (t instanceof SingleTargetTower) {
                    ((SingleTargetTower) t).applyDamage();
                } else if (t instanceof EffectTower) {
                    ((EffectTower) t).applyEffect(t.getTargets());
                }
            }
        }
        for (Balloon balloon : board.getActiveBalloons()) {
            balloon.update();
        }

        this.currentTick += 1;
    }

    /**
     * - Removes dead balloons
     * - Removes balloons that reached the end of their path
     */
    public void clearUnusedBalloons() {
        board.getActiveBalloons().removeIf(balloon -> balloon.isDead() || balloon.isFinishedPath());
    }

    /**
     * Removes health points from the player
     * 
     * @param points the number of hit points to remove
     */
    public void playerTakeDamages(int points) {
        this.playerLife -= points;
    }

    /* <<< DEBUG METHODS >>> */

    /**
     * Get the current round of the game
     * 
     * @return the current round of the game
     */
    public int getCurrentRound() {
        return this.currentRound;
    }

    /**
     * Get the current tick of the game
     * 
     * @return the current tick of the game
     */
    public int getCurrentTick() {
        return this.currentTick;
    }

    /**
     * [DEBUG PURPOSE]
     * Use to return all debug infos about the game :
     * - Balloon Status and Description
     * - Current round and time
     * 
     * @return all debug infos about the game
     */
    private String allInformationsDebug() {
        String debugResult = "---------- DEBUG ----------";
        debugResult += "\n Round : " + this.currentRound + " Tick : " + this.currentTick;
        debugResult += "\n" + board.getBalloonsStillAlive();

        debugResult += "---------- END DEBUG ----------";
        return debugResult;
    }
}