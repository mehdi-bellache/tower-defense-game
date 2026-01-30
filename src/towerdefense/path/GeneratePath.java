// package towerdefense.path;
// import towerdefense.cell.*;
// import towerdefense.boards.*;
// import java.util.*;
// public  abstract class GeneratePath {
//     /* board for which the path is being generated for */
//     protected Board board;
//     /* path the list of cell that containt the path */
//     protected List<Cell> path;
//     /** 
//      * constructor for the class path
//      * @param board the board which we want to create a path for
//      * @param path the list of cell
//      */
//     public GeneratePath(Board board){
//         this.board = board;
//         this.path = new ArrayList<>();
//     }

//     /* << GETTERS */
//     /**
//      * return the board 
//      * @return the board
//      */
//     public Board getBoard(){
//         return this.board;
//     }

//     /**
//      * return the path
//      * @return the path
//      */
//     public List<Cell> getPath(){
//         return this.path;
//     }

//     /* << OUTILS */

//     /**
//      * abstract method to generate the path
//      */

//     public abstract void generate();
// }

