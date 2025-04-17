package tests;

import com.badlogic.hexagonalgrid.model.Piece;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for the {@link Piece} class.
 * <p>
 * These tests verify the correct initialization and behavior of the {@link Piece} class.
 */
public class PieceTest {

    /**
     * Test case to verify the initialization of a {@link Piece} object.
     * <p>
     * This test ensures that when a {@link Piece} is created with a given value and chain,
     * the internal fields `val` and `chain` are correctly initialized.
     */
    @Test
    public void testPieceInitialization() {
        Piece piece = new Piece(1, 3);
        assertEquals(1, piece.val, "The piece's value should be correctly initialized.");
        assertEquals(3, piece.chain, "The piece's chain should be correctly initialized.");
    }
}
