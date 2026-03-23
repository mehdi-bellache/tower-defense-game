package towerdefense;


import java.util.*;
import java.util.function.Supplier;

import towerdefense.balloons.Balloon;
import towerdefense.balloons.generator.RandomBalloonGenerator;
import towerdefense.boards.Board;
import towerdefense.player.Player;
import towerdefense.projectiles.ExtraBombProjectile;
import towerdefense.strategy.*;
import towerdefense.towers.Tower;
import towerdefense.towers.towerwitheffect.*;
import towerdefense.towers.towerwithprojectiles.*;
import towerdefense.towers.evolutions.Upgradeable;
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
    /** TEMPORARY: Number of balloons required (Deliverable2) */
    private int balloonNumber;
    /* List of all upgrades available */
    private List<StatModifier> upgradesAvailable;

    /** Map of available towers. The key is the tower name, the value creates a new tower.*/
    private Map<String, Supplier<Tower>> availableTowers ;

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

        this.availableTowers = new HashMap<>() ;
        this.registerTowers();   
    }

    /**
     * Run the Bloon Tower Defense game loop
     */
    public void play() {

        /* Tools generation */
        RandomBalloonGenerator balloonRandomGenerator = new RandomBalloonGenerator();
        Player player = new Player(100, 1000000);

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
     * Registers all available towers in the game.
     */
    private void registerTowers(){

        Strategy firstOutStrategy = new FirstOutStrategy(null, this.board);
        Strategy bombStrategy = new BombStrategy(null, this.board);


        this.availableTowers.put("Freeze_Tower", () -> new FreezeTower(null, firstOutStrategy ));
        this.availableTowers.put("Slow_Tower", () -> new SlowTower(null, firstOutStrategy ));
        this.availableTowers.put("Bomb_Tower", () -> new BombTower(null, bombStrategy));
        this.availableTowers.put("Gorrilla_Tower", () -> new GorrillaTower(null, firstOutStrategy));
        this.availableTowers.put("Monkey_Dart_Tower", () -> new MonkeyDartTower(null, firstOutStrategy ));
        this.availableTowers.put("Needle_Tower", () -> new NeedleTower(null, firstOutStrategy));
        this.availableTowers.put("Sniper_Monkey_Tower", () -> new SniperMonkeyTower(null, firstOutStrategy));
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
     * Returns the available towers.
     * 
     * @return the map of available towers
     */
    public Map<String, Supplier<Tower>> getAvailableTowers(){
        return this.availableTowers ;   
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
}