package towerdefense.livrables;

import java.util.List;
import java.util.Random;

import towerdefense.BloonTowerDefenseGame;
import towerdefense.balloons.Balloon;
import towerdefense.balloons.StratusBalloon;
import towerdefense.balloons.ZephyrBalloon;
import towerdefense.boards.RandomBoard;
import towerdefense.strategy.FirstOutStrategy;
import towerdefense.towers.Tower;
import towerdefense.towers.multitarget.SlowTower;
import towerdefense.towers.singletarget.MonkeyDartTower;
import towerdefense.util.Position;

public class Livrable3b {
    public static void main(String[] args) {
        if (args.length < 3) {
            System.out.println("Usage: java Livrable3b <rows> <columns> <nbPaths>");
            return;
        }

        int rows = Integer.parseInt(args[0]);
        int cols = Integer.parseInt(args[1]);
        int nbPaths = Integer.parseInt(args[2]);

        RandomBoard board = new RandomBoard(rows, cols,nbPaths);
        BloonTowerDefenseGame game = new BloonTowerDefenseGame(board, false, 0);
        Random r = new Random();

        for (int i = 0; i < nbPaths; i++) {
            Balloon b;
            if (r.nextBoolean()) {
                b = new ZephyrBalloon(board.getPathOfIndex(i));
            } else {
                b = new StratusBalloon(board.getPathOfIndex(i));
            }
            board.addBalloon(b);
        }

        int placed = 0;
        while (placed < 2) {
            Position p = new Position(r.nextInt(rows), r.nextInt(cols));
            if (!board.getCell(p).isOnPath()) {
                Tower m = new MonkeyDartTower(p, null);
                m.setStrategy(new FirstOutStrategy(m, board));
                game.addTower(m);
                board.addTower(m);

                Tower s = new SlowTower(p, null);
                s.setStrategy(new FirstOutStrategy(s, board));
                game.addTower(s);
                board.addTower(s);

                placed++;
            }
        }

        System.out.println("--- Starting Livrable 3b (Multi-Path) ---");
        List<Balloon> active = board.getActiveBalloons();

        while (active.size() > 0) {
            int currentTime = game.getCurrentTick();
            game.tick();

            board.display();
            System.out.println("Tick: " + currentTime);
            System.out.println(board.getTowersInformation());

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
                        System.out.println("Time " + currentTime + ": Balloon " + b.getStatus() + " is SLOWED.");
                    }
                }
            }
        }
        System.out.println("--- Simulation Finished ---");
    }
}
