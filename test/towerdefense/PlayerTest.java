package towerdefense;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

import towerdefense.player.Player;


public class PlayerTest {
    
    @Test
    public void initializationIsCorrect(){
        Player p1 = new Player();
        Player p2 = new Player(10,100);
        assertTrue(p1.getLife() == 20);
        assertTrue(p1.getMoney() == 2500);
        assertTrue(p2.getLife() == 10);
        assertTrue(p2.getMoney() == 100);
    }

}
