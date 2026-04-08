package towerdefense;


import java.util.ArrayList;
import java.util.List;

import towerdefense.balloons.Balloon;
import towerdefense.balloons.generator.RandomBalloonGenerator;
import towerdefense.boards.Board;
import towerdefense.player.Player;
import towerdefense.projectiles.ExtraBombProjectile;
import towerdefense.towers.Tower;
import towerdefense.towers.tools.evolutions.Upgradeable;
import towerdefense.towers.tools.evolutions.statmodifier.CadenceStatModifier;
import towerdefense.towers.tools.evolutions.statmodifier.PowerStatModifier;
import towerdefense.towers.tools.evolutions.statmodifier.ProjectileStatModifier;
import towerdefense.towers.tools.evolutions.statmodifier.RangeStatModifier;
import towerdefense.towers.tools.evolutions.statmodifier.StatModifier;
import towerdefense.towers.tools.generator.TowerGenerator;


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
        this.balloonNumber = balloonNumber; /* Temporary for Deliverable2 and 3*/

        // Initialization of all available upgrades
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

        /* Generation of components */
        RandomBalloonGenerator balloonRandomGenerator = new RandomBalloonGenerator();
        TowerGenerator towerGenerator = new TowerGenerator(this.board);
        Player player = new Player(100, 1000000,this); // Random values for delivrable, will be change

        if(this.debug){
            System.out.println(board.getTextualRepresentation());
        }
        while (player.getLife() > 0) {
            /* Player choice : */
            /* Choose tower */
            /* Buy/Sell tower */
            /* Upgrade tower */
            /* See path */
        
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
            while (!(board.getActiveBalloons().isEmpty())) {

                /* Balloons moving and towers shooting on balloons */
                tick();
                /* Debug ? */
                if (this.debug) {
                    System.out.println(allInformationsDebug());
                }
                board.visualDisplay();
                this.clearUnusedBalloons();
                
            }
    
            if(this.currentRound <= 5){
                boolean upgraded = false;
                for(Upgradeable tower : board.getActiveUpgradableTowers()){
                    int i = 0;
                    while(i < this.upgradesAvailable.size() && !upgraded){
                        StatModifier upgrade = this.upgradesAvailable.get(i);
                        if(tower.canAcceptUpgrade(upgrade)){
                            System.out.println("DEBUG : " + upgrade.getStatName() + " added to " + tower.getClass().getSimpleName());
                            tower.addUpgrade(upgrade);
                            upgraded = true;
                        }
                        i++;
                    }
                    upgraded = false;  
                }
            }
            else{
                for(Upgradeable tower: board.getActiveUpgradableTowers()){
                    List<StatModifier> active = tower.getActiveUpgrades();
                    if(!active.isEmpty()){
                        StatModifier lastUpgrade = active.get(active.size() - 1);
                        tower.removeUpgrade(lastUpgrade);
                        System.out.println("DEBUG : " + lastUpgrade.getStatName() + " removed from " +  tower.getClass().getSimpleName());
                    }
                }
            }

        
            if(this.currentRound == 10){ /* To be consistent with deliverable 2-> 4 (will be modified later) */
                player.dealDamage(player.getLife());
            }
            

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
        for (Tower t : board.getAllActiveTowers()){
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
}