package towerdefense;

import java.util.ArrayList;
import java.util.List;

import towerdefense.boards.Board;
import towerdefense.boards.ClassicalBoard;
import towerdefense.strategy.FirstOutStrategy;
import towerdefense.strategy.Strategy;
import towerdefense.towers.evolutions.statmodifier.CadenceStatModifier;
import towerdefense.towers.evolutions.statmodifier.PowerStatModifier;
import towerdefense.towers.evolutions.statmodifier.RangeStatModifier;
import towerdefense.towers.towerwitheffect.FreezeTower;
import towerdefense.towers.towerwitheffect.SlowTower;
import towerdefense.util.Position;

/**
 * Main class for debugging the Tower Defense game.
 * This class contains the entry point to launch specific test scenarios.
 */
public class debugTowerDefenseMain {

    /**
     * Private constructor to prevent instantiation of this utility class.
     */
    private debugTowerDefenseMain() {
        // Utility class, no instantiation needed
    }

    /**
     * Entry point of the debug application.
     * @param args command line arguments
     */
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
        // --- 1. Initialisation des Tours ---
        FreezeTower freeze = new FreezeTower(positions[5], null);
        SlowTower slow = new SlowTower(positions[6], null);
        
        // --- 2. Configuration des Évolutions (Test) ---
        
        
        RangeStatModifier bigRange = new RangeStatModifier("range", 100, false, 50);
        freeze.addAllowedUpgrade(bigRange);
        freeze.addUpgrade(bigRange); 


        PowerStatModifier superPower = new PowerStatModifier("damage", 1.0, false, 100);
        slow.addAllowedUpgrade(superPower);
        slow.addUpgrade(superPower);
        
        CadenceStatModifier fastSlow = new CadenceStatModifier("cadence", 5, false, 30);
        slow.addAllowedUpgrade(fastSlow);
        slow.addUpgrade(fastSlow);

        allTowers.add(freeze);
        allTowers.add(slow);

        System.out.println("--- Report of evolutions ---");
        for (towerdefense.towers.Tower t : allTowers) {
            System.out.println("Tower : " + t.getClass().getSimpleName());
            System.out.println(" > Real Range  : " + t.getRange());
            System.out.println(" > Real Damage  : " + t.getDamage());
            System.out.println(" > Real Cadence  : " + t.getCadence());
        }
        System.out.println("--- Initialisation des Tours ---");
        for (towerdefense.towers.Tower t : allTowers) {
            Strategy strat = new FirstOutStrategy(t, board);
            t.setLastShootTime(-t.getCadence());
            t.setStrategy(strat);
            board.addTower(t);
            System.out.println("added : " + t.getSymbol() + " in " + t.getPosition());
        }

        System.out.println("\n--- Lancement du Test de tir/effets ---");
        game.play();
    }
}