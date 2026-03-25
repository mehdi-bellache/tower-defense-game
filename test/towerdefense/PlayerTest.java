package towerdefense;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

import towerdefense.boards.DebugBoard;
import towerdefense.player.Player;


public class PlayerTest {
    
    @Test
    public void initializationIsCorrect(){
        BloonTowerDefenseGame game = new BloonTowerDefenseGame(new DebugBoard(), false, 0);
        Player p1 = new Player(game);
        Player p2 = new Player(10,100,game);
        assertTrue(p1.getLife() == 20);
        assertTrue(p1.getMoney() == 2500);
        assertTrue(p2.getLife() == 10);
        assertTrue(p2.getMoney() == 100);
    }



    // MORE TESTS NEEDED
}
