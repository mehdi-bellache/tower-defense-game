package towerdefence ; 


import java.util.* ; 



public class Livrable1a{

    public static void main(String[] args){



        if( args.length == 0){
            System.out.println("you didn't enter a parameter ");
        }
        else if (args.length == 1){
            // on doit aussi verifier que c'est un entier pas un String et on doit aussi verifier que c'est positif

            int rowCol = Integer.parseInt(args[0]) ;  
            if(rowCol <= 0 ){
                
            }
            ClassicalBoard board = new ClassicalBoard(rowCol, rowCol);          
        }

        else if(args.length == 2){
            int row = Integer.parseInt(args[0]) ;
            int col = Integer.parseInt(args[1]) ;
            if( row <=0 || col<= 0 ){

            }
            ClassicalBoard board = new ClassicalBoard(row, col);
        }

    }
    
}