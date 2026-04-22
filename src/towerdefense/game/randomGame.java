package towerdefense.game;
import towerdefense.boards.Board;
import towerdefense.player.Player;
import towerdefense.player.actions.InteractionManager;
import towerdefense.player.actions.PlayerAction;
import towerdefense.towers.tools.TowerManager;
import towerdefense.towers.tools.generator.TowerGenerator;
import towerdefense.util.listchooser.RandomListChooser;


public class randomGame extends BloonTowerDefenseGame {
    
    public randomGame(Board board, boolean debug, int balloonNumber) {
        super(board, debug, balloonNumber);
    }

    @Override
    protected void setupGame() {
        this.player = new Player(100, 5000); // random values
        TowerGenerator towerGenerator = new TowerGenerator(this.board);
        this.towerManager = new TowerManager(towerGenerator, this.player, this.board);
        
        System.out.println("Round Started ! You have " + player.getMoney() + " Gold.");
    }

    @Override
    protected void preRoundActions() {
        System.out.println("\n=== STARTING - ROUND " + (this.currentRound + 1) + " ===");

        // should be changer from interactive to random.
        
        RandomListChooser<PlayerAction> mainLC = new RandomListChooser<>();
        InteractionManager interactionManager = new InteractionManager(
            this.board, this.player, this.towerManager.getGenerator(), mainLC, true, true
        );

        System.out.println("Manage your Towers. Choose '0 - back' in the menu.");
        
        boolean inMenu = true;
        while (inMenu) {
            System.out.println("\nArgent : " + player.getMoney() + " | Vies : " + player.getLife());
            inMenu = interactionManager.runMainMenu(this.player, this.board);
        }
        
        System.out.println("Lancement de la vague de ballons ! Préparez-vous !");
    }

}
