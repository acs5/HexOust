package tests;

import com.badlogic.hexagonalgrid.FractionalHexCube;
import com.badlogic.hexagonalgrid.Layout;
import com.badlogic.hexagonalgrid.model.HexCell;
import com.badlogic.hexagonalgrid.Point;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import static org.junit.jupiter.api.Assertions.*;


/**
 * Testing Layout
 */
public class LayoutTest {

    @Test
    public void testHexToPixel() {
        Layout layout = new Layout(Layout.flat, new Point(10, 10), new Point(0, 0));
        HexCell cell = new HexCell(1, 0, -1);
        Point pixel = layout.hexToPixel(cell);
        assertEquals(15.0, pixel.x, 1e-6);
        assertEquals(8.660254, pixel.y, 1e-6);
    }

    @Test
    public void testPixelToHex() {
        Layout layout = new Layout(Layout.flat, new Point(10, 10), new Point(0, 0));
        Point pixel = new Point(15.0, 8.660254);
        FractionalHexCube fractional = layout.pixelToHex(pixel);
        HexCell rounded = fractional.hexRound();
        assertEquals(1, rounded.q);
        assertEquals(0, rounded.r);
        assertEquals(-1, rounded.s);
    }

    @Test
    public void testHexCornerOffset() {
        Layout layout = new Layout(Layout.flat, new Point(10, 10), new Point(0, 0));
        Point offset = layout.hexCornerOffset(0);
        assertEquals(10.0, offset.x, 1e-6);
        assertEquals(0.0, offset.y, 1e-6);
    }

    @Test
    public void testPolygonCorners() {
        Layout layout = new Layout(Layout.flat, new Point(10, 10), new Point(0, 0));
        HexCell cell = new HexCell(0, 0, 0);
        ArrayList<Point> corners = layout.polygonCorners(cell);
        assertEquals(6, corners.size());
        for (Point p : corners) {
            assertNotNull(p);
        }
    }
}
