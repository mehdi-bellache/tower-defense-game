package towerdefense;



import towerdefense.balloons.*;
import towerdefense.balloons.generator.RandomBalloonGenerator;
import towerdefense.boards.*;
import towerdefense.cell.Cell;

/**
 * Representate the Bloon Tower Defense Game
 */
public class BloonTowerDefenseGame {
    /**The game board  */
    private  Board board;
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

    /**
     * Initialize the Bloon Tower Defense game
     * @param board the board on which we play
     * @param debug if debug = <code>True</code> then debug information will be displayed
     */
    public BloonTowerDefenseGame (Board board,boolean debug,int balloonNumber) {
        this.board = board;
        this.debug = debug;
        this.currentRound = 0;
        this.currentTick = 0;
        this.playerLife = 100;  /* Temporary default value */
        this.balloonNumber = balloonNumber; /* Temporary for Deliverable2 */
    }

    /**
     * Run the Bloon Tower Defense game loop
     */
    public void play(){

    
        /* Tools generation */
        RandomBalloonGenerator balloonRandomGenerator = new RandomBalloonGenerator();


        while(playerLife > 0){
            /* Player choice : */
                /* Choose tower */
                /* Buy/Sell tower */
                /* Upgrade tower */
                /* See path */
        
            /* Start the round */
            this.currentRound += 1;
            /* Generate balloons */
            balloonRandomGenerator.generateBalloons(this.balloonNumber, board);  // <- In board.activeBalloonsList
            System.out.println(board);
            System.out.println(board.getTextualRepresentation());
            
            if (board.getActiveBalloons().isEmpty()){
                System.out.println("EMPTY");
            }
            
            else{
                System.out.println("NOT EMPTY");
                    for(Balloon balloon: board.getActiveBalloons()){
                        if (!(balloon.getCurrentCell() instanceof Cell)){
                            System.out.println("No Cell");
                        }

                        System.out.println(balloon.getCurrentCell());
                    }
            }
            
            
            /* Balloons travels the path */
            while (!(board.getActiveBalloons().isEmpty())){
                /* Debug ? */
                // if(this.debug){
                //     System.out.println(allInformationsDebug());
                // }
                board.display();
                tick();
                /* Towers shooting on balloons */
            }
            
            playerTakeDamages(100); /* To be consistent with deliverable 2 (will be modified later) */

        
            /* If a the end there is still balloon alive remove life and reset ListActiveBalloon */
        }

        System.out.println("The game is finished ! You have reached round n°" + this.getCurrentRound());
            
        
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
        this.currentTick += 1;
    }

    /**
     * Removes health points from the player
     * @param points the number of hit points to remove
     */
    public void playerTakeDamages(int points){
        this.playerLife -= points;
    }

    /* <<< DEBUG METHODS >>> */

    /**
     * Get the current round of the game
     * @return the current round of the game
     */
    public int getCurrentRound(){
        return this.currentRound;
    }

    /**
     * Get the current tick of the game
     * @return the current tick of the game
     */
    public int getCurrentTick(){
        return this.currentTick;
    }

    /**
     * [DEBUG PURPOSE]
     * Use to return all debug infos about the game :
     * - Cell type
     * - Balloon Status and Description
     * - Board size
     * - Current round and time
     * @return all debug infos about the game
     */
    private String allInformationsDebug(){
        String debugResult = "---------- DEBUG ----------";
        debugResult += "A Textual Representation of the Board : \n" + board.getTextualRepresentation();
        debugResult += "\n Round : " + this.currentRound + " Tick : " + this.currentTick;
        debugResult += "\n" + board.getBalloonsStillAlive();
        
        debugResult += "---------- END DEBUG ----------";
        return debugResult;
    }
}

    

