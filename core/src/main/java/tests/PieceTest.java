package tests;

import com.badlogic.hexagonalgrid.model.Piece;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Testing Piece
 */
public class PieceTest {

    @Test
    public void testPieceInitialization() {
        Piece piece = new Piece(1, 3);
        assertEquals(1, piece.val, "The piece's value should be correctly initialized.");
        assertEquals(3, piece.chain, "The piece's chain should be correctly initialized.");
    }
}
