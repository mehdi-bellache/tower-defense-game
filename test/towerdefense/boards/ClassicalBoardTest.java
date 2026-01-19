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
        board.generatePath();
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
        assertTrue(board.getSpawnCell().isOnPath());
    }

    /**
     * Tests that the end cell belongs to the path.
     */
    @Test
    public void testEndCellOnPath() {
        assertTrue(board.getEndCell().isOnPath());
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


    // /** TO DO SERIGNE
    //  * Tests that the path starts and ends on a border.
    //  */
    // @Test
    // public void testPathStartsAndEndsOnBorder() {
    //     assertTrue(isOnBorder(board.getSpawnCell()));
    //     assertTrue(isOnBorder(board.getEndCell()));
    // }

}

