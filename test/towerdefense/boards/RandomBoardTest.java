package towerdefense.boards;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.BeforeEach;

public class RandomBoardTest {
    
    private RandomBoard board;

    /**
     * Initializes a random board before each test.
     */
    @BeforeEach
    public void before() {
        board = new RandomBoard(10, 10);
        board.generatePath();
    }

    /**
     * Tests that the grid is correctly initialized.
     */
    @Test
    public void testGridInitialization() {
        Cell[][] grid = board.getGrid();
        assertNotNull(grid);
        assertEquals(10, grid.length);
        assertEquals(10, grid[0].length);
    }
}
