package towerdefense;

import towerdefense.boards.Board;
import towerdefense.boards.ClassicalBoard;
import towerdefense.towers.towerwithprojectiles.*;
import towerdefense.towers.towerwitheffect.*;
import towerdefense.strategy.FirstOutStrategy;
import towerdefense.strategy.Strategy;
import towerdefense.util.Position;

import java.util.ArrayList;
import java.util.List;

/**
 * Classe de test pour vérifier le fonctionnement de TOUTES les tours.
 */
public class debugTowerDefenseMain {
    public static void main(String[] args) {
        int rows = 6;
        int cols = 6;
        int nbBalloons = 3;
        Board board = new ClassicalBoard(rows, cols);
        BloonTowerDefenseGame game = new BloonTowerDefenseGame(board, true, nbBalloons);
        Position[] positions = {
            new Position(1, 1), new Position(1, 3), new Position(1, 5),
            new Position(3, 1), new Position(3, 3), new Position(3, 5),
            new Position(5, 1)
        };
        List<towerdefense.towers.Tower> allTowers = new ArrayList<>();
        
        // Projectiles towers

        //allTowers.add(new MonkeyDartTower(positions[0], null));
        //allTowers.add(new BombTower(positions[1], null));
        //allTowers.add(new GorrillaTower(positions[2], null));
        //allTowers.add(new NeedleTower(positions[3], null));
        //allTowers.add(new SniperMonkeyTower(positions[4], null));
        
        // Effect Towers


        allTowers.add(new FreezeTower(positions[5], null));
        allTowers.add(new SlowTower(positions[6], null));
        System.out.println("--- Initialisation des Tours ---");
        for (towerdefense.towers.Tower t : allTowers) {
            Strategy strat = new FirstOutStrategy(t, board);
            t.setLastShootTime(-t.getCadence());
            t.setStrategy(strat);
            board.addTower(t);
            System.out.println("Ajoutée : " + t.getSymbol() + " en " + t.getPosition());
        }

        System.out.println("\n--- Lancement du Test de tir/effets ---");
        game.play();
    }
}