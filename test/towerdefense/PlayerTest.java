package towerdefense;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;


public class PlayerTest {
    
    @Test
    public void initializationIsCorrect(){
        Player p1 = new Player();
        Player p2 = new Player(10,100);
        assertTrue(p1.getLife() == 100);
        assertTrue(p1.getMoney() == 1000);
        assertTrue(p2.getLife() == 10);
        assertTrue(p2.getMoney() == 100);
    }

}
