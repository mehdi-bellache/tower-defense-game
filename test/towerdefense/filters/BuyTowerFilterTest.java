// package towerdefense.filters ; 

// import org.junit.jupiter.api.*;
// import static org.junit.jupiter.api.Assertions.*;

// import java.util.List;
// import java.util.ArrayList;


// public class BuyTowerFilterTest {

//     private BuyTowerFilter filter;
//     private List<BuyTowerAction> towerActions;

//     @BeforeEach
//     void before() {
//         filter = new BuyTowerFilter();

//         towerActions = List.of(
//             new FakeBuyTowerAction(50),
//             new FakeBuyTowerAction(150),
//             new FakeBuyTowerAction(80)
//         );
//     }

//     @Test
//     void testNoAffordableTower() {
//         List<BuyTowerAction> result = filter.filter(30, towerActions);
//         assertTrue(result.isEmpty());
//     }

//     @Test
//     void testAllTowersAffordable() {
//         List<BuyTowerAction> result = filter.filter(200, towerActions);
//         assertEquals(3, result.size());
//     }

//     @Test
//     void testMixedTowers() {
//         List<BuyTowerAction> result = filter.filter(100, towerActions);
//         assertEquals(2, result.size());
//     }
// }