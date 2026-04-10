package towerdefense.player ;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.*;

import towerdefense.BloonTowerDefenseGame;
import towerdefense.boards.DebugBoard;


public class PlayerTest {

    private Player player;
    private BloonTowerDefenseGame game;

    @BeforeEach
    public void before() {
        game = new BloonTowerDefenseGame(new DebugBoard(), false, 0);
        player = new Player(game);
    }
    
    @Test
    public void initializationIsCorrect(){
        Player p2 = new Player(10,100,game);
        assertTrue(player.getLife() == 20);
        assertTrue(player.getMoney() == 2500);
        assertTrue(p2.getLife() == 10);
        assertTrue(p2.getMoney() == 100);
    }


    @Test
    public void testSellTowerWithNullParamsDoesNotCrash() {
        player.sellTower(null, null);
        player.sellUpgrade(null, null);
        assertTrue(true);
    }


    // Tests when buy/sell logic was manage by the player himself

    // @Test
    // public void testBuyTowerInvalidChoice() {
    //     boolean result = player.buyTower(1, 1, 999);
    //     assertFalse(result);
    // }


    // @Test
    // public void testBuyTowerOutOfBounds() {
    //     boolean result = player.buyTower(-10, -10, 0);
    //     assertFalse(result);
    // }

    // @Test
    // public void testBuyTowerNotEnoughMoney() {
    //     Player poorPlayer = new Player(20, 0, game);

    //     boolean result = poorPlayer.buyTower(1, 1, 0);
    //     assertFalse(result);
    // }

    // @Test
    // public void testBuyTowerSuccess() {
    //     boolean result = player.buyTower(1, 1, 0);
    //     assertTrue(result);
    // }

    // @Test
    // public void testMoneyDecreasesAfterBuy() {
    //     double before = player.getMoney();

    //     player.buyTower(1, 1, 0);

    //     assertTrue(player.getMoney() < before);
    // }

    // @Test
    // public void testSellTower() {
    //     player.buyTower(1, 1, 0);
    //     int money = player.getMoney();
    //     Tower towerToSell = game.getBoard().getAllActiveTowers().get(0);
    //     int expectedRefund = towerToSell.sell();
    //     player.sellTower(game.getBoard(), towerToSell);
    //     assertEquals(money + expectedRefund, player.getMoney());
    //     assertFalse(game.getBoard().getAllActiveTowers().contains(towerToSell));
    // }

}

