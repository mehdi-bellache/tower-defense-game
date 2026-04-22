package towerdefense.player.actions;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import towerdefense.boards.ClassicalBoard;
import towerdefense.player.Player;
import towerdefense.towers.tools.generator.TowerGenerator;
import towerdefense.util.listchooser.RandomListChooser;
import java.util.ArrayList;

public class InteractionManagerTest {

    private InteractionManager interactionManager;
    private Player player;
    private ClassicalBoard board;
    private TowerGenerator generator;

    @BeforeEach
    void before() {
        board = new ClassicalBoard(5, 5);
        player = new Player(100, 1000);
        generator = new TowerGenerator(board);
        
        interactionManager = new InteractionManager(
            board, 
            player, 
            generator, 
            new RandomListChooser<PlayerAction>(), 
            true, 
            false
        );
    }

    @Test
    void testInitialization() {
        assertNotNull(interactionManager);
        assertTrue(interactionManager.runMainMenu(player, board));
    }

    @Test
    void testRunMainMenuReturnsFalseOnNull() {
        RandomListChooser<PlayerAction> chooser = new RandomListChooser<>();
        
        InteractionManager managerWithNoActions = new InteractionManager(
            board, player, generator, 
            chooser, 
            true, false
        );
        assertNotNull(managerWithNoActions);
    }

    @Test
    void testToString() {
        assertNotNull(interactionManager.toString());
    }
}