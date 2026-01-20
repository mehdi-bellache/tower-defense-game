package towerdefense.boards;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.*;
import towerdefense.boards.*;


import towerdefense.cell.Cell;

/**
 *tests for the ClassicalBoard 
 */
public class ClassicalBoardTest {

    private ClassicalBoard board;

    /**
     * Initializes a classical board
     */
    @BeforeEach
    public void before() {
        board = new ClassicalBoard(10, 10);
    }

    /**
     * Tests that a path is generated.
     */
    @Test
    public void testPathIsGenerated() {
        assertNotNull(board.getPath());
        assertTrue(board.getPath().size() > 0);
    }

    /**
     * Tests that the spawn cell belongs to the path.
     */
    @Test
    public void testSpawnCellOnPath() {
        assertTrue(board.getPath().get(0).isOnPath());
    }

    /**
     * Tests that the end cell belongs to the path.
     */
    @Test
    public void testEndCellOnPath() {
        assertTrue(board.getPath().get(board.getPath().size()-1).isOnPath());
    }

    /**
     * Tests that all cells in the path are marked as on the path.
     */
    @Test
    public void testAllPathCellsMarked() {
        for (Cell cell : board.getPath()) {
            assertTrue(cell.isOnPath());
        }
    }


    
    /**
     *  Tests that the path starts and ends on a border.
     */
    @Test
    public void testPathStartsAndEndsOnBorder() {
        assertTrue(board.isOnBorder(board.getPath().get(board.getPath().size()-1)));
        assertTrue(board.isOnBorder(board.getPath().get(0)));
    }

}

