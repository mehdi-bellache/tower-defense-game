// package towerdefense.towers.singletarget ;

// import org.junit.jupiter.api.*;
// import static org.junit.jupiter.api.Assertions.*;

// import towerdefense.balloons.* ;
// // import towerdefense.projectiles.*;
// import towerdefense.strategy.*;
// import towerdefense.towers.*;
// import towerdefense.util.*; 


// public class MonkeyDartTowerTest{
//     private MonkeyDartTower monkeyDartTower ;
//     private Position position ;
//     private Strategy strategy ; 


//     @BeforeEach
//     public void before(){
//         this.position = new Position(3, 3) ;
//         this.strategy = new Strategy() ;
//         this.monkeyDartTower = new MonkeyDartTower(this.position, this.strategy);
//     }

//     @Test
//     public void testGetCost(){
//         assertEquals(200, this.monkeyDartTower.getCost());
//     }

//     @Test
//     public void testGetRange(){
//         assertEquals(100, this.monkeyDartTower.getRange());
//     }

//     @Test
//     public void testGetCadence(){
//         assertEquals(1000, this.monkeyDartTower.getCadence());
//     }

//     @Test
//     public void testGetLastShootTime(){
//         assertEquals(0, this.monkeyDartTower.getLastShootTime());
//     }

//     @Test
//     public void testGetPosition(){
//         assertEquals(this.position, this.monkeyDartTower.getPosition());
//     }

//     @Test
//     public void testGetStrategy(){
//         assertEquals(this.strategy, this.monkeyDartTower.getStrategy());
//     }

// }