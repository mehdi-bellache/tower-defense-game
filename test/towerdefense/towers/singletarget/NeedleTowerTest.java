// package towerdefense.towers.singletarget ;

// import org.junit.jupiter.api.*;
// import static org.junit.jupiter.api.Assertions.*;

// import towerdefense.balloons.* ;
// // import towerdefense.projectiles.*;
// import towerdefense.strategy.*;
// import towerdefense.towers.*;
// import towerdefense.util.*; 


// public class NeedleTowerTest{
//     private NeedleTower NeedleTower ;
//     private Position position ;
//     private Strategy strategy ;



//     @BeforeEach
//     public void before(){
//         this.position = new Position(3, 3) ;
//         this.NeedleTower = new NeedleTower(this.position);
//         this.NeedleTower = new NeedleTower(this.position, this.strategy);
//     }

//     @Test
//     public void testGetCost(){
//         assertEquals(350, this.NeedleTower.getCost());
//     }

//     @Test
//     public void testGetRange(){
//         assertEquals(80, this.NeedleTower.getRange());
//     }

//     @Test
//     public void testGetCadence(){
//         assertEquals(1200, this.NeedleTower.getCadence());
//     }

//     @Test
//     public void testGetLastShootTime(){
//         assertEquals(0, this.NeedleTower.getLastShootTime());
//     }

//     @Test
//     public void testGetPosition(){
//         assertEquals(this.position, this.NeedleTower.getPosition());
//     }

// }