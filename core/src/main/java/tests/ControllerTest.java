//package tests;
//
//import com.badlogic.gdx.Gdx;
//import com.badlogic.gdx.audio.Sound;
//import com.badlogic.gdx.files.FileHandle;
//import com.badlogic.gdx.graphics.OrthographicCamera;
//import com.badlogic.gdx.math.Vector3;
//import com.badlogic.hexagonalgrid.FractionalHexCube;
//import com.badlogic.hexagonalgrid.Layout;
//import com.badlogic.hexagonalgrid.controller.Controller;
//import com.badlogic.hexagonalgrid.model.Board;
//import com.badlogic.hexagonalgrid.model.HexCell;
//
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//import org.junit.jupiter.api.extension.ExtendWith;
//import org.mockito.Mock;
//import org.mockito.MockedStatic;
//import org.mockito.Mockito;
//import org.mockito.junit.jupiter.MockitoExtension;
//
//import static org.mockito.Mockito.*;
//import static org.junit.jupiter.api.Assertions.*;
//
///**
// * Unit tests for the {@link Controller} class.
// * <p>
// * These tests verify that touch input is correctly interpreted and routed to the Board,
// * and that audio and move logic is correctly triggered or suppressed based on legality.
// */
//@ExtendWith(MockitoExtension.class)
//public class ControllerTest {
//
//    @Mock OrthographicCamera mockCamera;
//    @Mock Layout mockLayout;
//    @Mock Sound mockSound;
//    @Mock FractionalHexCube mockFractionalHex;
//
//    Controller controller;
//
//    @BeforeEach
//    public void setUp() {
//        try (MockedStatic<Gdx> gdxMockedStatic = Mockito.mockStatic(Gdx.class)) {
//            gdxMockedStatic.when(() -> Gdx.files.internal(anyString())).thenReturn(mock(FileHandle.class));
//            gdxMockedStatic.when(() -> Gdx.audio.newSound(any())).thenReturn(mockSound);
//            controller = new Controller(mockCamera, mockLayout);
//        }
//    }
//
//    @Test
//    public void testTouchDown_legalMove() {
//        Vector3 worldCoords = new Vector3(100, 100, 0);
//        when(mockCamera.unproject(any())).thenReturn(worldCoords);
//        when(mockLayout.pixelToHex(any())).thenReturn(mockFractionalHex);
//        when(mockFractionalHex.hexRound()).thenReturn(new HexCell(1, -1, 0));
//
//        controller.board = spy(new Board());
//        Board board = controller.board;
//        doReturn(1).when(board).legal(any(HexCell.class), any());
//        doNothing().when(board).moveAndCapture(any(), anyInt(), anyInt());
//
//        boolean result = controller.touchDown(100, 100, 0, 0);
//
//        assertTrue(result, "Expected touchDown to return true for legal move.");
//        verify(mockSound).play();
//        verify(board).moveAndCapture(any(), anyInt(), eq(1));
//    }
//
//    @Test
//    public void testTouchDown_illegalMove() {
//        Vector3 worldCoords = new Vector3(50, 50, 0);
//        when(mockCamera.unproject(any())).thenReturn(worldCoords);
//        when(mockLayout.pixelToHex(any())).thenReturn(mockFractionalHex);
//        when(mockFractionalHex.hexRound()).thenReturn(new HexCell(2, -2, 0));
//
//        controller.board = spy(new Board());
//        Board board = controller.board;
//        doReturn(0).when(board).legal(any(), any());
//
//        boolean result = controller.touchDown(50, 50, 0, 0);
//
//        assertTrue(result, "Expected touchDown to return true even for illegal move.");
//        verify(mockSound, never()).play();
//        verify(board, never()).moveAndCapture(any(), anyInt(), anyInt());
//    }
//}
