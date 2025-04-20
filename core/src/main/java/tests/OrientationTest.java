package tests;

import com.badlogic.hexagonalgrid.Layout;
import com.badlogic.hexagonalgrid.Orientation;

import org.junit.jupiter.api.Test;

import static org.junit.Assert.*;

public class OrientationTest {

    @Test
    public void testOrientationValues() {
        Orientation flat = Layout.flat;
        assertEquals(1.5, flat.f0, 1e-6);
        assertEquals(0.0, flat.f1, 1e-6);
        assertEquals(Math.sqrt(3.0) / 2.0, flat.f2, 1e-6);
        assertEquals(Math.sqrt(3.0), flat.f3, 1e-6);
        assertEquals(2.0 / 3.0, flat.b0, 1e-6);
        assertEquals(0.0, flat.b1, 1e-6);
        assertEquals(-1.0 / 3.0, flat.b2, 1e-6);
        assertEquals(Math.sqrt(3.0) / 3.0, flat.b3, 1e-6);
        assertEquals(0.0, flat.start_angle, 1e-6);
    }
}
