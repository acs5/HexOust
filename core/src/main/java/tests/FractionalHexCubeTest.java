package tests;

import com.badlogic.hexagonalgrid.FractionalHexCube;
import com.badlogic.hexagonalgrid.model.HexCell;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Testing FractionalHexCube
 */
public class FractionalHexCubeTest {

    @Test
    public void testValidFractionalHexCube() {
        FractionalHexCube hex = new FractionalHexCube(0.7, -0.6, -0.1);
        HexCell rounded = hex.hexRound();
        assertEquals(1, rounded.q);
        assertEquals(-1, rounded.r);
        assertEquals(0, rounded.s);
    }

    @Test
    public void testInvalidFractionalHexCubeThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> {
            new FractionalHexCube(1.0, 1.0, 1.0);
        });
    }
}
