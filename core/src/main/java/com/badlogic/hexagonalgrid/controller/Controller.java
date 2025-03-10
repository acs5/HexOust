package com.badlogic.hexagonalgrid.controller;

import com.badlogic.gdx.InputProcessor;
import com.badlogic.gdx.graphics.OrthographicCamera;
import com.badlogic.gdx.math.Vector3;
import com.badlogic.hexagonalgrid.FractionalHexCube;
import com.badlogic.hexagonalgrid.Layout;
import com.badlogic.hexagonalgrid.Point;
import com.badlogic.hexagonalgrid.model.Board;
import com.badlogic.hexagonalgrid.model.HexCell;

public class Controller implements InputProcessor {

    private OrthographicCamera camera;
    private float hexWidth = 64;
    private float hexHeight = 55;
    private float gridWidth;
    private float gridHeight;

    private Layout layout;
    private Board board = new Board();


    public Controller(OrthographicCamera camera, Layout layout) {
        gridWidth = hexWidth * 0.75f;
        gridHeight = hexHeight;
        this.camera = camera;
        this.layout = layout;
    }

    @Override
    public boolean touchDown(int screenX, int screenY, int pointer, int button) {
        // 1) Convert screen coords to world coords
        Vector3 worldCoords = camera.unproject(new Vector3(screenX, screenY, 0));

        // 2) Pass to RedBlob
        Point p = new Point(worldCoords.x, worldCoords.y);
        FractionalHexCube frac = layout.pixelToHex(p);
        HexCell c = frac.hexRound();

        // 3) We have (q, r, s). Make a HexCell out of it or do something:
        HexCell clickedCell = new HexCell(c.q, c.r, c.s);
        System.out.println("Clicked: " + clickedCell.q + ", " + clickedCell.r + ", " + clickedCell.s);

        // 4) If you have a "Board" method that checks legality, or places a piece, etc.:
        if(board.legal(clickedCell)) {
            board.move(clickedCell, Board.player);
        }else{
            System.out.println("Fat Boy");
        }

//        if(board.occupied(clickedCell) == null){
//            board.move(clickedCell, Board.player);
//        }else{
//            System.out.println("wowza");
//        }

        return true;
    }

    @Override public boolean keyDown(int keycode) { return false; }
    @Override public boolean keyUp(int keycode) { return false; }
    @Override public boolean keyTyped(char character) { return false; }
    @Override public boolean touchUp(int screenX, int screenY, int pointer, int button) { return false; }
    @Override public boolean touchDragged(int screenX, int screenY, int pointer) { return false; }
    @Override public boolean touchCancelled(int screenX, int screenY, int pointer, int button) { return false; }
    @Override public boolean mouseMoved(int screenX, int screenY) { return false; }
    @Override public boolean scrolled(float amountX, float amountY) { return false; }
}
