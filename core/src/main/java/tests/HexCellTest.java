package tests;

import com.badlogic.hexagonalgrid.model.HexCell;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the {@link HexCell} class.
 * <p>
 * These tests verify the equality behavior of the {@link HexCell} class
 * by checking the behavior of two HexCell objects based on their coordinates.
 */
public class HexCellTest {

    /**
     * Test case to check if two HexCells with the same coordinates are considered equal.
     * <p>
     * This test verifies that the {@link HexCell#equals(Object)} method correctly identifies
     * two HexCell objects as equal if they have the same coordinates.
     */
    @Test
    public void testHexCellEquality() {
        HexCell cell1 = new HexCell(1, -1, 0);
        HexCell cell2 = new HexCell(1, -1, 0);
        assertEquals(cell1, cell2, "HexCells with same coordinates should be equal.");
    }

    /**
     * Test case to check if two HexCells with different coordinates are not equal.
     * <p>
     * This test ensures that the {@link HexCell#equals(Object)} method returns false
     * when two HexCell objects have different coordinates.
     */
    @Test
    public void testHexCellNotEqual() {
        HexCell cell1 = new HexCell(1, -1, 0);
        HexCell cell2 = new HexCell(0, 1, -1);
        assertNotEquals(cell1, cell2, "Different HexCells should not be equal.");
    }
}
