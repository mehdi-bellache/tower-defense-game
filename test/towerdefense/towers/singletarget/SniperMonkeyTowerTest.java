// package towerdefense.towers.singletarget ;

// import org.junit.jupiter.api.*;
// import static org.junit.jupiter.api.Assertions.*;

// import towerdefense.balloons.* ;
// // import towerdefense.projectiles.*;
// import towerdefense.strategy.*;
// import towerdefense.towers.*;
// import towerdefense.util.*; 


// public class SniperMonkeyTowerTest{
//     private SniperMonkeyTower SniperMonkeyTower ;
//     private Position position ;
//     private Strategy strategy ;



//     @BeforeEach
//     public void before(){
//         this.position = new Position(3, 3) ;
//         this.SniperMonkeyTower = new SniperMonkeyTower(this.position);
//         this.SniperMonkeyTower = new SniperMonkeyTower(this.position, this.strategy);
//     }

//     @Test
//     public void testGetCost(){
//         assertEquals(350, this.SniperMonkeyTower.getCost());
//     }

//     @Test
//     public void testGetRange(){
//         assertEquals(80, this.SniperMonkeyTower.getRange());
//     }

//     @Test
//     public void testGetCadence(){
//         assertEquals(1200, this.SniperMonkeyTower.getCadence());
//     }

//     @Test
//     public void testGetLastShootTime(){
//         assertEquals(0, this.SniperMonkeyTower.getLastShootTime());
//     }

//     @Test
//     public void testGetPosition(){
//         assertEquals(this.position, this.SniperMonkeyTower.getPosition());
//     }

// }