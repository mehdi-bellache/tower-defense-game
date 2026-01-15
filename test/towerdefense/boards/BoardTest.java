package towerdefense.boards;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import towerdefense.boards.*;*;
import towerdefense.cell.Cell;



/**
 * Test class for Board
 */
public class BoardTest {


    private  Board board;
    
    /**
     * Test if thr number of rows is correctly initialized
     */

    @BeforeEach
    public  void before(){
        board = new ClassicalBoard(10, 20);



    }
    /**
     * test the getter of nb  rows
     */
    @Test
    public  void testGetRows(){
        assertEquals(10, board.getRows());
    }
    /**
     * test the getter of nb columns
     */
    @Test 
    public  void testGetComlumns(){
        assertEquals(20,board.getColumns());
    }
    /**
     * Tests that the grid is created and not null
     */
    @Test
    public void testGridNotNull(){
        Cell[][] grid = board.getGrid();
        assertNotNull(grid);
        assertEquals(10, grid.length);
        assertEquals(20, grid[0].length);
    }

    /**
     * Tests that each cell in the grid is initialized.
     */
    @Test
    public void testGridCellsInitialized() {
        Cell[][] grid = board.getGrid();

        for (int i = 0; i < board.getRows(); i++) {
            for (int j = 0; j < board.getColumns(); j++) {
                assertNotNull(grid[i][j]);
            }
        }
    }



    
}
