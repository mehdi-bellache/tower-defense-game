// package towerdefense.towers.singletarget ;

// import org.junit.jupiter.api.*;
// import static org.junit.jupiter.api.Assertions.*;

// import towerdefense.balloons.* ;
// // import towerdefense.projectiles.*;
// import towerdefense.strategy.*;
// import towerdefense.towers.*;
// import towerdefense.util.*; 


// public class GorrillaTowerTest{
//     private GorrillaTower GorrillaTower ;
//     private Position position ;
//     // private Strategy strategy ; 


//     @BeforeEach
//     public void before(){
//         this.position = new Position(3, 3) ;
//         this.strategy = new Strategy() ;
//         this.GorrillaTower = new GorrillaTower(this.position, this.strategy);
//     }


//     @Test
//     public void testGetCost(){
//         assertEquals(1200, this.GorrillaTower.getCost());
//     }

//     @Test
//     public void testGetRange(){
//         assertEquals(200, this.GorrillaTower.getRange());
//     }

//     @Test
//     public void testGetCadence(){
//         assertEquals(300, this.GorrillaTower.getCadence());
//     }

//     @Test
//     public void testGetLastShootTime(){
//         assertEquals(0, this.GorrillaTower.getLastShootTime());
//     }

//     @Test
//     public void testGetPosition(){
//         assertEquals(this.position, this.GorrillaTower.getPosition());
//     }

//     @Test
//     public void testGetStrategy(){
//         assertEquals(this.strategy, this.GorrillaTower.getStrategy());
//     }

// }