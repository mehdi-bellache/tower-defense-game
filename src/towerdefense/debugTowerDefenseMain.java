package towerdefense;

import towerdefense.boards.Board;
import towerdefense.boards.DebugBoard; // Utilisation du board de debug
import towerdefense.towers.singletarget.MonkeyDartTower;
import towerdefense.strategy.FirstOutStrategy;
import towerdefense.util.Position;
import towerdefense.strategy.Strategy;

public class debugTowerDefenseMain {
    public static void main(String[] args) {
        // Paramètres de test
        int nbBalloons = 3; // On commence avec peu de ballons pour la lisibilité

        // 1. Instancier le DebugBoard (10x10 par défaut)
        Board board = new DebugBoard();
        
        // 2. Initialiser le jeu avec le mode debug activé (true)
        BloonTowerDefenseGame game = new BloonTowerDefenseGame(board, true, nbBalloons);

        // 3. Créer une tour et sa stratégie
        Position towerPos = new Position(4, 4); // Position centrale
        
        // Note : On crée la tour avec une stratégie nulle d'abord pour résoudre la dépendance circulaire
        MonkeyDartTower tower = new MonkeyDartTower(towerPos, null); 
        Strategy strategy = new FirstOutStrategy(tower, board);
        tower.setStrategy(strategy);

        // 4. Ajouter la tour au plateau (pour l'affichage) et au jeu (pour la logique)
        board.addTower(tower);
        game.addTower(tower);

        // 5. Lancer la boucle de jeu
        game.play();
    }
}