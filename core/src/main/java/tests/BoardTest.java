package tests;

import static org.junit.jupiter.api.Assertions.*;

import com.badlogic.hexagonalgrid.HexagonalGrid;
import com.badlogic.hexagonalgrid.model.Board;
import com.badlogic.hexagonalgrid.model.HexCell;
import com.badlogic.hexagonalgrid.model.Piece;
import com.badlogic.hexagonalgrid.model.Player;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;

/**
 * Unit tests for the {@link Board} class.
 * <p>
 * These tests verify core game logic such as chain detection, legality of moves,
 * board occupation, and player switching.
 */
public class BoardTest {

    private Board board;
    private HexagonalGrid game;
    /**
     * Initializes the {@link Board} instance before each test.
     * Sets up the HexBoard map and sets the starting player to Player 1.
     */
    @BeforeEach
    public void setUp() {
        board = new Board(game);
        Board.HexBoard = new HashMap<>();
        Board.player = new Player(1);
    }


    /**
     * Test case for checking if the cell is empty (unoccupied).
     *
     * @throws NullPointerException if the cell is not found on the board.
     */
    @Test
    public void testOccupied_CellIsEmpty() {
        HexCell cell = new HexCell(0, 0, 0);
        assertThrows(NullPointerException.class, () -> board.occupied(cell));
    }

    /**
     * Test case for checking if a cell is occupied by Player 1's piece.
     *
     * @return The result of the {@link Board#occupied} method when a piece is placed by Player 1.
     */
    @Test
    public void testOccupied_CellIsOccupiedByPlayer1() {
        HexCell cell = new HexCell(0, 0, 0);
        Board.HexBoard.put(cell, new Piece(1, 1));
        assertEquals(1, board.occupied(cell));
    }

    /**
     * Test case to verify chain length when only one piece occupies a cell.
     *
     * @return The result of the {@link Board#chainLength} method with a single piece.
     */
    @Test
    public void testChainLength_SingleCell() {
        HexCell cell = new HexCell(0, 0, 0);
        Board.HexBoard.put(cell, new Piece(1, 1));
        assertEquals(1, board.chainLength(cell, 1));
    }

    /**
     * Test case to verify chain length with two connected pieces.
     *
     * @return The result of the {@link Board#chainLength} method with two connected pieces.
     */
    @Test
    public void testChainLength_TwoConnectedCells() {
        HexCell cell1 = new HexCell(0, 0, 0);
        HexCell cell2 = new HexCell(1, 0, -1);
        Board.HexBoard.put(cell1, new Piece(1, 1));
        Board.HexBoard.put(cell2, new Piece(1, 1));
        assertEquals(2, board.chainLength(cell1, 1));
    }

    /**
     * Test case for finding the highest opponent chain length when there is no opponent's piece.
     *
     * @return The result of the {@link Board#highestOppChain} method when there is no opponent's chain.
     */
    @Test
    public void testHighestOppChain_NoOpponent() {
        HexCell cell = new HexCell(0, 0, 0);
        Board.HexBoard.put(cell, new Piece(1, 1));
        assertEquals(0, board.highestOppChain(cell, 1));
    }

    /**
     * Test case for finding the highest opponent chain length when there is an opponent's chain.
     *
     * @return The result of the {@link Board#highestOppChain} method with an opponent's chain.
     */
    @Test
    public void testHighestOppChain_WithOpponentChain() {
        HexCell playerCell = new HexCell(0, 0, 0);
        HexCell opponentCell = new HexCell(1, 0, -1);
        Board.HexBoard.put(playerCell, new Piece(1, 1));
        Board.HexBoard.put(opponentCell, new Piece(2, 3));
        assertEquals(3, board.highestOppChain(playerCell, 1));
    }

    /**
     * Test case to check if a given cell is legal for a move.
     * A cell is legal if it is free and within the bounds.
     *
     * @return The result of the {@link Board#legal} method when a cell is free.
     */
    @Test
    public void testLegal_ValidFreeCell() {
        HexCell cell = new HexCell(0, 0, 0);
        Player player = new Player(1);
        assertEquals(1, board.legal(cell, player));
    }

    // Uncomment this test if the method is fully implemented
    // @Test
    // public void testLegal_CellOutOfBounds() {
    //     HexCell cell = new HexCell(5, 5, 5);
    //     Player player = new Player(1);
    //     assertEquals(0, board.legal(cell, player));
    // }

    /**
     * Test case for switching the player turn.
     * Verifies if the current player changes correctly.
     *
     * @return The result of the {@link Board#switchPlayer} method.
     */
    @Test
    public void testSwitchPlayer() {
        Board.player = new Player(1);
        Board.switchPlayer();
        assertEquals(2, Board.player.val);
        Board.switchPlayer();
        assertEquals(1, Board.player.val);
    }
}
