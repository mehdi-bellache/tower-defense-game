// package towerdefense.path;
// import java.util.HashMap;
// import java.util.Random;

// import towerdefense.boards.*;
// public class GenerateMultiplePath extends GeneratePath{
//     /**
//      * constructor for GenerateMultiplePath
//      * @param board the Random Board
//      */
//     public GenerateMultiplePath(RandomBoard board){
//         super(board);
//     }


    /**
     * Generate random paths direction (Path n°i,Direction h/v)
     * @return a map with the direction number as key and h,v for it's direction
     */        
    // private HashMap<Integer, Character> generatePathDirections(){
    //     HashMap<Integer, Character> map = new HashMap<>() ;
    //     Random rand = new Random();
    //     RandomBoard randomBoard = (RandomBoard) this.board;
    //     for(int i=1;i<=randomBoard.getNbPath(); i++){
    //         int choice = rand.nextInt(2);
    //         if( choice == 0){
    //             map.put(i,'h');
    //         }
    //         else{
    //             map.put(i,'v');
    //         }
    //     }
    //     return map ;
    // }

    // @Override
    // public void generate(){
    //     HashMap<Integer, Character> map = this.generatePathDirections();
    //     Random rand = new Random();

    //     for (Integer key : map.keySet()) {
    //         if(map.get(key) == 'h'){
    //             int randomNumber = rand.nextInt(board.getRows());
    //             for(int j = 0; j<board.getColumns(); j++){
    //                 board.getGrid()[randomNumber][j].setPath(); 
    //                 board.getPath().add(board.getGrid()[randomNumber][j]);
    //             }
    //         }
    //         else if(map.get(key) == 'v'){
    //             int randomNumber = rand.nextInt(board.getColumns());
    //             for(int j = 0; j<board.getRows(); j++){
    //                 board.getGrid()[j][randomNumber].setPath(); 
    //                 board.getPath().add(board.getGrid()[j][randomNumber]);
    //             }
    //         }

    //     }
    // }
//}

