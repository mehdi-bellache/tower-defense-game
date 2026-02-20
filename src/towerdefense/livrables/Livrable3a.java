package towerdefense.livrables;

import java.util.List;
import java.util.Random;

import towerdefense.BloonTowerDefenseGame;
import towerdefense.balloons.Balloon;
import towerdefense.balloons.StratusBalloon;
import towerdefense.balloons.ZephyrBalloon;
import towerdefense.boards.ClassicalBoard;
import towerdefense.strategy.FirstOutStrategy;
import towerdefense.towers.Tower;
import towerdefense.towers.multitarget.SlowTower;
import towerdefense.towers.singletarget.MonkeyDartTower;
import towerdefense.util.Position;

public class Livrable3a {
    public static void main(String[] args) {

        if (args.length < 3) {
            System.out.println("Usage: java Livrable3a <rows> <columns> <nbBalloons>");
            return;
        }

        int rows = Integer.parseInt(args[0]);
        int cols = Integer.parseInt(args[1]);
        int nb = Integer.parseInt(args[2]);

        ClassicalBoard board = new ClassicalBoard(rows, cols);
        BloonTowerDefenseGame game = new BloonTowerDefenseGame(board, false, nb);
        Random r = new Random();

        for (int i = 0; i < nb; i++) {
            if (r.nextBoolean()) {
                Balloon zephBalloon = new ZephyrBalloon(board.getPathOfIndex(0));
                board.addBalloon(zephBalloon); 
            } else {
                Balloon strBalloon = new StratusBalloon(board.getPathOfIndex(0));
                board.addBalloon(strBalloon); 
            }
        }

        int placed = 0;
        while (placed < 2) {
            Position p = new Position(r.nextInt(rows), r.nextInt(cols));
            
            if (!board.getCell(p).isOnPath()) {
                Tower monkey = new MonkeyDartTower(p, null);
                monkey.setStrategy(new FirstOutStrategy(monkey, board));
                
                Tower slow = new SlowTower(p, null);
                slow.setStrategy(new FirstOutStrategy(slow, board));
                
                board.addTower(monkey);
                board.addTower(slow);
                game.addTower(monkey);
                game.addTower(slow);
                placed++;
            }
        }

        System.out.println("--- Starting Livrable 3a Simulation ---");
        List<Balloon> active = board.getActiveBalloons();

        while (active.size() > 0) {
            int currentTime = game.getCurrentTick();
            game.tick();

            board.display();
            
            System.out.println("Tick: " + currentTime);
            System.out.println(board.getTowersInformation());
            System.out.println(board.getBalloonsStillAlive());

            for (int i = active.size() - 1; i >= 0; i--) {
                Balloon b = active.get(i);

                if (b.isDead()) {
                    System.out.println("Time " + currentTime + ": Balloon " + b.getStatus() + " DESTROYED!");
                    active.remove(i);
                } else if (b.isFinishedPath()) {
                    System.out.println("Time " + currentTime + ": Balloon " + b.getStatus() + " ESCAPED!");
                    active.remove(i);
                } else {
                    
                    if (b.getSpeed() < 1.0) { 
                         System.out.println("Time " + currentTime + ": Balloon " + b.getStatus() + " is currently SLOWED.");
                    }
                }
            }
        }
        System.out.println("--- Simulation Finished: All balloons are gone ---");
    }
}
