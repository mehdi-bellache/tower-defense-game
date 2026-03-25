package towerdefense.towers.generator;

import static org.junit.jupiter.api.Assertions.*;

import java.util.List;

import org.junit.jupiter.api.*;

import towerdefense.boards.Board;
import towerdefense.boards.ClassicalBoard;
import towerdefense.boards.RandomBoard;
import towerdefense.strategy.BombStrategy;
import towerdefense.strategy.FirstOutStrategy;
import towerdefense.towers.Tower;
import towerdefense.towers.towerwithprojectiles.BombTower;

public class TowerGeneratorTest {

    private Board board1;
    private TowerGenerator tGenerator;

    @BeforeEach
    public void before(){
        board1 = new ClassicalBoard(10, 10);
        tGenerator = new TowerGenerator(board1);
    }

    @Test
    public void initializationIsCorrect(){
        assertEquals(tGenerator.getBoard(),board1);
        assertTrue(tGenerator.getTowersRecipes().size() == 7); // Number of towers by default
    }

    @Test
    public void settingATowersReceipesIsAvailable(){
        List<TowerFactory> newTowersReceipes = List.of(
            p -> {
                Tower t = new BombTower(p, null);
                t.setStrategy(new BombStrategy(t, board1));
                return t;
            });

        tGenerator.setTowersRecipes(newTowersReceipes);
        assertTrue(tGenerator.getTowersRecipes().size() == 1); 
    } 

    @Test
    public void containsReceipeReturnsTrueIfRecipeInTheList(){
        TowerFactory recipe1 = p -> {
                Tower t = new BombTower(p, null);
                t.setStrategy(new BombStrategy(t, board1));
                return t;
            };
        assertTrue(tGenerator.containsRecipe(recipe1));
    }
    

    @Test
    public void containsReceipeReturnsFalseIfRecipeIsNotInTheList(){
        Board board2 = new RandomBoard(10, 10, 5);

        TowerFactory recipe1 = p -> {
                Tower t = new BombTower(p, null);
                t.setStrategy(new FirstOutStrategy(t, board1));
                return t;
            };

        TowerFactory recipe2 = p -> {
                Tower t = new BombTower(p, null);
                t.setStrategy(new BombStrategy(t, board2));
                return t;
            };

        TowerFactory recipe3 = null;

        assertFalse(tGenerator.containsRecipe(recipe1));
        assertFalse(tGenerator.containsRecipe(recipe2));
        assertFalse(tGenerator.containsRecipe(recipe3));
    }

    @Test
    public void addRecipeAddsARecipeAtTheEnd(){};

    @Test
    public void removeRecipeRemovesTheCorrectRecipe(){};

    @Test
    public void placeTowerGeneratesATowerOnTheBoard(){};
}
