package towerdefense.towers.generator ;

import towerdefense.boards.* ;
import towerdefense.cell.* ;
import towerdefense.path.* ;
import towerdefense.strategy.* ;
import towerdefense.towers.*;
import towerdefense.towers.multitarget.*;
import towerdefense.towers.singletarget.*;

import towerdefense.util.*; 

import java.util.List ; 
import java.util.ArrayList ; 
import java.util.HashMap ; 

import java.util.Random;


/** A class for RandomTowerGenerator */
public class RandomTowerGenerator {


    /**
     * A method which serves to generate 2 tower for every type on the board
     * 
     * @param board the board to generate towers on  
     */
    public void generateTowers(Board board){

        Random random = new Random();
        int i , columns, rows ;

        Path path = board.getPathOfIndex(0);

        if(board instanceof ClassicalBoard){

            for (i = 0; i < 2; i++) {
                boolean placed = false;

                while (!placed) { 
                    columns = random.nextInt(board.getColumns());
                    rows = random.nextInt(board.getRows());

                    Cell cell = board.getGrid()[rows][columns];

                    if (!path.contains(cell)) { 
                        Tower tower = new BombTower(new Position(rows, columns), null);
                        Strategy strategy = new FirstOutStrategy(tower, board);

                        board.addTower(tower);
                        tower.setStrategy(strategy);

                        placed = true;
                    }
                }
            }

            for (i = 0; i < 2; i++) {
                boolean placed = false;

                while (!placed) { 
                    columns = random.nextInt(board.getColumns());
                    rows = random.nextInt(board.getRows());

                    Cell cell = board.getGrid()[rows][columns];

                    if (!path.contains(cell)) { 
                        Tower tower = new GorrillaTower(new Position(rows, columns), null);
                        Strategy strategy = new FirstOutStrategy(tower, board);

                        board.addTower(tower);
                        tower.setStrategy(strategy);

                        placed = true;
                    }
                }
            }
            for (i = 0; i < 2; i++) {
                boolean placed = false;

                while (!placed) { 
                    columns = random.nextInt(board.getColumns());
                    rows = random.nextInt(board.getRows());

                    Cell cell = board.getGrid()[rows][columns];

                    if (!path.contains(cell)) { 
                        Tower tower = new MonkeyDartTower(new Position(rows, columns), null);
                        Strategy strategy = new FirstOutStrategy(tower, board);

                        board.addTower(tower);
                        tower.setStrategy(strategy);

                        placed = true;
                    }
                }
            }
            for (i = 0; i < 2; i++) {
                boolean placed = false;

                while (!placed) { 
                    columns = random.nextInt(board.getColumns());
                    rows = random.nextInt(board.getRows());

                    Cell cell = board.getGrid()[rows][columns];

                    if (!path.contains(cell)) { 
                        Tower tower = new NeedleTower(new Position(rows, columns), null);
                        Strategy strategy = new FirstOutStrategy(tower, board);

                        board.addTower(tower);
                        tower.setStrategy(strategy);

                        placed = true;
                    }
                }
            }
            for (i = 0; i < 2; i++) {
                boolean placed = false;

                while (!placed) { 
                    columns = random.nextInt(board.getColumns());
                    rows = random.nextInt(board.getRows());

                    Cell cell = board.getGrid()[rows][columns];

                    if (!path.contains(cell)) { 
                        Tower tower = new SniperMonkeyTower(new Position(rows, columns), null);
                        Strategy strategy = new FirstOutStrategy(tower, board);

                        board.addTower(tower);
                        tower.setStrategy(strategy);

                        placed = true;
                    }
                }
            }
            for (i = 0; i < 2; i++) {
                boolean placed = false;

                while (!placed) { 
                    columns = random.nextInt(board.getColumns());
                    rows = random.nextInt(board.getRows());

                    Cell cell = board.getGrid()[rows][columns];

                    if (!path.contains(cell)) { 
                        Tower tower = new FreezeTower(new Position(rows, columns), null);
                        Strategy strategy = new FirstOutStrategy(tower, board);

                        board.addTower(tower);
                        tower.setStrategy(strategy);

                        placed = true;
                    }
                }
            }
            for (i = 0; i < 2; i++) {
                boolean placed = false;

                while (!placed) { 
                    columns = random.nextInt(board.getColumns());
                    rows = random.nextInt(board.getRows());

                    Cell cell = board.getGrid()[rows][columns];

                    if (!path.contains(cell)) { 
                        Tower tower = new SlowTower(new Position(rows, columns), null);
                        Strategy strategy = new FirstOutStrategy(tower, board);

                        board.addTower(tower);
                        tower.setStrategy(strategy);

                        placed = true;
                    }
                }
            }


            





        }

        else if (board instanceof RandomBoard){

            for(i= 0; i<2;i++){
                columns = random.nextInt(board.getColumns()) ;
                rows = random.nextInt(board.getRows()) ;

                Tower tower = new BombTower(new Position(rows, columns), null);

                Strategy strategy = new FirstOutStrategy(tower, board) ;

                board.addTower(tower) ;

                tower.setStrategy(strategy) ;
            }

            for(i= 0; i<2;i++){
                columns = random.nextInt(board.getColumns()) ;
                rows = random.nextInt(board.getRows()) ;

                Tower tower = new GorrillaTower(new Position(rows, columns), null);

                Strategy strategy = new FirstOutStrategy(tower, board) ;

                board.addTower(tower) ;

                tower.setStrategy(strategy) ;
            }


            for(i= 0; i<2;i++){
                columns = random.nextInt(board.getColumns()) ;
                rows = random.nextInt(board.getRows()) ;

                Tower tower = new MonkeyDartTower(new Position(rows, columns), null);

                Strategy strategy = new FirstOutStrategy(tower, board) ;

                board.addTower(tower) ;

                tower.setStrategy(strategy) ;
            }
            for(i= 0; i<2;i++){

                columns = random.nextInt(board.getColumns()) ;
                rows = random.nextInt(board.getRows()) ;

                Tower tower = new NeedleTower(new Position(rows, columns), null);

                Strategy strategy = new FirstOutStrategy(tower, board) ;

                board.addTower(tower) ;

                tower.setStrategy(strategy) ;
            }

            for(i= 0; i<2;i++){
                columns = random.nextInt(board.getColumns()) ;
                rows = random.nextInt(board.getRows()) ;

                Tower tower = new SniperMonkeyTower(new Position(rows, columns), null);

                Strategy strategy = new FirstOutStrategy(tower, board) ;

                board.addTower(tower) ;

                tower.setStrategy(strategy) ;
            }

            for(i= 0; i<2;i++){
                columns = random.nextInt(board.getColumns()) ;
                rows = random.nextInt(board.getRows()) ;

                Tower tower = new FreezeTower(new Position(rows, columns), null);

                Strategy strategy = new FirstOutStrategy(tower, board) ;

                board.addTower(tower) ;

                tower.setStrategy(strategy) ;
            }

            for(i= 0; i<2; i++){
                columns = random.nextInt(board.getColumns()) ;
                rows = random.nextInt(board.getRows()) ;

                Tower tower = new SlowTower(new Position(rows, columns), null);

                Strategy strategy = new FirstOutStrategy(tower, board) ;

               board.addTower(tower) ;

                tower.setStrategy(strategy) ;
            }


        }



    }

}