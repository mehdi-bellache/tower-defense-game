package towerdefense ;

import towerdefense.boards.* ;


/**
 * Deliverable 1a is intended to demonstrate the functionalities of the
 * {@code ClassicalBoard} and the random generation of a single path.
 */
public class Livrable1a{

    /**
     * Main method used to demonstrate the functionalities of the ClassicalBoard
     * @param args It takes a maximum of two arguments to create a board (if only one is provided, a square board will be created).
     */
    public static void main(String[] args){



        if( args.length == 0 || args.length > 2){
            System.out.println("error, you must one or two parameter");
            return ;
        }

        else if (args.length == 1){

            int rowCol ; 

            try{
                rowCol = Integer.parseInt(args[0]) ;
                if(rowCol <= 0 ){
                System.out.println("error, you must enter a positive number ");
                return ;
                }
            }
            catch(NumberFormatException  e){
                System.out.println("error, an integer number needed ");
                return ;
            }


            ClassicalBoard board = new ClassicalBoard(rowCol, rowCol); 
            System.out.println("A Textual Representation of the Board :");
            System.out.println(board.getTextualRepresentation());
            System.out.println("A Graphical Representation of the Board : ");
            board.display() ; 
        }

        else if (args.length == 2){
            int row ; 
            int col ;
            try{
                row = Integer.parseInt(args[0]) ;
                col = Integer.parseInt(args[1]) ;
                if( row <=0 || col<= 0 ){
                    System.out.println("error, two positve integer number needed");
                    return;
                }
            } 
            catch(NumberFormatException e){
                System.out.println("error, you must provide integer numbers");
                return;
            }    

            ClassicalBoard board = new ClassicalBoard(row, col);
            System.out.println("A Textual Representation of the Board :");
            System.out.println(board.getTextualRepresentation());
            System.out.println("A Graphical Representation of the Board : ");
            board.display() ; 

        }

    }
    
}