package tests;

import static org.junit.jupiter.api.Assertions.*;

import com.badlogic.hexagonalgrid.HexOust;
import com.badlogic.hexagonalgrid.model.Board;
import com.badlogic.hexagonalgrid.model.HexCell;
import com.badlogic.hexagonalgrid.model.Piece;
import com.badlogic.hexagonalgrid.model.Player;
import com.badlogic.hexagonalgrid.view.GUI;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;


public class BoardTest {

    private Board board;
    private HexOust game;
    private GUI gui;
    @BeforeEach
    public void setUp() {
        board = new Board(game, gui);
        Board.HexBoard = new HashMap<>();
        Board.player = new Player(1);
    }
    @AfterEach
    void tearDown() {
        Board.HexBoard.clear();
    }

    @Test
    public void testOccupied_Empty() {
        HexCell cell = new HexCell(0, 0, 0);
        assertThrows(NullPointerException.class, () -> board.occupied(cell));
    }


    @Test
    public void testOccupied_Occupied() {
        HexCell cell = new HexCell(0, 0, 0);
        Board.HexBoard.put(cell, new Piece(1, 1));
        assertEquals(1, board.occupied(cell));
    }


    @Test
    public void testChainLength_SingleCell() {
        HexCell cell = new HexCell(0, 0, 0);
        Board.HexBoard.put(cell, new Piece(1, 1));
        assertEquals(1, board.chainLength(cell, 1));
    }

    @Test
    public void testRemoveCell() {
        HexCell cell = new HexCell(0, 0, 0);
        Piece piece = new Piece(1, 2);
        Board.HexBoard.put(cell, piece);
        assertEquals(1, board.occupied(cell));

        Board.HexBoard.remove(cell); // Simulate removal
        assertThrows(NullPointerException.class, () -> board.occupied(cell));
    }



    @Test
    public void testChainLength_TwoCells() {
        HexCell cell1 = new HexCell(0, 0, 0);
        HexCell cell2 = new HexCell(1, 0, -1);
        Board.HexBoard.put(cell1, new Piece(1, 1));
        Board.HexBoard.put(cell2, new Piece(1, 1));
        assertEquals(2, board.chainLength(cell1, 1));
    }


    @Test
    public void testHighestOppChain_FirstTurn() {
        HexCell cell = new HexCell(0, 0, 0);
        Board.HexBoard.put(cell, new Piece(1, 1));
        assertEquals(0, board.highestOppChain(cell, 1));
    }


    @Test
    public void testHighestOppChain() {
        HexCell playerCell = new HexCell(0, 0, 0);
        HexCell opponentCell = new HexCell(1, 0, -1);
        Board.HexBoard.put(playerCell, new Piece(1, 1));
        Board.HexBoard.put(opponentCell, new Piece(2, 3));
        assertEquals(3, board.highestOppChain(playerCell, 1));
    }



    @Test
    public void testLegal_ValidFreeCell() {
        HexCell cell = new HexCell(0, 0, 0);
        Player player = new Player(1);
        assertEquals(1, board.legal(cell, player));
    }


    @Test
    public void testSwitchPlayer() {
        Board.player = new Player(1);
        Board.switchPlayer();
        assertEquals(2, Board.player.val);
        Board.switchPlayer();
        assertEquals(1, Board.player.val);
    }
}
