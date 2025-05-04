package tests;

import com.badlogic.hexagonalgrid.model.HexCell;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Testing HexCellTest
 */
public class HexCellTest {

    @Test
    public void testHexCellEquality() {
        HexCell cell1 = new HexCell(1, -1, 0);
        HexCell cell2 = new HexCell(1, -1, 0);
        assertEquals(cell1, cell2, "HexCells with same coordinates should be equal.");
    }


    @Test
    public void testHexCellNotEqual() {
        HexCell cell1 = new HexCell(1, -1, 0);
        HexCell cell2 = new HexCell(0, 1, -1);
        assertNotEquals(cell1, cell2, "Different HexCells should not be equal.");
    }
}
