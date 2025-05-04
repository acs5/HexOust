package tests;

import com.badlogic.hexagonalgrid.Layout;
import com.badlogic.hexagonalgrid.Orientation;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;


/**
 * Testing Oritentation
 */
public class OrientationTest {

    @Test
    public void testOrientationValues() {
        Orientation flat = Layout.flat;
        assertEquals(1.5, flat.f0, 0.0);
        assertEquals(0.0, flat.f1, 0.0);
        assertEquals(Math.sqrt(3.0) / 2.0, flat.f2, 0.0);
        assertEquals(Math.sqrt(3.0), flat.f3, 0.0);
        assertEquals(2.0 / 3.0, flat.b0, 0.0);
        assertEquals(0.0, flat.b1, 0.0);
        assertEquals(-1.0 / 3.0, flat.b2, 0.0);
        assertEquals(Math.sqrt(3.0) / 3.0, flat.b3, 0.0);
        assertEquals(0.0, flat.start_angle, 0.0);
    }

}
