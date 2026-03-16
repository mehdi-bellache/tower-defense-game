package towerdefense;

import java.util.*;

import towerdefense.balloons.Balloon;
import towerdefense.balloons.generator.RandomBalloonGenerator;
import towerdefense.boards.Board;
import towerdefense.projectiles.ExtraBombProjectile;
import towerdefense.towers.Tower;
import towerdefense.towers.evolutions.statmodifier.*;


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
    /* List of all upgrades available */
    private List<StatModifier> upgradesAvailable;
    

    /**
     * Initialize the Bloon Tower Defense game
     * 
     * @param board         the board on which we play
     * @param debug         if debug = <code>True</code> then debug information will be displayed
     * @param balloonNumber the desired number of balloons
     */
    public BloonTowerDefenseGame(Board board, boolean debug, int balloonNumber) {
        this.board = board;
        this.debug = debug;
        this.currentRound = 0;
        this.currentTick = 0;
        this.playerLife = 100; /* Temporary default value */
        this.balloonNumber = balloonNumber; /* Temporary for Deliverable2 and 3*/

        // Initialization of all upgrades available
        this.upgradesAvailable = new ArrayList<>(List.of(
            // Bomb Tower
            new PowerStatModifier("damage", 1.0, false, 200),
            new RangeStatModifier("range", 1.50, true, 250),
            new CadenceStatModifier("cadence", 0.75, true, 300),
            new ProjectileStatModifier("projectile", 400, new ExtraBombProjectile()),
            // Gorilla Tower
            new RangeStatModifier("range", 1.50, true, 400),
            new PowerStatModifier("damage", 2.0, false, 600),
            new CadenceStatModifier("cadence", 0.33, true, 1000),
            // MonketDartTower
            new RangeStatModifier("range", 1.25, true, 100),
            new CadenceStatModifier("cadence", 0.75, true, 150),
            new PowerStatModifier("damage", 1.0, false, 100),
            // NeedleTower
            new RangeStatModifier("range", 1.20, true, 150),
            new CadenceStatModifier("cadence", 0.75, true, 200), 
            // SniperMonkeyTower
            new CadenceStatModifier("cadence", 0.75, true, 200),
            new PowerStatModifier("damage", 2.0, false, 300)
        ));
                  

        
        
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

                /* Balloons moving and towers shooting on balloons */
                tick();
                /* Debug ? */
                if (this.debug) {
                    System.out.println(allInformationsDebug());
                }
                board.display();
                this.clearUnusedBalloons();
                
            }

            playerTakeDamages(100); /* To be consistent with deliverable 2 and 3 (will be modified later) */

            /*
             * If a the end there is still balloon alive remove life and reset
             * ListActiveBalloon
             */
        }

        System.out.println("The game is finished ! You have reached round n°" + this.getCurrentRound());

    }

   

    /**
     * Advances the game by one tick.
     * - Moves all balloons
     * - Triggers the action of the towers
     */
    public void tick() {
        for (Tower t : board.getActiveTowers()){
            t.act(currentTick);
        }

        for (Balloon balloon : board.getActiveBalloons()){
            balloon.update();
        }

        this.currentTick +=1;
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
        debugResult += "\n" + board.getTowersInformation();
        debugResult += "\n" + board.getBalloonsStillAlive();

        debugResult += "---------- END DEBUG ----------";
        return debugResult;
    }
}