package towerdefense.player.actions;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import towerdefense.boards.Board;
import towerdefense.boards.ClassicalBoard;
import towerdefense.player.Player;
import towerdefense.towers.specs.TowerSpec;
import towerdefense.towers.tools.TowerManager;
import towerdefense.towers.tools.generator.TowerGenerator;
import towerdefense.util.listchooser.RandomListChooser;

public class BuyTowerActionTest {

    private BuyTowerAction buyAction;
    private Player player;
    private Board board;
    private TowerManager towerManager;
    private RandomListChooser<TowerSpec> mockChooser;

    @BeforeEach
    void before() {
        board = new ClassicalBoard(10, 10);
        player = new Player(100, 1000); 
        TowerGenerator generator = new TowerGenerator(board);
        towerManager = new TowerManager(generator, player, board);
        
        
        mockChooser = new RandomListChooser<>();
        buyAction = new BuyTowerAction(towerManager, mockChooser);
    }

    
    @Test
    void testIsFeasibleWithMoney() {
        assertTrue(buyAction.isFeasible(player, board), 
            "L'action devrait être faisable car le joueur a de l'argent.");
    }

    @Test
    void testIsFeasibleWithoutMoney() {
        player.spendMoney(1000); 
        assertFalse(buyAction.isFeasible(player, board), 
            "L'action ne devrait pas être faisable si le joueur n'a plus d'argent.");
    }

    
    @Test
    void testActionPlacement() {
        int initialTowers = board.getAllActiveTowers().size();
        buyAction.action(player, board);
        assertTrue(player.getMoney() < 1000 || board.getAllActiveTowers().size() > initialTowers, 
            "Une tour aurait dû être achetée et placée sur le plateau.");
    }

    @Test
    void testToString() {
        assertEquals("Tower Bought", buyAction.toString());
    }
}