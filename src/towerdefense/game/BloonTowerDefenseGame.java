package towerdefense.game;


import java.util.*;

import towerdefense.balloons.Balloon;
import towerdefense.balloons.generator.RandomBalloonGenerator;
import towerdefense.boards.Board;
import towerdefense.player.Player;
import towerdefense.projectiles.ExtraBombProjectile;
import towerdefense.towers.Tower;
import towerdefense.towers.tools.TowerManager;
import towerdefense.towers.tools.evolutions.statmodifier.*;


/**
 * Representate the Bloon Tower Defense Game
 */
public abstract class BloonTowerDefenseGame {
    /** The game board */
    protected Board board;
    /** Does debug is needed */
    protected boolean debug;
    /** Current round of the game */
    protected int currentRound;
    /** Current time / "tick" of the game */
    protected int currentTick;
    /** balloonNumber the Number of balloons required (temporary used for Deliverable 2 to 5) */
    protected int balloonNumber;
    /* List of all upgrades available */
    protected List<StatModifier> upgradesAvailable;
    /* attribut for player */
    protected Player player;
    /* attribut for the towerManager */
    protected TowerManager towerManager;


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
        this.balloonNumber = balloonNumber; /* Temporary for Deliverable2 and 3*/
        this.player = new Player(GameConstants.PLAYER_STARTING_LIFE, GameConstants.PLAYER_STARTING_MONEY);
        // Initialization of all available upgrades
        this.initUpgrades();
    }

    /**
     * Get the Board on which the game wil be played
     * @return the Board on which the game wil be played
     */
    public Board getBoard(){
        return this.board;
    }

    /**
     * Run the Bloon Tower Defense game loop
     */
    public void play() {
        
        setupGame();
        RandomBalloonGenerator balloonRandomGenerator = new RandomBalloonGenerator();
        
        if(this.debug){
            System.out.println(board.getTextualRepresentation());
        }
        while (this.player.getLife() > 0 && this.currentRound < 10) {
            
            /* Actions before starting the round */
            preRoundActions();
        
            /* Start the round */
            this.currentRound += 1;

            /* Generate balloons */
            balloonRandomGenerator.generateBalloons(this.balloonNumber, board); // <- In board.activeBalloonsList

            /* ------- INITIAL BOARD [Before Round] ------- */
            if (this.debug) {
                System.out.println(allInformationsDebug());
            }
            board.visualDisplay();

            /* Balloons travels the path */
            while (!(board.getActiveBalloons().isEmpty()) && this.player.getLife() > 0) {

                /* Balloons moving and towers shooting on balloons */
                tick();
                /* Debug ? */
                if (this.debug) {
                    System.out.println(allInformationsDebug());
                }
                board.visualDisplay();
                this.removeInactiveBalloons();
                
            }
        }

        System.out.println("The game is finished ! You have reached round n°" + this.getCurrentRound());

    }


    /**
     * Advances the game by one tick.
     * - Moves all balloons
     * - Triggers the action of the towers
     */
    public void tick() {
        for (Tower t : board.getAllActiveTowers()){
            t.act(currentTick);
        }

        for (Balloon balloon : board.getActiveBalloons()){
            balloon.update();
        }

        this.currentTick +=1;
    }


    /**
     * Remove balloons that are no longer active : 
     * - shut-down balloons
     * - balloons that have reached the finish line
     */
    public void removeInactiveBalloons(){
        clearDeadBalloons();
        clearArrivedBalloons();
    }

    /**
     * Remove the balloons that have been shot down and give money to the player
     */
    private void clearDeadBalloons() {
        int nbBalloonsBefore = board.getActiveBalloons().size();
        board.getActiveBalloons().removeIf(balloon -> balloon.isDead());
        this.player.gainMoney((nbBalloonsBefore - board.getActiveBalloons().size()) * 100); // Constant for the moment
    }

    /**
     * Remove the balloons that have completed the path and remove some of the player's health.
     */
    private void clearArrivedBalloons(){
        int nbBalloonsBefore = board.getActiveBalloons().size();
        board.getActiveBalloons().removeIf(balloon -> balloon.isFinishedPath());
        this.player.dealDamage((nbBalloonsBefore - board.getActiveBalloons().size()) * 1); // Constant for the moment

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

        debugResult += "\n\n---------- END DEBUG ----------";
        return debugResult;
    }
    
    /**
     * Initializes the list of all upgrades available in the game.
     * <p> This method is designed to be overridden by subclasses or specialized 
     * game modes to define a custom set of available upgrades.</p>
     */
    protected  void initUpgrades() {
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
        
        // MonkeyDartTower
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
     * Sets the list of available upgrades for the game.
     * This allows developers to completely replace the default upgrade set.
     * @param upgrades the new list of StatModifier to be available
     */
    public void setUpgradesAvailable(List<StatModifier> upgrades) {
        this.upgradesAvailable = new ArrayList<>(upgrades);
    }

    /**
     * Adds a single upgrade to the existing list of available upgrades.
     * Useful for developers who want to extend the default set without replacing it.
     * @param upgrade the StatModifier to add to the game
     */
    public void addUpgradeAvailable(StatModifier upgrade) {
        if (this.upgradesAvailable == null) {
            this.upgradesAvailable = new ArrayList<>();
           }
        this.upgradesAvailable.add(upgrade);
    }

    /**
     * method that setup the game,towergenerator and towermanager
     */
    protected abstract void setupGame();
    /**
     * manages all of the prerounds Actions
     */
    protected abstract void preRoundActions();

}