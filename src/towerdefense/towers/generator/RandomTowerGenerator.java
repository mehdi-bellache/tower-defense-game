package towerdefense.towers.generator;

import java.util.*;

import towerdefense.boards.Board;
import towerdefense.cell.Cell;
import towerdefense.strategy.*;
import towerdefense.towers.Tower;
<<<<<<< HEAD
import towerdefense.towers.witheffect.*;
import towerdefense.towers.withprojectile.*;
=======
import towerdefense.towers.towerwitheffect.*;
import towerdefense.towers.towerwithprojectiles.*;
>>>>>>> dev
import towerdefense.util.Position;

/**
 * Generates Towers of random types
 */
public class RandomTowerGenerator {

    /**
     * Generates towers randomly for every type on the board
     */
    public RandomTowerGenerator() {
    }

    /**
     * Create and place a certain number of towers of a certain type on the board.
     * 
     * @param board       the board on which the tower will be placed
     * @param factory     the type of tower we will place on the board
     * @param nbToCreate  the number of towers that will be built
     * @param allowOnPath allow the placement of towers on the path(s)
     */
    private void placeTowersRandomly(Board board, TowerFactory factory, int nbToCreate, boolean allowOnPath) {
        Random rand = new Random();
        int placed = 0;

        while (placed < nbToCreate) {
            Position position = new Position(rand.nextInt(board.getRows()), rand.nextInt(board.getColumns()));
            Cell cell = board.getCell(position);

            // "Lazy operator", if we allow it, there's no need to check if the cell is a
            // path
            boolean canPlace = allowOnPath || !(cell.isOnPath());

            if (canPlace) {
                Tower tower = factory.create(position);
                board.addTower(tower);
                placed++;
            }
        }
    }

    /**
     * Deliverable3 objective: Generate all types of towers, twice, at random positions on the board.
     * @param board the board on which the tower will be placed
     * @param allowOnPath allow the placement of towers on the path(s)
     */
    public void towerGeneration(Board board, boolean allowOnPath) {
        // Associate a position to a tower (p -> Tower)
        List<TowerFactory> types = List.of(
                // Single Target Towers
                p -> {
                    Tower t = new BombTower(p, null);
                    t.setStrategy(new BombStrategy(t, board));
                    return t;
                },

                p -> {
                    Tower t = new GorrillaTower(p, null);
                    t.setStrategy(new FirstOutStrategy(t, board));
                    return t;
                },

                p -> {
                    Tower t = new MonkeyDartTower(p, null);
                    t.setStrategy(new FirstOutStrategy(t, board));
                    return t;
                },

                p -> {
                    Tower t = new NeedleTower(p, null);
                    t.setStrategy(new FirstOutStrategy(t, board));
                    return t;
                },

                p -> {
                    Tower t = new SniperMonkeyTower(p, null);
                    t.setStrategy(new FirstOutStrategy(t, board));
                    return t;
                },

                // Multi-Target Tower

                p -> {
                    Tower t = new FreezeTower(p, null);
                    t.setStrategy(new FirstOutStrategy(t, board));
                    return t;
                },

                p -> {
                    Tower t = new SlowTower(p, null);
                    t.setStrategy(new FirstOutStrategy(t, board));
                    return t;
                }

        );

        for (TowerFactory type : types) {
            placeTowersRandomly(board, type, 2, allowOnPath);
        }
    }

}