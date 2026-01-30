package towerdefense.livrable ;

import towerdefense.boards.* ;
import towerdefense.balloons.* ;
import towerdefense.balloons.generator.* ;

import java.util.Random;



/**
 * Deliverable 1a is intended to demonstrate the functionalities of the
 * {@code ClassicalBoard} and the random generation of a single path.
 */
public class Livrable2a{

    /**
     * Main method used to demonstrate the functionalities of the ClassicalBoard
     * @param args It takes a maximum of two arguments to create a board (if only one is provided, a square board will be created).
     */
    public static void main(String[] args){
 

        BalloonGenerator generateCumulus =  new GenerateCumulus() ; 
        BalloonGenerator generateStratus = new GenerateStratus() ;
        BalloonGenerator generateZephyr = new GenerateZephyr() ;

        int nbCumulus = 0 ;
        int nbStratus = 0 ;
        int nbZephyr  = 0 ;

        Random rand = new Random();


        if( args.length == 0 || args.length > 3){
            System.out.println("error, you must enter atleast one to three parameter");
            return ;
        }

        else if (args.length == 1){

            int colRowBalloon ; 

            try{
                colRowBalloon = Integer.parseInt(args[0]) ;
                if(colRowBalloon <= 0 ){
                System.out.println("error, you must enter a positive number ");
                return ;
                }
            }
            catch(NumberFormatException  e){
                System.out.println("error, an integer number needed ");
                return ;
            }

            // apres on avance les balloons je pense avec le Game 

            ClassicalBoard board = new ClassicalBoard(colRowBalloon, colRowBalloon); 
            System.out.println("A Textual Representation of the Board :");
            System.out.println(board.getTextualRepresentation());
            System.out.println("A Graphical Representation of the Board : ");
            board.display() ; 

            nbCumulus = rand.nextInt(colRowBalloon+1) ;

            generateCumulus.generateBalloons(nbCumulus, board) ;

            if( nbCumulus < colRowBalloon){ 
                nbStratus = rand.nextInt(colRowBalloon-nbCumulus+1) ;
                generateStratus.generateBalloons(nbStratus, board) ;
            }

            if((nbCumulus + nbStratus) != colRowBalloon){
                nbZephyr =  colRowBalloon - (nbCumulus + nbStratus) ; 
                generateZephyr.generateBalloons(nbZephyr, board) ;
            }
        }

        else if (args.length == 2){
            int col ; 
            int rowBalloon ;
            try{
                col = Integer.parseInt(args[0]) ;
                rowBalloon = Integer.parseInt(args[1]) ;
                if( rowBalloon <=0 || col<= 0 ){
                    System.out.println("error, two positve integer number needed");
                    return;
                }
            } 
            catch(NumberFormatException e){
                System.out.println("error, you must provide integer numbers");
                return;
            }
            ClassicalBoard board = new ClassicalBoard(rowBalloon, col);
            System.out.println("A Textual Representation of the Board :");
            System.out.println(board.getTextualRepresentation());
            System.out.println("A Graphical Representation of the Board : ");
            board.display() ; 

            nbCumulus = rand.nextInt(rowBalloon+1) ;

            generateCumulus.generateBalloons(nbCumulus, board) ;

            if( nbCumulus < rowBalloon){ 
                nbStratus = rand.nextInt( rowBalloon-nbCumulus+1) ;
                generateStratus.generateBalloons(nbStratus, board) ;
            }

            if((nbCumulus + nbStratus) != rowBalloon){
                nbZephyr =  rowBalloon - (nbCumulus + nbStratus) ; 
                generateZephyr.generateBalloons(nbZephyr, board) ;
            }

        }


        else if (args.length == 3){
            int col ; 
            int row ;
            int nbBalloons ; 
            try{
                col = Integer.parseInt(args[0]) ;
                row = Integer.parseInt(args[1]) ;
                nbBalloons = Integer.parseInt(args[2]) ;
                if( col <=0 || row<= 0 || nbBalloons <= 0 ){
                    System.out.println("error, positive integers numbers needed");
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


            nbCumulus = rand.nextInt(nbBalloons+1) ;

            generateCumulus.generateBalloons(nbCumulus, board) ;

            if( nbCumulus < nbBalloons){ 
                nbStratus = rand.nextInt( nbBalloons-nbCumulus+1) ;
                generateStratus.generateBalloons(nbStratus, board) ;
            }

            if((nbCumulus + nbStratus) != nbBalloons){
                nbZephyr =  nbBalloons - (nbCumulus + nbStratus) ; 
                generateZephyr.generateBalloons(nbZephyr, board) ;
            }

        }

    }
    
}