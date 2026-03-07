package towerdefense;

import towerdefense.boards.Board;
import towerdefense.boards.DebugBoard; 
<<<<<<< HEAD
import towerdefense.towers.withprojectile.MonkeyDartTower;
=======
import towerdefense.towers.towerwithprojectiles.MonkeyDartTower;
>>>>>>> dev
import towerdefense.strategy.FirstOutStrategy;
import towerdefense.util.Position;
import towerdefense.strategy.Strategy;

public class debugTowerDefenseMain {
    public static void main(String[] args) {
        int nbBalloons = 3;
        Board board = new DebugBoard();
        BloonTowerDefenseGame game = new BloonTowerDefenseGame(board, true, nbBalloons);
        Position towerPos = new Position(4, 4); 
        MonkeyDartTower tower = new MonkeyDartTower(towerPos, null); 
        Strategy strategy = new FirstOutStrategy(tower, board);
        tower.setStrategy(strategy);
        board.addTower(tower);
        game.play();
    }
}