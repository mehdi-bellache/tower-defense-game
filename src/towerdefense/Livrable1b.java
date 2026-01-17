package towerdefense ;

import towerdefense.board.* ;


import java.util.* ;


public class Livrable1b{

    public static void main(String[] args){



        if( args.length == 0 || args.length == 1 || args.length > 3){
            System.out.println("error, you must provide atleast one parameter, maximum three ");
            return ;
        }

        else if (args.length == 1){

            int rowColPath ;  

            try{
                rowColPath = Integer.parseInt(args[0]) ;
                if(rowColPath <= 0 || rowColPath > rowColPath*4){
                System.out.println("error, you must enter a positive number or a valid number of paths ");
                return ;
                }
            }
            catch(NumberFormatException  e){
                System.out.println("error, an integer number needed ");
                return ;
            }


            RandomBoard board = new RandomBoard(rowColPath, rowColPath, rowColPath); 
            System.out.println("A Textual Representation of the Board :");
            System.out.println(board.getTextualRepresentation());
            System.out.println("A Graphical Representation of the Board : ");
            board.displayGraphicalBoard() ; 
        }


        else if (args.length == 2){

            int rowCol ;
            int path ;  

            try{
                rowCol = Integer.parseInt(args[0]) ;
                path = Integer.parseInt(args[1]) ;
                if(rowCol <= 0 || path >=0 || path > rowCol*4){
                System.out.println("error, you must enter a positive number or a valid number of paths ");
                return ;
                }
            }
            catch(NumberFormatException  e){
                System.out.println("error, an integer number needed ");
                return ;
            }


            RandomBoard board = new RandomBoard(rowCol, rowCol, path); 
            System.out.println("A Textual Representation of the Board :");
            System.out.println(board.getTextualRepresentation());
            System.out.println("A Graphical Representation of the Board : ");
            board.displayGraphicalBoard() ; 
        }

        else if (args.length == 3){
            int row ; 
            int col ;
            int path ; 
            try{
                row = Integer.parseInt(args[0]) ;
                col = Integer.parseInt(args[1]) ;
                path = Integer.parseInt(args[2]) ;
                if( row <=0 || col<= 0 || path <= 0 || path > (row*col+4) ){
                    System.out.println("error, positive integer number needed or a valid path number");
                    return;
                }
            } 
            catch(NumberFormatException e){
                System.out.println("error, you must provide integer numbers");
                return;
            }    

            RandomBoard board = new RandomBoard(row, col, path);
            System.out.println("A Textual Representation of the Board :");
            System.out.println(board.getTextualRepresentation());
            System.out.println("A Graphical Representation of the Board : ");
            board.displayGraphicalBoard() ; 

        }

    }
    
}