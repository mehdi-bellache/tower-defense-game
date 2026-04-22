package towerdefense.game;
import towerdefense.boards.Board;
import towerdefense.player.Player;
import towerdefense.player.actions.InteractionManager;
import towerdefense.player.actions.PlayerAction;
import towerdefense.towers.tools.TowerManager;
import towerdefense.towers.tools.generator.TowerGenerator;
import towerdefense.util.listchooser.RandomListChooser;


/**
 * A Tower Defense game with random actions.
 * It inherits from BloonTowerDefenseGame and uses random choices during gameplay.
 *
 * @see BloonTowerDefenseGame
 */
public class RandomGame extends BloonTowerDefenseGame {

    /** Creates A random game with a board, debug mode, and number of balloons.
     * 
     * @param board the board used to play the game
     * @param debug <code>true</code> debug mode activated, <code>false</code>otherwise
     * @param balloonNumber the number of balloons in the game
     */
    public RandomGame(Board board, boolean debug, int balloonNumber) {
        super(board, debug, balloonNumber);
    }

    /** Sets up the game at the beginning: creates the player and prepares the towers */
    @Override
    protected void setupGame() {
        this.player = new Player(100, 1000000); // Random values for delivrable, will be change
        TowerGenerator towerGenerator = new TowerGenerator(this.board);
        this.towerManager = new TowerManager(towerGenerator, this.player, this.board);
        
        System.out.println("Round Started ! You have " + player.getMoney() + " Gold.");
    }

    /**
     * Happens before each round: shows bot info, lets the bot manage towers and starts the wave
     */
    @Override
    protected void preRoundActions() {
        System.out.println("\n=== PRÉPARATION - ROUND " + (this.currentRound + 1) + " ===");
        
        RandomListChooser<PlayerAction> mainLC = new RandomListChooser<>();
        InteractionManager interactionManager = new InteractionManager(
            this.board, this.player, this.towerManager.getGenerator(), mainLC, true, true
        );

        // On définit un nombre d'actions (par exemple 3)
        // Cela remplace le "while(inMenu)" qui ne s'arrête jamais
        int actionsToPerform = 3; 
        
        for (int i = 0; i < actionsToPerform; i++) {
            System.out.println("Action aléatoire n°" + (i+1));
            // On exécute l'action choisie au hasard par le ListChooser
            interactionManager.runMainMenu(this.player, this.board);
        }

        System.out.println("Fin de la phase de préparation automatique.");
    }


    

    /**
     * Happens before each round: shows bot info, lets the bot manage towers and starts the wave
     */
    // @Override
    // protected void preRoundActions() {
    //     System.out.println("\n=== STARTING - ROUND " + (this.currentRound + 1) + " ===");
        
    //     RandomListChooser<PlayerAction> mainLC = new RandomListChooser<>();
    //     InteractionManager interactionManager = new InteractionManager(
    //         this.board, this.player, this.towerManager.getGenerator(), mainLC, true, true
    //     );

    //     System.out.println("Manage your Towers. Choose '0 - back' in the menu.");
        
    //     boolean inMenu = true;
    //     while (inMenu) {
    //         System.out.println("\nArgent : " + player.getMoney() + " | Vies : " + player.getLife());
    //         inMenu = interactionManager.runMainMenu(this.player, this.board);
    //     }
        
    //     System.out.println("Lancement de la vague de ballons ! Préparez-vous !");
    // }
}
