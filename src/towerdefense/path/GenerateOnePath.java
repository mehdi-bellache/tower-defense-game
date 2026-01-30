// package towerdefense.path;

// import java.util.ArrayList;
// import java.util.List;

// import towerdefense.boards.ClassicalBoard;
// import towerdefense.cell.*;

// public class GenerateOnePath extends GeneratePath{
//     /**
//      * constructor with the board
//      * @param board ClassicBoard
//      */
//     public GenerateOnePath(ClassicalBoard board){
//         super(board);
//     }
//     /**
//      * generate one path for the board
//      */
//     @Override
//     public void generate(){
//         boolean validPath = false;

//         while (!validPath) {
//             try {
//                 int startRow = (int) (Math.random() * board.getRows());
//                 Cell currCell = board.getGrid()[startRow][0];

//                 currCell.setPath();
//                 this.path.add(currCell);

//                 int minLength = board.getRows();

//                 while (this.path.size() < minLength || !board.isOnBorder(currCell)) {
//                     Cell nextCell = getNextCellPath(currCell);
//                     nextCell.setPath();
//                     this.path.add(nextCell);
//                     currCell = nextCell;
//                 }

//                 validPath = true;

//             } catch (IllegalStateException e) { 
//                 this.path.clear();
//             }
//         }
//     }

//     /**
//      * return a random next cell from the neighbours of current cell 
//      * @param currentCell the cell we are at
//      * @return the next random cell
//      */
//     private Cell getNextCellPath(Cell currentCell){
//         List<Cell> potentialNeighbours = new ArrayList<Cell>();
//         List<Cell> adjacentCells = board.getAdjacentCells(currentCell);
//         for (Cell cell : adjacentCells){
//             if (!(cell.isOnPath())){
//                 potentialNeighbours.add(cell);
//             }
//         }
//         if(potentialNeighbours.isEmpty()){
//             throw new IllegalStateException("No neighbors available to continue the journey from " + currentCell);
//         }
//         return potentialNeighbours.get((int)(Math.random() * potentialNeighbours.size()));
//     }
// }

